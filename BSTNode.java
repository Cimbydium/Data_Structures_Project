
class BSTNode <K extends Comparable<K>, T> {	
			public BSTNode <K,T> right, left; 
			public K key; 
			public T data; 
			
			BSTNode(K k, T val) { //1st constructor
				key = k; 
				data = val; 
				right = left = null; 
			}
			
			BSTNode(K k, T val, BSTNode<K,T> l, BSTNode<K,T> r ) { //2nd constructor 
				key = k; 
				data = val; 
				right = r;
			    left = l; 
			}
		} //end class BSTNode 