class Payment{
    private double balance;

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}

public class Encapsulation {
    public static void main(String[] args) {
        Payment p = new Payment();
        System.out.println(p.getBalance());
        p.setBalance(100);
        System.out.println(p.getBalance());

    }

}