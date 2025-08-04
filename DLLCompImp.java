public class DLLCompImp <T extends Comparable<T> > implements DLLComp<T>  {
	
    public DLL<T> dllList;
    private boolean increasing = true; 
    private Node<T> head; 

    public DLLCompImp() {
        dllList = new DLLImp<T>(); 
        head = null; 
    }
    
    @Override
    public int size() {
        return dllList.size();
    }

    @Override
    public boolean empty() {
        return dllList.empty();
                
    }

    @Override
    public boolean last() {
        return dllList.last();
    }

    @Override
    public boolean first() {
         return dllList.first();
    }

    @Override
    public void findFirst() {
        dllList.findFirst();
    }

    @Override
    public void findNext() {
        dllList.findNext();
    }

    @Override
    public void findPrevious() {
        dllList.findPrevious();
    }

    @Override
    public T retrieve() {
        return dllList.retrieve();
    }

    @Override
    public void update(T val) {
        dllList.update(val);
    }

    @Override
    public void insert(T val) {
        dllList.insert(val);
    }

    @Override
    public void remove() {
        dllList.remove();
    }

     // Method to swap two nodes' data
    private void swap(Node<T> n1, Node<T> n2) {
        T temp = n1.data;   
        n1.data = n2.data;  
        n2.data = temp;  
    }
    
    
    
    // Returns the maximum element . The list must not be empty .
    public T getMax () 
    {
        if ( empty())
            return null;
        
        this.findFirst();
        if (increasing )
        {
            while (!last())
                findNext();
        }
        return this.retrieve();
    }
    
    // Returns the maximum element . The list must not be empty .
    public T getMin () 
    {
        if ( empty())
            return null;
        
        findFirst();
        
        if (!increasing)
            
        {
            while ( !last() )
                this.findNext();
        }
        return this.retrieve();
    }
    
    
 // Method to sort the list (using selection sort)
    public void sort(boolean increasing) {  
        // Check if the list has more than one element
        if (head == null || head.next == null) {   // If the list has 0 or 1 element, it's already sorted
            return;
        }

        Node<T> current = head; 
        // Start sorting from the head of the list

        while (current != null) { 
            // Loop through the list until the current node is null
            Node<T> minMaxNode;

            // Determine whether to find the minimum or maximum node from the current position
            if (increasing) {
            	// If sorting in increasing order, find the maximum node from the current position
                minMaxNode = findMaxNodeFrom(current);
            } else { // If sorting in decreasing order, find the minimum node from the current position
                minMaxNode = findMinNodeFrom(current);
            }

            swap(current, minMaxNode); 
            // Swap the data of the current node with the found minimum or maximum node
            current = current.next;
        }
    }
    
    
 // Method to find the maximum node from a given node
    private Node<T> findMaxNodeFrom(Node<T> start) {
        Node<T> maxNode = start;
        Node<T> current = start;

        while (current != null) {
        	 // If the data of the current node is greater than the data of the current maximum node,
            // update the maximum node to the current node
            if (current.data.compareTo(maxNode.data) > 0) {
                maxNode = current;
            }
            current = current.next;
        }

        return maxNode;     // Return the node with the maximum data value
    }

    private Node<T> findMinNodeFrom(Node<T> start) {
        Node<T> minNode = start;
        Node<T> current = start;

        while (current != null) {
        	 // If the data of the current node is less than the data of the current minimum node,
            // update the minimum node to the current node
            if (current.data.compareTo(minNode.data) < 0) {
                minNode = current;
            }
            current = current.next;
        }

        return minNode;      // Return the node with the minimum data value
    }
    
    
    public static <T> void display (DLL<T> L) {
    	if (L.empty())
    		return;
    	L.findFirst();
    	while(!L.last()) {
    		System.out.println(L.retrieve());
    		System.out.println("num of exist element in list is" + L.size()); 
    	}
    }
 
}
