public class Strings {
    public static void main(String[] args){
//        String s1 ="Welcome to";
//        String s2=" Java";
//        s1 = s1.concat( s2);
//        System.out.println(s1);

        StringBuilder str= new StringBuilder("Hello");
        str.append(" World");
        str.append(" 123");
        System.out.println(str.toString());

        StringBuilder st= new StringBuilder("StringBuilder is ");
        st.append(" Mutable");
        System.out.println(st.toString());
    }
}
