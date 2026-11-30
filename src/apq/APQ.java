package apq;

//Student: Tamim Abusamhadaneh (40230282)

//Create Heap object then calls methods 
//yeah nothing much happens here ngl just calls to methods in Heap class. Some unique methods like replaceKey but thats about it :p
//I guess this is what an ADT is idk

public class APQ {
	
	public static void main(String args[]) {
		APQ test = new APQ();
		test.insert(1, null);
		test.insert(0, null);
		test.insert(4, null);
		System.out.println(test.peekAt(2));
	}
	Heap heap;
	
	public APQ() {
		this.heap = new Heap();
	}

	public void toggle() {
		heap.toggle();
	}

	public Entry removeTop() {
		if (heap.heap[0] != null)
			return heap.remove(heap.heap[0]);
		else
			return null;
	}

	public Entry insert(int k, String v) {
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
		int oldKey = e.getKey();
		e.setKey(k);
		if (heap.isMin) {
			if (k < oldKey)
				heap.upHeap(e);
			else if (k > oldKey)					//Replaces key then checks if heap is min/max, then checks if the new key is bigger/smaller and acts accordingly
				heap.downHeap(e);
		} 
		else {

			if (k > oldKey)
				heap.upHeap(e);
			else if (k < oldKey)
				heap.downHeap(e);
		}
		return oldKey;
	}

	public String replaceValue(Entry e, String v) {
		String oldValue = e.getValue();
		e.setValue(v);

		return oldValue;
	}

	public String state() {
		if (heap.isMin)
			return "Min";
		else
			return "Max";
	}

	public boolean isEmpty() {
		if (heap.heap[0] == null)
			return true;
		else
			return false;
	}

	public int size() {
		return heap.firstEmpty;
	}

	public Entry peekAt(int n) {
		if (n < heap.heap.length && n >= 0) {
			return heap.peekAt(n);
		}
			
		else {
			System.out.println("Error n out of bounds");
			System.exit(0);
			return null;
		}
	}

	public void merge(APQ secondary) { 
		heap.merge(this.heap, secondary.heap); 
	}
	
	public void print() {
		for (int i = 0; i < heap.heap.length; i++) {															
			if (heap.heap[i] != null)
				System.out.println(heap.heap[i].getKey() + " key\t\t" + heap.heap[i].getIndex() + " index");
		}
		System.out.println();
	}
}
