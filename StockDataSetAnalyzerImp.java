import java.util.Date;

public class StockDataSetAnalyzerImp implements StockDataSetAnalyzer {
	
    StockHistoryDataSet DataSet;

    public StockDataSetAnalyzerImp () {
        DataSet = new StockHistoryDataSetImp();
    }

    @Override
    public StockHistoryDataSet getStockHistoryDataSet() {
        return DataSet;
    }

    @Override
    public void setStockHistoryDataSet(StockHistoryDataSet stockHistoryDataSet) {
        this.DataSet= stockHistoryDataSet;
    }

    @Override
    public DLLComp<CompPair<String, Double>> getSortedByPerformance(Date startDate, Date endDate) {

        DLLComp <CompPair<String, Double>> Res= new DLLCompImp<>();

        //1
        if(startDate == null || endDate == null)
            return Res; // return empty list

        Map<String,StockHistory> allcompanySet= DataSet.getStockHistoryMap(); // to get all companies in a BST
        //2
        if(allcompanySet.empty())
            return Res; //return empty list

        // now we need a all companies code which represent it in a key in BST i will get it in a new list

        DLLComp<String> companiesCode = allcompanySet.getKeys();

        // here the traverse of all company code i use for because while i need to check last element

        companiesCode.findFirst();
        for(int i = 1 ; i<= companiesCode.size();i++) {
            boolean curFound= allcompanySet.find(companiesCode.retrieve()); // i use find method to reach the desired company
            if(curFound) {
                StockHistory curCompany= allcompanySet.retrieve();	// here i reached a desired or current company
                TimeSeries<StockData> Tseries = curCompany.getTimeSeries();
                DLL<DataPoint<StockData>> DataPointInRange= Tseries.getDataPointsInRange(startDate, endDate);

                //traverse DataPointInRange
                DataPointInRange.findFirst();
                double start_close=DataPointInRange.retrieve().value.close; // i took start close
                while (!DataPointInRange.last()) {

                    DataPointInRange.findNext();
                }
                double end_close = DataPointInRange.retrieve().value.close; // i took end close
                double stockperformence= (end_close - start_close)/ start_close ;
                //optional i substring csr

                String company_name = companiesCode.retrieve().substring(0, companiesCode.retrieve().lastIndexOf("."));

                CompPair<String,Double> Pair = new CompPair <>(company_name ,stockperformence ) ;
                Res.insert(Pair);

            }//end of if

            Res.sort(true);// because i want it decresing  order
            companiesCode.findNext(); // all previous step in one company


        }// end of for

        return Res;



    }// end of method

    @Override
        public DLLComp<CompPair<String, Long>> getSortedByVolume(Date startDate, Date endDate) {

            DLLComp<CompPair<String, Long>> compList = new DLLCompImp <CompPair<String, Long>>();
            DLLComp <String> compCodes = DataSet.getAllCompanyCodes();

            if(!compCodes.empty()) { // 1st if
                compCodes.findFirst();
                for (int i = 0 ; i < compCodes.size() ; i++) { // 1st for
                    String companyCode = compCodes.retrieve();
                    DLL <DataPoint<StockData>> data = DataSet.getStockHistory(companyCode).getTimeSeries().getDataPointsInRange(startDate, endDate);
                    Long volume = Long.valueOf(0); // valueOf() is another way to create an object of type Long
                    // this syntax (Long volume = new Long(0);) causes a compile error
                    if (!data.empty()) { // 2nd if
                        data.findFirst();
                        for (int j = 0; j < data.size() ; j++) { // 2nd for
                            volume = volume + data.retrieve().value.volume;
                            data.findNext();
                        } // end 2nd for
                    }// end 2nd if

                    CompPair<String, Long> values = new CompPair<String, Long>(companyCode, volume);
                    compList.insert(values);
                    compCodes.findNext();
                }// end 1st for
                compList.sort(false);
            }// end 1st if
            return compList;
        }// end getSortedByVolume method


    @Override
    public DLLComp<CompPair<Pair<String, Date>, Double>> getSortedByMSDPI(Date startDate, Date endDate) {

        DLLComp<CompPair<Pair<String,Date>, Double>> comp = new DLLCompImp<CompPair<Pair<String, Date>,Double>>();

        DLLComp <String> companies = DataSet.getAllCompanyCodes();

        companies.findFirst();

        for (int i = 0; i< companies.size() ; i++) {

            String compName = companies.retrieve();
            Pair<String, Date> compData = null ;
            double MSPDI = 0;
            Date maxDate = new Date();


            DLL <DataPoint<StockData>> data = DataSet.getStockHistory(compName).getTimeSeries().getDataPointsInRange(startDate,endDate);

             if (!data.empty()){
                 DLLComp <CompPair<Date,Double>> days = new DLLCompImp<CompPair<Date,Double>>();
                 data.findFirst();

                 while (!data.last()){

                     double calcSPDI = (data.retrieve().value.close - data.retrieve().value.open/data.retrieve().value.open);

                     CompPair<Date, Double> result = new CompPair <Date, Double> (data.retrieve().date, calcSPDI);

                     days.insert(result);
                     data.findNext();
                 }// while

                 days.sort(true);
                 maxDate= days.getMax().first;
                 MSPDI = (days.getMax().second);

                 compData = new Pair<String, Date> (compName,maxDate);
                 CompPair<Pair<String, Date>, Double> res = new CompPair<Pair<String,Date>, Double> (compData, MSPDI);

                 comp.insert(res);

             }
              companies.findNext();

             comp.sort(false);

        }

    return comp ;

    }// method
    
    
    
    
    
    
    
    
    
}
