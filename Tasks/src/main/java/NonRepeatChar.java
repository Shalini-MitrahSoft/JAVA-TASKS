public class NonRepeatChar {
    public static void main(String[] args) {
        String originalStr = "JAVA is an Java";
        String lowerCaseStr = originalStr.toLowerCase();
        for (int i = 0; i < lowerCaseStr.length(); i++) {
            char c = lowerCaseStr.charAt(i);
            if (lowerCaseStr.indexOf(c) == lowerCaseStr.lastIndexOf(c)) {
                System.out.println(originalStr.charAt(i));
                break;
            }
        }
    }
}
