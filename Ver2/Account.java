package Ver2;

public class Account {
	
		// Instance variable, only available inside this class.
		private double balance;
		// Constructor
		public Account(Object object, double balance) {
			this.balance = balance;
		}



		public Account(double d) {
			// TODO Auto-generated constructor stub
		}



		// A "getter" method that simply returns the balance.
		public double getBalance() {
			return balance;
		}
		
	// A method that increases the balance by amount
	public void deposit(double amount) {
		if(amount>0) {
			balance += amount;
		}
	}
	// Decreases the balance by amount
	public void withdraw(double amount) {
		if(amount>0) {
			balance -= amount;
		}
	}
		public void mergeAccount(Account a) {
			if(this.getName().equals(a.getName())) {
				this.balance += a.getBalance();
			}
	}
	@Override
	public String toString() {
		String msg = "balance=$" + balance;
		return msg;
	}

		// Informal test code
		public static void main(String[] args) {
			Account a1 = new Account(null, 0);
			System.out.println("Balance=$" + a1.getBalance());
			a1.deposit(500.0);
			System.out.println("Balance=$" + a1.getBalance());
			a1.withdraw(200.0);
			System.out.println("Balance=$" + a1.getBalance());
			System.out.println(a1.toString());
			System.out.println(a1);


		}


		public String getName() {
			// TODO Auto-generated method stub
			return null;
		}
	}

