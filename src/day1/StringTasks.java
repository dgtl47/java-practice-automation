package day1;

public class StringTasks {
    //3.1. Написать метод, который возвращает первый и последний символ строки
    public static String firstAndLast(String str){
        return "" + str.charAt(0) + str.charAt(str.length() - 1);
    }
    //3.2. Метод countChar(String text, char c) — сколько раз символ встречается в строке
    public static int countChar (String text, char c){
        int count = 0;
        for (int i = 0; i < text.length(); i++){
            if (text.charAt(i) == c){
                count++;
            }
        }
        return count;
    }
    //3.3. Метод reverse(String s) — вернуть строку наоборот
    public static String reverse(String s){
        String resultS = "";
        for (int i = s.length() - 1; i >= 0; i--){
            resultS += s.charAt(i);
        }
        return resultS;
    }
    /**
     * ЗАДАНИЕ 4 — String immutability
     * Создай переменную String s = "Hello";
     * попытайся изменить её так:**
     *  -заменить первую букву на 'X'
     *  -изменить последнюю букву
     *  -заменить среднюю букву
     *
     * Сделай это тремя способами:
     * через конкатенацию
     * через substring
     * через toCharArray()
     *
     * Выведи результат и объясни в комментариях, почему исходная строка не изменилась (immutability).
     **/
    public static void replaceCharactersToXByConcat(String s){
        System.out.println("X" + s.substring(1));

        System.out.println(s.substring(0,s.length()-1) + "X");

        System.out.println((s.substring(0,2) + "X" + s.substring(3)));
    }
    public static void replaceCharactersToXByCharArray(String s){
        char[] charArr;

        charArr = s.toCharArray();
        charArr[0] = 'X';
        System.out.println(new String (charArr));

        charArr = s.toCharArray();
        charArr[s.length()-1] = 'X';
        System.out.println(new String(charArr));

        charArr = s.toCharArray();
        charArr[2] = 'X';
        System.out.println(new String(charArr));
    }

}
