package 5kyu;

public class StringIncrementer {
    // CodeWars "String Incrementer" — summary

    // Write a function that takes a string and returns a new string with an incremented trailing number.

    // Rules

    // If the string ends in a number, increment that number by 1.
    // If it doesn't end in a number, append 1 to the end.
    // Key nuance

    // Leading zeros must preserve their digit count. foo0042 → foo0043, foo099 → foo100. In effect, the number's total length (including padded zeros) stays the same as the original, only growing when the value overflows its digit count (e.g. foo9 → foo10).

        public static String incrementString(String str){
            //Step 1: Find where the ending number starts
            int i = str.length();

            while (i > 0 && Character.isDigit(str.charAt(i - 1))){
                i --;
            }
            //Step 2: Separate text and number
            String text = str.substring(0, i);
            String number = str.substring(i);

            // Step 3: If there is no number, append 1
            if (number.isEmpty()){
                return str + "1";
            }

            // Step 4: Remember the original number length
            int originalLength = number.length();

            // Step 5: Increase the number 
            long incremented = Long.parseLong(number) + 1;

            // Step 6. Convert the new number to a String
            String newNumber = String.valueOf(incremented);

            // Step 7: Restore leading zeros if necessary
            while (newNumber.length() < originalLength){
                newNumber = "0" + newNumber;
            }

            // Step 8: Join the text and new number 
            return text + number;
        }
}
