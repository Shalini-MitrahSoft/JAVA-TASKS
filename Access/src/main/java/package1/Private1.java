package package1;

class Name {
    private String name;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
public class Private1{
        public static void main(String[] args){
            Name p= new Name();
//            p.setName("");
            System.out.println(p.getName());
        }
}

