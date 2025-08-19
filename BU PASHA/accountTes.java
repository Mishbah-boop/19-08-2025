public class accountTes {
    public static void main(String[] args) {

        savingsAccount sa00001 = new savingsAccount();
        sa00001.balance = 1000;
        sa00001.name = "Mish";
        sa00001.interesRate = 0.02;
        sa00001.displayCustomer();

        savingsAccount sa0002 = new savingsAccount();
        sa0002.balance = 2000;
        sa0002.name = "Bahul";
        sa0002.interesRate = 0.01;
        sa0002.displayCustomer();
    }
}
