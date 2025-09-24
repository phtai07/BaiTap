package tuan3.bai4;
/**
* @description: Account.java
* @author: Phùng Hữu Tài
* @vesion: 1.0
* @created: 23 thg 9, 2025 21:31:21 
*/
import java.text.NumberFormat;
import java.util.Locale;

public class Account {
	private int number;
	private String name;
	private double balance;
	private AccountStatus status;
	private String message;
	
	public final double interesRate = 0.035;
	
	public Account() {
		this(999999, "Chua xac dinh", 50, AccountStatus.ACTIVE);
	}
	public Account(int number, String name) {
		this(number, name, 50, AccountStatus.ACTIVE);
	}
	
	public Account(int number, String name, double balance, AccountStatus status) {
		this.message = "";
		setNumber(number);
		setName(name);
		setBalance(balance);
		setStatus(status);
	}
	public int getNumber() {
		return number;
	}
	public void setNumber(int number) {
		if(number <= 0 || number == 999999) {
			number = 999999;
			message += "So tai khoan";
		}
		this.number = number;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		if(name == null || name.isEmpty()) {
			name = "Chua xac dinh";
			message += "Ten tai khoan";
		}
		this.name = name;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		if(balance < 50) {
			balance = 50;
			message += "So du";
		}
		this.balance = balance;
	}
	public AccountStatus getStatus() {
		return status;
	}
	public void setStatus(AccountStatus status) {
		if(status == null || !(status instanceof AccountStatus)) {
			status = AccountStatus.ACTIVE;
		}
		this.status = status;
	}
	public String getMessage() {
		return message;
	}
	
	@Override
	public String toString() {
		NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
		return String.format("%06d | %20s | %15s | %12s | %s", 
				number, 
				name, 
				nf.format(balance), 
				status, 
				message);
	}
	
	public double interesDue() {
		double interes = balance * interesRate;
		balance += interes;
		return interes;
	}
	
	public double deposit(double amount) {
		if(amount > 0) {
			balance += amount;
			return amount;
		}
		return -1;
	}
	
	public double withdraw(double amount) {
		if(amount > 0 && amount <= balance) {
			balance -= amount;
			return amount;
		}
		return -1;
	}
	
	public double transfer(Account other, double amount) {
		if(this.withdraw(amount) > 0) {
			other.deposit(amount);
			return amount;
		}
		return -1;
	}
}
