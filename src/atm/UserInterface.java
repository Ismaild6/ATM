package atm;

import java.util.Scanner;

public class UserInterface {
   private static int status;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AtmOperationImpl imp=new AtmOperationImpl();
		Scanner sc=new Scanner(System.in);
		int atmNumber1=6006006;
		int pinNumber1=0000;
		System.out.println("Welcome to the ATM");
		System.out.println("Enter the ATM Number :");
		int atmNumber2=sc.nextInt();
		System.out.println("Enter the PIN Number :");
		int pinNumber2=sc.nextInt();
			 
		
		if(atmNumber1==atmNumber2 && pinNumber1==pinNumber2) {
			while(true) {
			System.out.println(" 1.ViewBalance Ammount\n 2.Withdraw Ammount\n 3.Deposite Ammount\n 4.ViewStatement\n 5.Exit");
			System.out.println("Enter the choice :");
			int ch=sc.nextInt();
			if(ch==1) {
				imp.viewBalance();
			}else if(ch==2) {
				System.out.println("Enter the Withdraw Ammount ");
				double withdrawammount=sc.nextDouble();
				imp.withdrawAmmount(withdrawammount);
			}else if(ch==3) {
				System.out.println("Enter the Deposite Ammount ");
				double depo=sc.nextDouble();
				imp.depositeAmmount(depo);
			}else if(ch==4) {
				imp.viewMiniStatement();
			}
			else if(ch==5) {
				System.out.println("Collect your ATM Card\n ThankYou");
					System.exit(status);
			}
		}
			
		}else {
			System.out.println("InCorrect ATM Number or PIN");
		}
			
		

	}

}
