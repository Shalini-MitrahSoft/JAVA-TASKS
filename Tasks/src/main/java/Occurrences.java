public class Occurrences{
    public static void main(String[] args) {
        String s = "Program";
        char[] ch = s.toCharArray();
        System.out.println("Character Occurrences:");
        for (int i = 0; i < ch.length; i++) {
            if (ch[i] == '0')
                continue;
            int count = 1;
            for (int j = i + 1; j < ch.length; j++) {
                if (ch[i] == ch[j]) {
                    count++;
                    ch[j] = '0';
                }
            }
            System.out.println(ch[i] + " : " + count);
        }
    }
}