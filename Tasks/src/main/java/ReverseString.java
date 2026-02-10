public class ReverseString {
    public static void main(String[] args){
        String a="Welcome";
        String b="";
        for(int i=0; i<a.length();i++){
            b= a.charAt(i) + b;
        }

        System.out.println("Reversed string: "+ b);




        String str = "Reverse The String";
        StringBuilder s = new StringBuilder(str);
        s.reverse();
        String reversedString = s.toString();
        System.out.println("Reverse String: " + reversedString);

//        String a="StringBuffer";
        StringBuffer e= new StringBuffer(str);
        e.reverse();
        String reverseString =  e.toString();
        System.out.println("ReverseString: " +reverseString);
    }
}
