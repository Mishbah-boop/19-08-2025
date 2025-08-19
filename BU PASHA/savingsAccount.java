public class savingsAccount {
    public double balance;
    public double interesRate = 0.01;
    public String name;

    public void displayCustomer() {
        System.out.println("Customer: " + name);
        System.out.println("Balance: " + balance);
        System.out.println("Rate: " + interesRate);

        System.out.println("--------------------------");

    }
}