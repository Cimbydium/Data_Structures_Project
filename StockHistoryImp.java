import java.util.Date;

public class StockHistoryImp implements StockHistory{

    TimeSeries<StockData> timeSeries ;
    String companyCode;

    public StockHistoryImp () {

        timeSeries = new TimeSeriesImp<StockData>();

    } // constructor

    // Returns the number of elements in the history.
    public int size() {

        return timeSeries.size() ;
    }

    // Returns true if the history is empty, false otherwise.
    public boolean empty() {

        return timeSeries.empty();
    }

    // Clears all data from the storage.
    public void clear () {

       timeSeries = new TimeSeriesImp<StockData>();
       // easier to create a new one to discard older storage rather than remove every element.
    }

    // Returns company code.
    public String getCompanyCode() {

        return companyCode;
    }

    // Sets company code.
    public void SetCompanyCode(String companyCode) {

        this.companyCode = companyCode ;
    }
    
    // Returns stock history as a time series.
    public TimeSeries<StockData> getTimeSeries() {

        return timeSeries;
    }

    // Retrieves StockData for a specific date, or null if no data is found.
    public StockData getStockData (Date date){

      return timeSeries.getDataPoint(date) ;
    }

    // Adds a new StockData and returns true if the operation is successful, false otherwise.
    public boolean addStockData(Date date, StockData stockData){

        return timeSeries.addDataPoint(new DataPoint<>(date, stockData));
    }

    // Remove the StockData of a given date, and returns true if the operation is successful, false otherwise.
    public boolean removeStockData(Date date) {

        return timeSeries.removeDataPoint(date);
    }
    public static void main(String[] args) {
        
        // TODO code application logic here
        StockData st1 = new StockData(8,11,5,10,20);
        StockData st2 = new StockData(12,14,10,11,30);
        StockData st3 = new StockData(10,13,7,12,50);
        StockData st4 = new StockData(11,15,10,13	,50);
        StockData st5 = new StockData(10,16,9,14,40);
        StockData st6 = new StockData(10,13,7,12,50);
        StockData st7 = new StockData(80,110,50,100,200);
        
        DataPoint <StockData> dp1 = new DataPoint <StockData> (new Date("1/1/2024"), st1);
        DataPoint <StockData> dp2 = new DataPoint <StockData> (new Date("2/1/2024"), st2);
        DataPoint <StockData> dp3 = new DataPoint <StockData> (new Date("3/1/2024"), st3);
        DataPoint <StockData> dp4 = new DataPoint <StockData> (new Date("4/1/2024"), st4);
        DataPoint <StockData> dp5 = new DataPoint <StockData> (new Date("5/1/2024"), st5);
        DataPoint <StockData> dp6 = new DataPoint <StockData> (new Date("6/1/2024"), st6);
        DataPoint <StockData> dp7 = new DataPoint <StockData> (new Date("1/1/2024"), st7);
        
        System.out.println("************* using of addStockData");
        //TimeSeries <StockData> dates_new = new TimeSeriesImp <StockData>();
        StockHistory dates_new = new StockHistoryImp();
        dates_new.addStockData(new Date ("2/1/2024"), st2);
        dates_new.addStockData(new Date ("4/1/2024"), st4);
        dates_new.addStockData(new Date ("5/1/2024"), st5);
        dates_new.addStockData(new Date ("1/1/2024"), st1);
        dates_new.addStockData(new Date ("6/1/2024"), st6);
        dates_new.addStockData(new Date ("3/1/2024"), st3);
        
        System.out.println("************* using of getStockData");
        System.out.println(dates_new.getStockData(new Date ("4/1/2024")));
        
        
        System.out.println("************* setCompanyCode & getCompanyCode");
        dates_new.SetCompanyCode("Manal Company");
        System.out.println(dates_new.getCompanyCode());
        
        System.out.println("************* removeStockData");
        System.out.println("before remove " + dates_new.getStockData(dp7.date));
        dates_new.removeStockData(dp7.date);
        if (dates_new.getStockData(dp7.date) == null)
            System.out.println("after remove " + "no such date");
        else
        System.out.println("error // data returned " + dates_new.getStockData(dp7.date));
        
        
        System.out.println("************* getTimeSeries");
        DLL<DataPoint<StockData>> dll1= dates_new.getTimeSeries().getAllDataPoints();
        if (! dll1.empty())
        {
            
            dll1.findFirst();
            for ( int i=0; i< dll1.size() ; i++)
            {
                System.out.println(dll1.retrieve());
                dll1.findNext();
            }
       }
        else
            System.out.println("empty list");
        

        System.out.println("************* getAllDataPointsInRange");
        DLL<DataPoint<StockData>> dll2= dates_new.getTimeSeries().getDataPointsInRange(new Date("2/1/2024"), new Date("4/30/2024"));
        if (! dll2.empty())
        {
            dll2.findFirst();
            for ( int i=0; i< dll2.size() ; i++)
            {
                System.out.println(dll2.retrieve());
                dll2.findNext();
            }
       }
        else
            System.out.println("empty list");
    }
}
   