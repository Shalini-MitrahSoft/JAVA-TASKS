public class StringReverse {
    public static void main(String[] args) {
        String sentence = "Reverse the Sentence";
        String reversedSentence = reverseSentence(sentence);
        System.out.println("Original: " + sentence);
        System.out.println("Reversed: " + reversedSentence);
    }
    public static String reverseSentence(String sentence) {
        String[] words = sentence.split(" ");
        StringBuilder reversed = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            reversed.append(words[i]);
            if (i > 0) {
                reversed.append(" ");
            }
        }
        return reversed.toString();
    }
}
