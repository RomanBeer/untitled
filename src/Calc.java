import java.util.Arrays;
import java.util.Scanner;

public class Calc {
    private static final int[] numbersArabicResult = {100, 90, 50, 40, 10, 9, 5, 4, 1};
    private static final String[] numberRomanResult = {"C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

    public static String arabicToRoman(int number) {
        StringBuilder roman = new StringBuilder();
        int i = 0;
        while (number > 0) {
            if (number >= numbersArabicResult[i]) {
                roman.append(numberRomanResult[i]);
                number -= numbersArabicResult[i];
            } else {
                i++;
            }
        }
        return roman.toString();
    }

    public static int romanToArabic(String roman) {
        int result = 0;
        int i = 0;
        int j = 0;
        while (i < roman.length()) {
            String currentSymbol = roman.substring(i, i + 1);
            int currentValue = symbolValue(currentSymbol);

            if (i + 1 < roman.length()) {
                String nextSymbol = roman.substring(i + 1, i + 2);
                int nextValue = symbolValue(nextSymbol);

                if (nextValue > currentValue) {
                    result += (nextValue - currentValue);
                    i += 2;
                } else {
                    result += currentValue;
                    i++;
                }
            } else {
                result += currentValue;
                i++;
            }
        }
        return result;
    }

    private static int symbolValue(String symbol) {
        switch (symbol) {
            case "C": return 100;
            case "XC": return 90;
            case "L": return 50;
            case "XL": return 40;
            case "X": return 10;
            case "IX": return 9;
            case "V": return 5;
            case "IV": return 4;
            case "I": return 1;
            default: return -1;
        }
    }
    private static int resultValue(String action, int number1, int number2) {
        switch (action) {
            case "+": return number1 + number2;
            case "-": return number1 - number2;
            case "*": return number1 * number2;
            case "/": return number1 / number2;
            default: throw new IllegalArgumentException("Недопустимая операция!");
        }
    }

    public static void main(String[] args){
        Scanner console = new Scanner(System.in);
        String[] numberArabic = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"};
        String[] numberRoman = {"I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X"};

        System.out.println("Вас приветствует Калькулятор!");
        System.out.println("введите действие в формате 'число действие число'");
        System.out.println("числа можно вводить арабские или римские");
        System.out.println("числа от 1 до 10 (от I до X)");
        while (true) {
            String newString;
            boolean isString = false;
            boolean isArabiс = false;
            boolean isRoman = false;
            int number1 = 0, number2 = 0, result = 0;

            newString = console.nextLine();
            String[] words = newString.split(" ");
            if (words.length == 3) {
                isString = true;
                isArabiс = (Arrays.asList(numberArabic).contains(words[0]) && Arrays.asList(numberArabic).contains(words[2]));
                isRoman = (Arrays.asList(numberRoman).contains(words[0]) && Arrays.asList(numberRoman).contains(words[2]));
                if (isArabiс) {
                    number1 = Integer.parseInt(words[0]);
                    number2 = Integer.parseInt(words[2]);
                }
                if (isRoman) {
                    number1 = romanToArabic(words[0]);
                    number2 = romanToArabic(words[2]);
                }
            }
            if (isString && (isArabiс || isRoman)) {
                result = resultValue(words[1], number1, number2);
                if (isRoman) {
                    if (result > 0) {
                        System.out.println(arabicToRoman(result));
                    } else {
                        throw new IllegalArgumentException("Недопустимый результат!");
                    }
                } else {
                    System.out.println(result);
                }
            } else {
                throw new IllegalArgumentException("Ошибка ввода!");
            }
        }
    }
}
