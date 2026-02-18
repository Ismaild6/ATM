package atm;

public class Atm {
	private double balance;
	private double depositeAmmount;
	private double withdrawAmmount;
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public double getDepositeAmmount() {
		return depositeAmmount;
	}
	public void setDepositeAmmount(double depositeAmmount) {
		this.depositeAmmount = depositeAmmount;
	}
	public double getWithdrawAmmount() {
		return withdrawAmmount;
	}
	public void setWithdrawAmmount(double withdrawAmmount) {
		this.withdrawAmmount = withdrawAmmount;
	}
	public Atm() {
		super();
	}
	@Override
	public String toString() {
		return "Atm [balance=" + balance + ", depositeAmmount=" + depositeAmmount + ", withdrawAmmount="
				+ withdrawAmmount + "]";
	}



}
