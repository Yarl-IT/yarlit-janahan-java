class ArrayDoWhileReverse{
	public static void main(String args[]){
		
		int[] y = {10, 20, 30, 40, 50};
		
		int i = y.length - 1;//y lenth is 5. So i = 4
		do{
			System.out.println(y[i]);
			i--;
		}
		while(i >= 0);
	}
}
