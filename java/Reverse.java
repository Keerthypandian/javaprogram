public class Reverse {
    public static void main(String[] args) {
        String[] input = {"TNEDUTS", "ANSP", "MA I"};
        for (int i = input.length - 1; i >= 0; i--) {
            String word = input[i];
            String reversed = "";
            for (int j = word.length() - 1; j >= 0; j--) {
                reversed += word.charAt(j); 
            }
            System.out.println(reversed);
        }
    }
}
