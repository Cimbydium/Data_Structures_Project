import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
import java.io.BufferedReader;

public class StockDataLoaderImp implements StockDataLoader {
	
	
	

Map<String, StockHistoryDataSetImp> dataSet ;

public StockDataLoaderImp () {

    dataSet = new BST<String, StockHistoryDataSetImp> ();
    // because we upload data from StockHistoryDataSetImp.

}// constructor


    // Loads and adds stock history from the specified CSV file. The code of the
    // company is the basename of the file. This method returns null if the
    // operation is not successful. Errors include, non-existing file, incorrect
    // format, repeated dates, dates not sorted in increasing order, etc.

   public StockHistory loadStockDataFile(String fileName){
    StockHistory stockH = new StockHistoryImp();

    try {
        File file = new File (fileName);
        stockH.SetCompanyCode(file.getName().substring(0,file.getName().indexOf(".csv")));
        Scanner reader = new Scanner (file);

        String line = reader.nextLine();
         while (reader.hasNext())
         {
             line = reader.nextLine();
             String[] data = line.split(",");
             String [] dateS = data[0].split("-");

             Date nDate = new Date (dateS[0]+ "/"+ dateS[1]+"/"+ dateS[2]);
             double open = Double.parseDouble(data[1]);
             double high = Double.parseDouble(data[2]);
             double low = Double.parseDouble(data[3]);
             double close = Double.parseDouble(data[4]);
             long volume = Long.parseLong(data[5]);

             StockData stockData = new StockData(open, close, high, low, volume);
               if (!stockH.addStockData(nDate, stockData))
                   throw new Exception();

               // code for checking order

         }// while
        reader.close();

    }
        catch (Exception excep){
        excep.printStackTrace();
        return null;
        }
    return stockH;
    }

    // Loads and returns stock history data from all CSV files in the specified
    // directory. This method returns null if the operation is not successful (see
    // possible errors in the method loadStockDataFile).

   public StockHistoryDataSet loadStockDataDir(String directoryPath){
        StockHistoryDataSet dataSet = new StockHistoryDataSetImp ();

        try {
            final File allFiles = new File(directoryPath);
            for (final File entry : allFiles.listFiles())
            {
                if(entry.getName().contains(".csv"))
                {
                    StockHistory stockH = loadStockDataFile(entry.getPath());
                    if (  ! dataSet.addStockHistory(stockH))
                        throw new Exception();
                }

            }
        }
            catch(Exception exc)
        {
            return null;
        }
            return dataSet;

    }

}
