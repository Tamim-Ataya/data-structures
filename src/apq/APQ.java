package apq;

//main ADT i suppose still to be decided if i use one heap amd toggle it whenever necessary or have 2 heaps a min and max.
//I think 1 heap only because having 2 heaps and preforming every operation on both is too much
//2 heaps only better when actually using toggle operation dont know how many times though.
//To access my entries data i need to first get them 

public class APQ {
	
	public static void main(String args[]) {
		APQ test = new APQ();
		test.insert(3, "one");
		test.insert(6, "two");
		test.insert(4, "two");
		test.insert(5, "two");
		test.insert(2, "two");
		test.insert(7, "two");
		test.insert(9, "two");
		test.insert(8, "two");
		test.insert(10, "two");
		test.insert(1, "two");
		test.insert(20, null);
		test.print();
		System.out.println("Min heap finished\n");
		test.toggle();
		test.print();
		test.insert(12, null);
		System.out.println();
		test.print();
	}
	
	Heap heap;

	public APQ() {
		this.heap = new Heap();
	}
	
	
	public void toggle() {
		heap.toggle();
	}

	public Entry removeTop() {
		return heap.remove(heap.heap[0]);
	}
	
	public Entry insert(int k, String v){
		Entry e = new Entry(k, v);
		heap.insert(e);
		return e;
	}
	
	public Entry top() {
		return heap.heap[0];
	}
	
	public Entry remove(Entry e) {
		return heap.remove(e);
	}

	public int replaceKey(Entry e, int k) {
		//implement min and max heaps
		int oldKey = e.getKey();
		e.setKey(k);
		
		if(k < oldKey)
			heap.upHeap(e);
		else if (k > oldKey)
			heap.downHeap(e);
	
		return oldKey;
	}
	
	public String replaceValue(Entry e, String v) {
		String oldValue = e.getValue();
		e.setValue(v);
		
		return oldValue;
	}
	public String state() {
		if(heap.isMin)
			return "Min";
		else
				return "Max";		
	}
	
	public boolean isEmpty() {
		if(heap.heap[0] == null)
			return true;
		else 
			return false;
	}
	
	public int size() {
		return heap.firstEmpty;
	}
	
	public Entry peekAt(int n) {
		if(n<heap.heap.length && n>=0)
			return heap.heap[n];
		else {
			System.out.println("Error n out of bounds");
			return null;
		}
	}
	
	public void print() {
		for(int i=0; i<heap.heap.length; i++) {
			if(heap.heap[i] !=null)
				System.out.println(heap.heap[i].getKey()+ " key\t"+heap.heap[i].getIndex()+ " index");
		}
	}
	
	
}
