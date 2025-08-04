

public class BST <K extends Comparable<K>, T> implements Map <K, T> {
	 public BSTNode<K,T> root, current; 
	 public  int count;
	  
	 public BST(){
		  root = current = null; 
		  count = 0; 
	  }
	  
		// Returns the number of elements in the map.
	  public int size() {
		  return count;  
	  }

			// Return true if the tree is empty. Must be O(1).
	  public boolean empty() {
		  return root == null; 
	  }

			// Removes all elements in the map.
	   
	  public void clear() {
		  root = current = null; 
		  count = 0;
	  }

			// Return the key and data of the current element
	   public T retrieve() {
		  return current.data; 
	  }
			// Update the data of current element.
	  public void update(T e) {
		  current.data = e; 
	  }

			// Search for element with key k and make it the current element if it exists.
			// If the element does not exist the current is unchanged and false is returned.
			// This method must be O(log(n)) in average.
	  public boolean find(K key) {
		 
		  BSTNode<K,T> p = root;

          if(empty()) //case 1
                  return false;

          while(p != null) { //case 2
                  if(p.key.compareTo(key) == 0) { 
                          current = p;
                          return true;
                  }
                  else if(key.compareTo(p.key) < 0) 
                          p = p.left;
                  else 
                          p = p.right;
          }
          return false;
	  }
      
			// Return the number of key comparisons needed to find key.
	  public int nbKeyComp(K key) {
		  BSTNode <K,T> p = root;
		  int count = 0; //int count the number of key comparisons needed 
	        
		  if(empty()) //case 1
	            return count;

	       while(p != null) { //case 2
	           count++;
	           if(p.key.compareTo(key) == 0) {
	               current = p;
	               break;
	           }         
	           else if(key.compareTo(p.key) < 0)
	                p = p.left;
	           else
	                p = p.right;
	            }
	         return count;
	  }
			// Insert a new element if does not exist and return true. The current points to
			// the new element. If the element already exists, current does not change and
			// false is returned. This method must be O(log(n)) in average.
	  public boolean insert(K key, T data) {
		  
		  BSTNode<K, T> newNode = new BSTNode<>(key, data);
		  if(empty()) {
              current = root = newNode; 
              count ++;
              return true;
          }
		  BSTNode<K, T> p = root; 
		  BSTNode<K, T> q = null; 
		  while (p != null) { 
			 if (p.key.compareTo(newNode.key) == 0)
				 return false; 
			 else if (newNode.key.compareTo(p.key) < 0) {
				 q = p; 
				 p = p.left;
			 }
			 else {
				 q = p; 
				 p = p.right; 
			 }
		  }
			 if (newNode.key.compareTo(q.key) < 0) {
				 q.left = newNode; 
				 current = q.left; 
			 }
			 
			 else {
				 q.right = newNode; 
				 current = q.right; 
			 }
			 count++; 
			 return true; 	 
			 }
	
			// Remove the element with key k if it exists and return true. If the element
			// does not exist false is returned (the position of current is unspecified
			// after calling this method). This method must be O(log(n)) in average.
	  public boolean remove(K key) {
		 
		  Boolean removed = new Boolean(false); 
		  BSTNode<K,T> p = remove_aux(key, root, removed); 
		  if (current.key.compareTo(key) == 0)
			  current = root = p; 
		  if (removed) //removed = true
			  count --; 
		  return removed; 
	  }
	  
	  //Traverse the tree to find the key and handle the three cases of remove
	  public BSTNode<K,T> remove_aux(K key, BSTNode<K,T> p, Boolean flag) {
		  BSTNode<K,T> q, child = null; 
		  if (p == null)
			  return null; 
		  if (key.compareTo(p.key) < 0)
			  p.left = remove_aux(key, p.left, flag);
		  else if (key.compareTo(p.key) > 0)
			  p.right = remove_aux(key, p.right, flag);
		  else {
			  flag = true; 
			  if (p.left != null && p.right != null) {
				  q = find_min(p.right);
				  p.key = q.key; 
				  p.data = q.data; 
				  p.right = remove_aux(q.key, p.right, flag); 
			  }
			  else {
				  if (p.right == null) //one child in the left
					  child = p.left; 
				  else if (p.left == null) //one child in the right
					  child = p.right; 
				  return child; 
			  }
		  }
		  return p; 	  
			  }
	  // Find left-most (minimum key node) node in any tree p
	  public BSTNode<K,T> find_min(BSTNode<K,T> p) {
		  if ( p == null)
			  return null; 
		  while (p.left != null)
			  p = p.left; 
		  return p; 
	  }

			// Return all keys in the map as a list sorted in increasing order.
	  public DLLComp<K> getKeys() {
		  DLLComp<K> dllcomp = new DLLCompImp<K>();
          inOrderTraversal(root, dllcomp);
          return dllcomp;
      }
      
      private void inOrderTraversal(BSTNode<K,T> node,DLLComp<K> dllcomp) {
          if (node == null)
              return;
          inOrderTraversal(node.left, dllcomp);
          dllcomp.insert(node.key);
          inOrderTraversal(node.right, dllcomp);  
      }
      
   


}
