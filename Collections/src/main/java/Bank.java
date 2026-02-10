import java.util.ArrayList;

public class Bank {

        String name;
        int  branchId;

        public Bank(String name, int branchId){
            this.name= name;
            this.branchId= branchId;
        }
    @Override
    public String toString() {
        return name + " " + branchId;
    }
    public static void main(String[] args){
        ArrayList<Bank> a = new ArrayList<>();
        Bank b1 = new Bank("Hdfc",1);
        Bank b2 = new Bank("SBI",  2);
        a.add(b1);
        a.add(b2);
        System.out.println(a);
        System.out.println(a.get(0).name);

    }
}
