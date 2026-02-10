public class Duplicates {
    public static void main(String[] args){
        String str = "JAVA";
        String result = "";
        for(int i=0;i < str.length();i++){
            char c = str.charAt(i);
            if(result.indexOf(c) == -1){
                result+=c;
            }
        }
        System.out.println("Original str: " +str);
        System.out.println("Removed duplicates: " +result);
    }
}
