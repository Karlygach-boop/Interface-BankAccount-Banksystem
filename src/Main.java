//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
CurrentAccount account1 = new CurrentAccount("Tom", 1000.0);
CurrentAccount account2 = new CurrentAccount("Aizada", 2000.0);
SavingAccount savingAccount = new SavingAccount(3000,"Kate");

account1.deposit(1000);
account2.deposit(2000);
savingAccount.deposit(3000);

account1.tranfer(account2,200);
account2.tranfer(account1,300);

Accountable[] accounts = {account1, account2, savingAccount};
for (Accountable acc: accounts) {
    acc.showInfo();
}

account1.showHistory();
account2.showHistory();

}
