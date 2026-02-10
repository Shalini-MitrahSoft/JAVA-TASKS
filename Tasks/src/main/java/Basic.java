
interface BankInfo {
    void bankDetails();

    void customerDetails();

    void employeeDetails();

    void bankAuditDetails();

}
class Information implements BankInfo {

    private String bankName = "HDFC";
    private int customerCount = 1000;
    private int employeeCount = 70;
    public void bankDetails() {
        System.out.println("Bank details will show here only");
    }

    public void customerDetails() {
        System.out.println("customer details will show here only");

    }

    public void employeeDetails() {
        System.out.println("Employee Details will show here only");
    }

    public void bankAuditDetails() {
        System.out.println("bank audit details will show here only");
    }
    @Override
    public String toString(){
        return  "Information{" +
                "bankName='" + bankName + '\'' +
                ", customerCount=" + customerCount +
                ", employeeCount=" + employeeCount +
                '}';
    }
}

public class Basic {
    public static void main(String[] args){
        BankInfo b = new Information();
        b.bankDetails();
        b.customerDetails();
        b.employeeDetails();
        b.bankAuditDetails();
        System.out.println(b.toString());
    }
}


