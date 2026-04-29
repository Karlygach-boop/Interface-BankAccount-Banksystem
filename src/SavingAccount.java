public class SavingAccount implements Accountable {
    private int balance;
    private String ownerName;

    public SavingAccount(int balance, String ownerName) {
        this.balance = balance;
        this.ownerName = ownerName;
    }

    public String getOwnerName() {
        return ownerName;
    }

    @Override
    public void deposit(double amount) {
        if (amount<=0) {
            System.out.println("Недостаточно средств для поплнения баланса!");
        } else {

        balance += amount;}
    }

    @Override
    public void getBalance() {
        System.out.println("Общая сумма баланса: "+balance);
    }

    @Override
    public void showInfo() {
        System.out.println("-----SAVING ACCOUNT----");
        System.out.println("Owner name:"+ownerName);
        System.out.println("Current Balance: "+balance);

    }
}
