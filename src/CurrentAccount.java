public class CurrentAccount implements Transferable{
    private String ownName;
    private  double balance;
    private String[] history = new String[200];
    private  int count = 0;

    public CurrentAccount(String ownName, double balance) {
        this.ownName = ownName;
        this.balance = balance;
    }

    public String getOwnName() {
        return ownName;
    }

    @Override
    public void deposit(double amount) {
        if (amount>0) {balance += amount;}
       addHistory("Deposit: "+amount);
    }
    @Override
    public void getBalance() {
        System.out.println("Balance: "+balance);
    }

    @Override
    public void showInfo() {
        System.out.println("Current account: "+ownName+"; Balance: "+balance);

    }

    @Override
    public void tranfer(Transferable recipient, double amount) {
        if (amount<=balance) {balance -= amount;
        recipient.deposit(amount);
        addHistory("Balance sent: "+amount);
        } else {
            System.out.println("Balance isn't enough to sent!");
        }

    }

    @Override
    public void showHistory() {
        System.out.println("Operation history: "+ownName+ ":");
        for (int i = 0; i < count; i++) {
            System.out.println(history[i]);
        }
    }

    private  void addHistory(String histAdding) {
        if (count<history.length) {
            history[count] = histAdding;
            count++;
        } else {
            System.out.println("History refilled!");
        }
    }






}
