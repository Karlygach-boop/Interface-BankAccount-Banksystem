public interface Transferable extends Accountable {

    void tranfer (Transferable recipient, double amount);
    void showHistory ();

}
