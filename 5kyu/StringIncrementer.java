package 5kyu;

public class StringIncrementer {
    // CodeWars "String Incrementer" — summary

    // Write a function that takes a string and returns a new string with an incremented trailing number.

    // Rules

    // If the string ends in a number, increment that number by 1.
    // If it doesn't end in a number, append 1 to the end.
    // Key nuance

    // Leading zeros must preserve their digit count. foo0042 → foo0043, foo099 → foo100. In effect, the number's total length (including padded zeros) stays the same as the original, only growing when the value overflows its digit count (e.g. foo9 → foo10).

        
}
