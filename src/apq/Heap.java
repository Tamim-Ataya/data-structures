package apq;

//Student: Tamim Abusamhadaneh (40230282)

//Yeah basically has an array which stores my entries 
//Then execute methods on that array
//pretty much everything happens here, I handle the heap I implement methods ye :o
public class Heap{
	
	Entry heap [];					//Our array that implements the heap for APQ
	boolean isMin = true;			//...
	int firstEmpty; 				//used to show insertion node
	boolean lastEmpty = true; 		//used to know when to resize
	
	
	public Heap() {
		heap = new Entry [11];				
		firstEmpty = 0;				//constructors 
	}
	public Heap(int n) {			//this one used for when I know the exact size of needed heap
		heap = new Entry [n];
		firstEmpty = n;
	}
	
	//Entry inserted at known index then upheap is called. Upheap runs in O(log n) thus insertion is O(1) * O(log n) -> O(log n) for insert()
	public void insert(Entry e){
		if(lastEmpty) {
			heap[firstEmpty] = e;						//setting my insertion node = to inserted element
			e.setIndex(firstEmpty);							
			if(firstEmpty == heap.length-1)				//Just an if statement to help resize basically tells program to resize on next insertion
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
	
	//O(log n) time for upHeap() since at most it swaps O(log n) times up the height of the tree 
	public void upHeap(Entry e) {
		if(isMin) {
			while(e.getKey() < heap[e.getIndexP()].getKey()) 				//upheap just upheaps if condition is met
				swap(e, heap[e.getIndexP()]);	
		}	
		else {
			while(e.getKey() > heap[e.getIndexP()].getKey())
				swap(e, heap[e.getIndexP()]);
		}
	}
	
	//for swap() O(1) time since we know the index of all entries involved
	private void swap(Entry subject, Entry replacement) {
		int indexSubject = subject.getIndex();
		int indexReplacement = replacement.getIndex();						//swap, swaps the index of subject and replacement thus changing location in heap.
		heap[replacement.getIndex()] = subject;
		heap[subject.getIndex()] = replacement;
		subject.setIndex(indexReplacement);
		replacement.setIndex(indexSubject);
	}
	
	//We have the index of the entry we're removing and then we call downHeap. Thus it is O(1) * O(log n) -> O(log n) for remove()
	public Entry remove(Entry e) {
		Entry removed = e;
		if(e.getIndex() == firstEmpty -1) {									//if we're removing last node dont bother 
			heap[--firstEmpty] = null;
			lastEmpty = true;
			return removed;
		}

		Entry promoted = heap[firstEmpty-1];
		heap [e.getIndex()] = promoted;										//remove node the n replace with last node
		promoted.setIndex(e.getIndex());
		firstEmpty --;
		heap[firstEmpty] = null;
		

		if(isMin) {
			if(promoted.getKey() < e.getKey())
				upHeap(promoted);											//downheap and upheap...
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
	
	//At most the promoted node is swapped down the height of the tree which is O(log n) thus downHeap() is O(log n)
	public void downHeap(Entry e) {
		//downHeap for when the heap is a min heap
		if(isMin) {
			//Makes sure the right child is in range and that both left and child are not null and the key is bigger than one of its children 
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
	 		 }
			
			//For cases where only the left child exists and the key is bigger than it
			while(e.getIndexR() < firstEmpty+1 && heap[e.getIndexL()] != null && e.getKey() > heap[e.getIndexL()].getKey()) {
					swap(e, heap[e.getIndexL()]);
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
			while(e.getIndexR() < firstEmpty+1 && heap[e.getIndexL()] != null && e.getKey() < heap[e.getIndexL()].getKey()) {
					swap(e, heap[e.getIndexL()]);
			}
		}
	}
		
	//runs in O(n) time. Auxiliary space O(n)
	private void resize() {
		Entry [] bigger = new Entry[heap.length * 2];
        for (int i = 0; i < heap.length; i++) {						//resizes heap(array) doubles its size
            bigger [i] = heap[i];
        }
        heap = bigger;	
	}
	
	//we do n/2 of theoretical log n operations. However it is not O(nlogn) since a maximum of 1 operation could have logn time meaning we get -> O(n) time complexity of toggle()
 	public void toggle() {
		if(isMin) {
			isMin = false;
			for(int i = (firstEmpty/2) -1; i >= 0; i--) 			//change from min to max...
				downHeap(heap[i]);
			}
		else{
			isMin = true;
			for(int i = (firstEmpty/2) -1; i >= 0; i--)
				downHeap(heap[i]);
		}
 	}
 	
	//Auxiliary space is O(N) time complexity is O(nlogn)
	public Entry peekAt(int n) {
		Heap temp = new Heap(this.firstEmpty);
		temp.firstEmpty =0;
		temp.isMin = this.isMin;
		for(Entry e : this.heap) {
			if(e != null) {											//returns nth smallest or boggest key by you know...
			Entry copy = new Entry(e.getKey(), e.getValue());
			temp.insert(copy);
			}
		}	
		for(int i = 0; i < n-1; i++) {
			temp.remove(temp.heap[0]);
		}
		for(int i = 0; i < this.firstEmpty; i++)
			if(this.heap[i].getKey() == temp.heap[0].getKey())
				return this.heap[i];
		return temp.heap[0];
	}
	
	//do O(n + m) for new array, + downHeap of new array which is O(n + m) thus method merge is O(n) auxiliary space O(n + m)
	public void merge(Heap primary, Heap secondary) {
		Heap merged = new Heap(primary.firstEmpty + secondary.firstEmpty);
		if(!primary.isMin)
			merged.isMin = false;
		for(int i = 0; i < primary.firstEmpty; i++)
			merged.heap[i] = primary.heap[i];
		for(int i = 0; i < secondary.firstEmpty; i++) {								//yeah merges pretty much :/
			merged.heap[primary.firstEmpty + i] = secondary.heap[i];
			secondary.heap[i].setIndex(i + primary.firstEmpty);
		}
		for(int i = (merged.firstEmpty/2) -1; i >= 0; i--)
			merged.downHeap(merged.heap[i]);
		
		primary.heap = merged.heap;
		primary.firstEmpty = merged.firstEmpty;
		primary.lastEmpty = merged.lastEmpty;
	}
}
