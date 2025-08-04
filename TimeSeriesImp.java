import java.util.Date;

public class TimeSeriesImp<T> implements  TimeSeries<T>
{
    DLLComp<CompPair<DataPoint<T>, Date>> DataPoints;
    
    
    public TimeSeriesImp() {
        DataPoints = new DLLCompImp<CompPair<DataPoint<T>, Date>>();
    } 
    // Returns the number of elements in the time series.
    public int size() {
        return DataPoints.size();
    }

    // Returns true if the time series is empty, false otherwise.
    public boolean empty() {
        return DataPoints.empty();
    }

    // Retrieves the data corresponding to a specific date. This method returns the
    // data point for the specified date, or null if no such data point exists.
    public T getDataPoint(Date date) {
    		  DataPoints.findFirst();
    		  while (!DataPoints.last()) { //case 1
    		    if(DataPoints.retrieve().second.equals(date))
    				return DataPoints.retrieve().first.value; 
    			DataPoints.findNext();
    		  } 
    		  if(DataPoints.retrieve().second.equals(date)) //case 2: check last date
    				return DataPoints.retrieve().first.value; 
    		  return null; //case 3
    		}

    
    // Return all dates in increasing order.
    public DLL<Date> getAllDates() {
    if (DataPoints.empty()) //case 1
		return null; 
	DataPoints.sort(true);
	DLL<Date> dates = new DLLImp<Date>(); 
	DataPoints.findFirst();
	while (!DataPoints.last()) {
		dates.insert(DataPoints.retrieve().second);
		DataPoints.findNext();
	}
	dates.insert(DataPoints.retrieve().second); //insert last date
	return dates; 
    }

    // Returns min date. Time series must not be empty.
    public Date getMinDate()
    {
        DataPoints.sort(true);
        return DataPoints.getMin().second;
    }

    // Returns max date. Time series must not be empty.
    public Date getMaxDate() {
    DataPoints.sort(true);
    DataPoints.findFirst();
    while (!DataPoints.last())
	   DataPoints.findNext();
    DataPoints.findNext();
return DataPoints.retrieve().second; 
}

    // Adds a new data point to the time series. If successful, the method returns
    // true. If date already exists, the method returns false.
    public boolean addDataPoint(DataPoint<T> dataPoint)
    {
    	CompPair<DataPoint<T>, Date> newDataPoint = new CompPair<DataPoint<T>, Date>(dataPoint, dataPoint.date);
		//case 1
		if (DataPoints.empty()) { 
			DataPoints.insert(newDataPoint);
			return true; 
		}
		//case 2
		DataPoints.findFirst();
		do {
			if (DataPoints.retrieve().second.equals(dataPoint.date)) // check if the date already exists
				return false; 
			DataPoints.findNext();
		} while (!DataPoints.last());
		if (DataPoints.retrieve().second.equals(dataPoint.date)) // check if the last date already exists
			return false; 
		DataPoints.insert(newDataPoint); 
		return true; 
    }

    // Updates a data point. This method returns true if the date exists and the
    // update was successful, false otherwise.
    public boolean updateDataPoint(DataPoint<T> dataPoint) {
    DataPoints.findFirst();
	//case 1
	for (int i = 0 ; i < DataPoints.size() ; i++) {
		if (DataPoints.retrieve().second.equals(dataPoint.date)) {
			CompPair<DataPoint<T>, Date> updatedDataPoint = new CompPair<DataPoint<T>, Date>(dataPoint, dataPoint.date);
			updatedDataPoint.first = DataPoints.retrieve().first; 
			updatedDataPoint.second = DataPoints.retrieve().second;
			return true; 
		}
		DataPoints.findNext();
	} //end for	
	//case 2 
	return false;
}
    

    // Removes a data point with given date from the time series. This method
    // returns true if the data point was successfully removed, false otherwise.
    public boolean removeDataPoint(Date date)
    {
        if (DataPoints.empty())
            return false;
        
        DataPoints.findFirst();
        for ( int i = 0 ; i < DataPoints.size() ; i++)
        {
            if ( DataPoints.retrieve().second.compareTo(date) == 0)
            {
                DataPoints.remove();
                return true;
            }
            DataPoints.findNext();
        }
        return false;
    }

    // Retrieves all data points in the time series as a DLL that is sorted in
    // increasing order of date.
    public DLL<DataPoint<T>> getAllDataPoints() {
        DLL<DataPoint<T>> AllDataPoints_Sorted =  new DLLImp<DataPoint<T>>();
        if (! DataPoints.empty()) {
            DataPoints.sort(true);
            
            DataPoints.findFirst();
            for ( int i = 0 ; i < DataPoints.size() ; i++) {
                AllDataPoints_Sorted.insert(DataPoints.retrieve().first);
                DataPoints.findNext();
            }
        }
        return AllDataPoints_Sorted;
    }

    // Gets data points from startDate to endDate inclusive. If startDate is null,
    // fetches from the earliest date. If endDate is null, fetches to the latest
    // date. Returns sorted list in increasing date order.
   
    public DLL<DataPoint<T>> getDataPointsInRange(Date startDate, Date endDate) { //by Almasah
    	 
 	   DLL<DataPoint<T>>  Sorted_Data_points = getAllDataPoints(); 
 	   DLL<DataPoint<T>> DataPointsInRange =  new DLLImp<>();
 	   
 	 //special case 1
 	   
 	   if(Sorted_Data_points.empty()) {
 		   return DataPointsInRange; 
 	   }
 	   
 	   
 	   //special case 2
 	   if(startDate!=null &&endDate != null ) {
 	   if(startDate.compareTo(endDate)>0 ) 
 		   return DataPointsInRange;
 	   }
 	   
 	   
 	   Sorted_Data_points.findFirst();
 	   while(startDate != null && !Sorted_Data_points.last() && Sorted_Data_points.retrieve().date.compareTo(startDate) <0 ) {
 		   Sorted_Data_points.findNext();  
 	   }
 	   
 	   while (!Sorted_Data_points.last() && (Sorted_Data_points.retrieve().date.compareTo(endDate) <= 0 ||endDate == null )) {
 		   DataPointsInRange.insert(Sorted_Data_points.retrieve());
 		   Sorted_Data_points.findNext();    
 	   }
 	   
 	   if (endDate == null || Sorted_Data_points.last() &&  Sorted_Data_points.retrieve().date.compareTo(endDate) <= 0   ) {
 		   DataPointsInRange.insert(Sorted_Data_points.retrieve());
 	   }
 	   
 	   return DataPointsInRange ;
 	   
    }
    
}