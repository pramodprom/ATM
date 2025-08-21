package Atm;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        ATMStyledGUI atm = new ATMStyledGUI(bank);
        atm.setVisible(true);
    }
}
