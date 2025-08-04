import java.util.Date;

public class NumericTimeSeriesImp implements NumericTimeSeries {
	
	TimeSeries<Double> TimeS ;

    public NumericTimeSeriesImp(){

        TimeS = new TimeSeriesImp<Double>();

    }// constructor


    // Calculates and returns the moving average of the data points over a specified
    // period. The value period must be strictly positive. If the time series is
    // empty, the output must be empty.
   public NumericTimeSeries calculateMovingAverage(int period){

       NumericTimeSeries movingAverage = new NumericTimeSeriesImp();

        if (period <= 0 || empty()) {
            return new NumericTimeSeriesImp(); // Returns empty output
        }

        DLL<DataPoint<Double>> mvData = TimeS.getAllDataPoints();
        double sum = 0;

        for(int i = 0 ; i<= mvData.size()- period; i++) {

            mvData.findFirst();

            for (int j = i ; j < i && !mvData.last() ; j++)

                mvData.findNext();

                 Date first = mvData.retrieve().date;
                 for (int i2= 1 ; i2 <= period ; i++) {
                sum += mvData.retrieve().value;
                 mvData.findNext();


                 movingAverage.addDataPoint(new DataPoint<Double>(first,sum/period));
            }// 3rd for
        }//1st for
        return movingAverage;
    }//

    // Returns the maximum value in the time series. Time series must not be empty.
   public DataPoint<Double> getMax() {

       DataPoint<Double> MaxDate = null ;

       if (!TimeS.empty()) {
           DLL<DataPoint<Double>> dp = TimeS.getAllDataPoints();
           dp.findFirst();
           MaxDate = dp.retrieve();
           for (int i = 0; i < dp.size(); i++) {
               if (MaxDate.value.compareTo(dp.retrieve().value) < 0)
                   MaxDate = dp.retrieve();
               dp.findNext();
           }// for

       }// if empty will return null

       return MaxDate ;
   }

    // Returns the minimum value in the time series. Time series must not be empty.
    public DataPoint<Double> getMin(){

    DataPoint<Double> MinDate = null ;

       if (!TimeS.empty()) {
        DLL<DataPoint<Double>> dp = TimeS.getAllDataPoints();
        dp.findFirst();
        MinDate = dp.retrieve();
        for (int i = 0; i < dp.size(); i++) {
            if (MinDate.value.compareTo(dp.retrieve().value) > 0)
                MinDate = dp.retrieve();
            dp.findNext();
        }// for

    }// if empty will return null

       return MinDate ;
}
    @Override
    public int size() {
        return TimeS.size();
    }

    @Override
    public boolean empty() {
        return TimeS.empty();
    }

    @Override
    public Double getDataPoint(Date date) {////
        return TimeS.getDataPoint(date);
    }

    @Override
    public DLL<Date> getAllDates() {
        return TimeS.getAllDates();
    }

    @Override
    public Date getMinDate() {
        return TimeS.getMinDate();
    }

    @Override
    public Date getMaxDate() {
        return TimeS.getMaxDate();
    }

    @Override
    public boolean addDataPoint(DataPoint<Double> dataPoint) {
        return TimeS.addDataPoint(dataPoint);
    }

    @Override
    public boolean updateDataPoint(DataPoint<Double> dataPoint) {
        return TimeS.updateDataPoint(dataPoint);
    }

    @Override
    public boolean removeDataPoint(Date date) {
        return TimeS.removeDataPoint(date);
    }

    @Override
    public DLL<DataPoint<Double>> getAllDataPoints() {
        return TimeS.getAllDataPoints();
    }

    @Override
    public DLL<DataPoint<Double>> getDataPointsInRange(Date startDate, Date endDate) {
        return TimeS.getDataPointsInRange(startDate, endDate);
    }

}
