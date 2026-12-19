package stackADT;

public class Stack {
	
	 char stack[];
	private int last;
	
	public Stack() {
		this.stack = new char[2];
		this.last = -1;
	}
	
	void push(char c) {
		if(this.isFull())
			this.resize();
		
		this.stack[++this.last] = c;
	}
	
	char pop() {
		char temp = this.stack[this.last];
		this.stack[this.last--] = 0;
		
		return temp;
	}
	
	char top() {
	
		return this.stack[this.last];
	}
	
	int size() {
		return (this.last+1);
	}
	
	boolean isEmpty() {
		if(this.stack[0] == '\u0000')
			return true;
		else return false;
	}
	
	boolean isFull() {
		if(this.last == this.stack.length-1)
			return true;
		else return false;
	}
	
	void resize() {
		char [] temp = new char[this.stack.length*2];
		for(int i =0; i < this.stack.length; i++)
			temp[i] = this.stack[i];
		this.stack = temp;
		
	}
	
	void print() {
		for(int i = 0; i < this.stack.length; i++) {
			System.out.print(this.stack[i]+" ");
		}
	}
	
	void init(String str) {
		for(int i = 0; i < str.length(); i++)
			this.push(str.charAt(i));
	}
	
}
