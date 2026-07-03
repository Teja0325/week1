package oops;

public class Main {

    public static void main(String[] args) {

        Account a;

        a = new SavingsAccount();
        a.interest();

        a = new CurrentAccount();
        a.interest();

    }

}