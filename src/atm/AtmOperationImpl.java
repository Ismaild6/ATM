package atm;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class AtmOperationImpl implements AtmInterface{

	Atm atm=new Atm();
	Map<Double,String> ministm=new HashMap<>();
	@Override
	public void viewBalance() {
		// TODO Auto-generated method stub
		System.out.println("AvailabileBalance  "+atm.getBalance());
		
	}

	@Override
	public void withdrawAmmount(double withdrawAmmount) {
		// TODO Auto-generated method stub
		if(withdrawAmmount%500==0) {
			if(withdrawAmmount<=atm.getBalance()) {
				System.out.println("Collect the cash  "+withdrawAmmount);
				  atm.setBalance(atm.getBalance()-withdrawAmmount); 
				  ministm.put(withdrawAmmount,"Ammount Withdraw  " );
				  viewBalance(); 
				
				
			}else {
				System.out.println("Insufficent Ammount ");
			}
			
		}else {
			System.out.println("Enter the ammount in terms of 500");
		}
		
	}

	@Override
	public void depositeAmmount(double depositeAmmount) {
		// TODO Auto-generated method stub
		System.out.println("DepositeAmmount is "+depositeAmmount);
		 atm.setBalance(atm.getBalance()+depositeAmmount); 
		 ministm.put(depositeAmmount, " Deposite Succesfully");
		 viewBalance();
		
	}

	@Override
	public void viewMiniStatement() {
		// TODO Auto-generated method stub
		Set<Double> set=ministm.keySet();
		for(Double d:set) {
			System.out.println(d+"="+ministm.get(d));
		}
		
	}

}
