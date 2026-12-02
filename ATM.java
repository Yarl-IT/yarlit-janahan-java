import java.util.Scanner;
class ATM{
	public static void main(String []args){
		Scanner scan = new Scanner(System.in);
		
		int balance = 10000;
		int DepositAmmount;
		int WithDraw;
		int option;
		char again;
		
		do{
			System.out.println("\n---ATM MENU---");
			System.out.println("1. Cheeck Balance");
			System.out.println("2. Deposit");
			System.out.println("3. WithDraw");
		
			System.out.print("Choose your Option: ");
			option = scan.nextInt();
			
			switch(option){
				case 1:
						System.out.println("Your Balance: " + balance);
						break;
				case 2:
						System.out.print("Enter Deposit Ammount: ");
						DepositAmmount = scan.nextInt();
						
						balance = balance + DepositAmmount;
						System.out.println("Updated Balance: " + balance);
						break;
				case 3:
						System.out.print("Enter WithDrawal Ammount: ");
						WithDraw = scan.nextInt();
						
						if(WithDraw <= balance){
							balance = balance - WithDraw;
							System.out.println("Updated Balance is: " + balance);
						}
						else{
							System.out.println("Insuficient Balance");
						}
						break;
				default:
				         System.out.println("Invalid Option: ");
			}
			//Ask User whether to continue the process
			System.out.print("Do you want another operation? (Y/N): ");
			again = scan.next().charAt(0);
			
		}
		while(again == 'y' || again == 'Y');
			
			//Exit the From Loop
			System.out.println("Thank You Have a nice day.");
			
	}
}
							
						
				
				
		
		
		
	