package abstraction;

class Information implements BankInfo {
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
}
