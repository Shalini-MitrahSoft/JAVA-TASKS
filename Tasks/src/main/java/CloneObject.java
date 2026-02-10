 class CloneObject implements Cloneable {

        int id = 1;
        String name = "PraSha";

        @Override
                public Object clone() throws CloneNotSupportedException{
            return super.clone();
        }
    public static void main(String[] args) throws Exception{
            CloneObject c = new CloneObject();
            CloneObject c1 = (CloneObject) c.clone();
         System.out.println(c.name);
         System.out.println(c1.name);
    }
}
