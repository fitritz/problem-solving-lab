public class day_146_Encapsulation {

    static class Account {
        private double balance;

        public void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
            }
        }

        public double getBalance() {
            return balance;
        }
    }

    public static void main(String[] args) {
        Account account = new Account();
        account.deposit(500);
        System.out.println(account.getBalance());
    }
}
