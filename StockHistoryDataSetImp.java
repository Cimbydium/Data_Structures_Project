//it seems like class user of class BST

import java.util.Date;

public class StockHistoryDataSetImp implements StockHistoryDataSet {

	
	Map<String,StockHistory> allStock_set;
	
	public StockHistoryDataSetImp() {
		allStock_set = new BST<String,StockHistory>();
	}
	
	
	@Override
	public int size() {
		return allStock_set.size();
	}

	@Override
	public boolean empty() {
		return allStock_set.empty();
	}

	@Override
	public void clear() {
	    allStock_set.clear();

	}

	@Override
	public Map<String, StockHistory> getStockHistoryMap() {
		return allStock_set;
	}

	@Override
	public DLLComp<String> getAllCompanyCodes() {
		return allStock_set.getKeys();
	}

	@Override
	public StockHistory getStockHistory(String companyCode) {
		boolean Result = allStock_set.find(companyCode);
		if (Result)
		   return allStock_set.retrieve();
		else
			return null;
	}
	

	@Override
	public boolean addStockHistory(StockHistory StockHistory) {
		return allStock_set.insert(StockHistory.getCompanyCode(), StockHistory);
	}

	@Override
	public boolean removeStockHistory(String companyCode) {
		return allStock_set.remove(companyCode);
	}
	
	// maybe we need it in other classes
	
	
	public void addStockHistory(String compName ,StockHistory StockHistory) {
		allStock_set.insert(compName, StockHistory);
	}
}