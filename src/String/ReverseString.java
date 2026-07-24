package String;

public class ReverseString{

    public static String reverse(String input) {

        if (null == input || input.isEmpty()) {
            return input;
        }

        char[] chars = input.toCharArray();

        int left = 0;
        int right = chars.length-1;

        while ( left < right) {

            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;

            left++;
            right--;
        }
        return new String(chars);
    }

    public static void main(String[] args) {
        var input = "Hello";
        var result = reverse(input);

        System.out.println("Original: " + input);
        System.out.println("Reversed: " + result);
    }
}