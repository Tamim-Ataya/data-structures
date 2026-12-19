package stackADT;
import java.util.Scanner;

public class IO {

	public static void main(String[] args) {

		Scanner in = new Scanner(System.in);
		String str = in.next();
		Stack stack = new Stack();
		
		stack.init(str);
		stack.push('$');
		//stack.resize();
		
		stack.print();
		in.close();
		
	}
	
	
	

}
