package apq;

//Creation of a heap would mean initialising an array to utilise start at size 2 double as needed
//Toggle which switches the heap from a min to a max heap
//initial creatio nwould require a specific declaration of the mode
//This class handles heap methods insertions deletions of entries
//Basically my heap only stores pointers to locations in memory which hold my entry objects
public class Heap{
	
	Entry heap [];
	boolean isMin = true;
	int firstEmpty;
	boolean lastEmpty = true; 
	
	
	public Heap() {
		heap = new Entry [2];
		firstEmpty = 0;
	}
	public Heap(int n) {
		heap = new Entry [n];
		firstEmpty = 0;
	}
	
	//Entry inserted at known index then upheap is called. Upheap runs in O(log n) thus insertion is O(1) * O(log n) -> O(log n)
	public void insert(Entry e){
		if(lastEmpty) {
			heap[firstEmpty] = e;
			e.setIndex(firstEmpty);
			if(firstEmpty == heap.length-1)
				lastEmpty = false;
		}
		else {
			System.out.println("Heap is full. Doubling size now");
			resize();
			heap[firstEmpty] = e;
			e.setIndex(firstEmpty);
			lastEmpty = true;
		}	
		upHeap(e);
		firstEmpty ++;
	}
	
	//O(log n) time since at most it swaps O(log n) times up the height of the tree 
	public void upHeap(Entry e) {
		if(isMin) {
			while(e.getKey() < heap[e.getIndexP()].getKey()) 
				swap(e, heap[e.getIndexP()]);
		}
		else {
			while(e.getKey() > heap[e.getIndexP()].getKey())
				swap(e, heap[e.getIndexP()]);
		}
	}
	
	//O(1) time since we know the index of all entries involved
	private void swap(Entry subject, Entry replacement) {
		int indexSubject = subject.getIndex();
		int indexReplacement = replacement.getIndex();
		heap[replacement.getIndex()] = subject;
		heap[subject.getIndex()] = replacement;
		subject.setIndex(indexReplacement);
		replacement.setIndex(indexSubject);
	}
	
	//We have the index of the entry we're removing and then we call downHeap. Thus it is O(1) * O(log n)
	public Entry remove(Entry e) {
		Entry removed = e;
		if(e.getIndex() == firstEmpty -1) {
			heap[--firstEmpty] = null;
			lastEmpty = true;
			return removed;
		}

		Entry promoted = heap[firstEmpty-1];
		heap [e.getIndex()] = promoted;
		promoted.setIndex(e.getIndex());
		firstEmpty --;
		heap[firstEmpty] = null;
		

		if(isMin) {
			if(promoted.getKey() < e.getKey())
				upHeap(promoted);
			else
				downHeap(promoted);
		}
		else {
			if(promoted.getKey() > e.getKey())
				upHeap(promoted);
			else
				downHeap(promoted);
		}
		lastEmpty = true;
		return removed;
	}
	
	//At most the promoted node is swapped down the height of the tree which is O(log n) thus downHeap is O(log n)
	public void downHeap(Entry e) {
		//downHeap for when the heap is a min heap
		if(isMin) {
			//Makes sure the right child is in range and that both left and child are not null
			while(e.getIndexR() < firstEmpty+1 && heap[e.getIndexL()] != null && heap[e.getIndexR()] != null && (e.getKey() > heap[e.getIndexL()].getKey() || e.getKey() > heap[e.getIndexR()].getKey())){
					if(e.getKey() > heap[e.getIndexL()].getKey() && e.getKey() > heap[e.getIndexR()].getKey() ){
						if (heap[e.getIndexL()].getKey() > heap[e.getIndexR()].getKey())
							swap(e, heap[e.getIndexR()]);
						else
							swap(e, heap[e.getIndexL()]);
						}
					else if(e.getKey() > heap[e.getIndexL()].getKey())
						swap(e, heap[e.getIndexL()]);
					else 
						swap(e, heap[e.getIndexR()]);
					break;
	 		}
			
			//For cases where only the left child exists 
			while(e.getIndexR() < firstEmpty+1 && heap[e.getIndexL()] != null) {
				if(e.getKey() > heap[e.getIndexL()].getKey())
					swap(e, heap[e.getIndexL()]);
				else break;
			}
		}
		
		//downHeap for when the heap is a max heap
		else {
			while(e.getIndexR() < firstEmpty+1 && heap[e.getIndexL()] != null && heap[e.getIndexR()] != null && (e.getKey() < heap[e.getIndexL()].getKey() || e.getKey() < heap[e.getIndexR()].getKey())){
					if(e.getKey() < heap[e.getIndexL()].getKey() && e.getKey() < heap[e.getIndexR()].getKey() ){
						if (heap[e.getIndexL()].getKey() < heap[e.getIndexR()].getKey())
							swap(e, heap[e.getIndexR()]);
						else
							swap(e, heap[e.getIndexL()]);
						}
					else if(e.getKey() < heap[e.getIndexL()].getKey())
						swap(e, heap[e.getIndexL()]);
					else 
						swap(e, heap[e.getIndexR()]);
				
				}
	 		}
			while(e.getIndexR() < firstEmpty+1 && heap[e.getIndexL()] != null) {
				if(e.getKey() > heap[e.getIndexL()].getKey())
					swap(e, heap[e.getIndexL()]);
				else break;
			}
		}
	
	//we do nlogn operations and then separately do another nlogn operations thus -> O(nlogn)
 	public void toggle() {
		if(isMin) {
			isMin = false;
			//try doing for(Entry e : heap)
				//downheap(e)
			for(int i = 0; i < firstEmpty; i++)
				downHeap(heap[i]);
			for(int i = 0; i < firstEmpty; i++) 
				upHeap(heap[i]);
		}
		
		else{
			isMin = true;
			for(int i = 0; i < firstEmpty; i++) 
				downHeap(heap[i]);
			for(int i = 0; i < firstEmpty; i++) 
				upHeap(heap[i]);
		}
	}
	
	//runs in O(n) time. Auxiliary space O(n)
	private void resize() {
		Entry [] bigger = new Entry[heap.length * 2];
        for (int i = 0; i < heap.length; i++) {
            bigger [i] = heap[i];
        }
        heap = bigger;	
	}
	
	//do O(log n) insertions n times so O(nlogn) then do O(log m) insertions m times thus -> O((n+m)log(n+m))
	public void merge(Heap primary, Heap secondary) {
		Heap merged = new Heap(primary.firstEmpty + secondary.firstEmpty);
		if(!primary.isMin)
			merged.isMin = false;
		for(int i = 0; i < primary.firstEmpty; i++)
			merged.insert(primary.heap[i]);
		for(int i = 0; i < secondary.firstEmpty; i++)
			merged.insert(secondary.heap[i]);
		
		primary.heap = merged.heap;
		primary.firstEmpty = merged.firstEmpty;
		primary.lastEmpty = merged.lastEmpty;
	}
	
}
