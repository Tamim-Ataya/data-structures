package apq;


//Entry class will handle Entry objects. Each object has vars Key, Value, indexMin, indexMax
//Accessor methods.


public class Entry {

	Heap heap;
	private int key;
	private String value;
	private int index, indexL, indexR, indexP;
	
	
	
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
	
	public void setIndex(int i) { //sets all indexes at once :p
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
	
	public int getIndexR(){ return this.indexR; }
	
	public int getIndexP() {
		return this.indexP;
	}
}
