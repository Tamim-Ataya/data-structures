package apq;

//Student: Tamim Abusamhadaneh (40230282)
//Handles Entry objects just a bunch of getters and setters nothing to add to here

public class Entry {

	Heap heap;
	private int key;
	private String value;
	private int index, indexL, indexR, indexP;		//indexL is left child indexR is right child indexP is parent
	
	
	
	public Entry(int key, String value) {
		this.key = key;
		this.value = value;
	}
	
	public void setValue(String value) {
		this.value = value;
	}
	
	public void setKey(int key) {
		this.key = key;
	}
	
	public int getKey() {
		return key;
	}
	
	public String getValue() {
		return value;
	}
	
	public void setIndex(int i) { 						//Sets entries index and the index of its parents, left, and right child at once :p
		this.index = i;
		this.indexR = this.index*2 + 2;									
		this.indexL = this.index*2 + 1;
		if(((this.index-1)/2) >= 0)
			this.indexP = (this.index-1)/2;
		else this.indexP = 0;
	}
	
	public int getIndex() {
		return index;
	}

	public int getIndexL(){
		return this.indexL;
	}
	
	public int getIndexR(){ 
		return this.indexR; 
	}
	
	public int getIndexP() {
		return this.indexP;
	}
}
