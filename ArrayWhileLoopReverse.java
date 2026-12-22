class ArrayWhileLoopReverse{
	public static void main(String args[]){
		
		int[] y = {10, 20, 30, 40, 50};//Declaration + Initialization in One Line
		
		int i = y.length - 1;//Length of the Array is 5. So i = 4
		
		while(i >= 0){
			System.out.println(y[i]);
			i--;
		}
	}
}
		