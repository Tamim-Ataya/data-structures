package apq;

//main ADT i suppose still to be decided if i use one heap amd toggle it whenever necessary or have 2 heaps a min and max.
//I think 1 heap only because having 2 heaps and preforming every operation on both is too much
//2 heaps only better when actually using toggle operation dont know how many times though.
//To access my entries data i need to first get them 

public class APQ {

	public static void main(String args[]) {
		APQ test = new APQ();
		test.insert(1, "one");
		test.insert(2, null);
		test.insert(4, null);
		test.insert(12, null);
		test.insert(14, null);
		test.insert(0, null);
		test.insert(32, null);
		test.insert(13, null);
		test.insert(34, null);
		test.insert(0, null);
		test.insert(55, null);
		test.print();
		System.out.println();
		test.toggle();
		test.print();
		test.toggle();
		System.out.println();
		test.print();
//		System.out.println();
//		test.toggle();
//		test.print();
//		test.toggle();
//		System.out.println();
//		test.print();

	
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
		if (heap.isMin) {// implement min and max heaps
			e.setKey(k);

			if (k < oldKey)
				heap.upHeap(e);
			else if (k > oldKey)
				heap.downHeap(e);
		} else {
			e.setKey(k);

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
		if (n < heap.heap.length && n >= 0)
			return heap.heap[n];
		else {
			System.out.println("Error n out of bounds");
			return null;
		}
	}

	public void print() {
		for (int i = 0; i < heap.heap.length; i++) {
			if (heap.heap[i] != null)
				System.out.println(heap.heap[i].getKey() + " key\t\t" + heap.heap[i].getIndex() + " index");
		}
	}

	public void merge() { 
		heap.merge(heap, heap); 
	}
	 

}
