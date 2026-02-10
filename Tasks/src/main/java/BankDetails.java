class Bank{
    public String bankName;
    private String branchName;
    private String ifscCode;
    private int pinCode;

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public String getIfscCode() {
        return ifscCode;
    }

    public void setIfscCode(String ifscCode) {
        this.ifscCode = ifscCode;
    }

    public int getPinCode() {
        return pinCode;
    }

    public void setPinCode(int pinCode) {
        this.pinCode = pinCode;
    }
}


public class BankDetails {
    public static void main(String[] args) {
        Bank b = new Bank();
        b.setBankName("State Bank Of India");
        System.out.println(b.getBankName());
        b.setBranchName("Madurai");
        System.out.println(b.getBranchName());
        b.setIfscCode("SBI1098000");
        System.out.println(b.getIfscCode());
        b.setPinCode(621005);
        System.out.println(b.getPinCode());


    }
}