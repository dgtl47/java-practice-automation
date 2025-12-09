package day1;

public class Main {
    public static void main(String[] args) {
        System.out.println(sum(5,5));
        System.out.println(maxOfThree(4,12,3));
        System.out.println(oddChecker(1));
        System.out.println(oddChecker(2));

        printInfo("Serega");
        printInfo("Serega", 25);
        printInfo("Serega", 25, "Moscow");

        System.out.println(StringTasks.firstAndLast("boom"));

        System.out.println(StringTasks.countChar("test", 't'));

        System.out.println(StringTasks.reverse("teststring"));

        StringTasks.replaceCharactersToXByConcat("Hello");

        StringTasks.replaceCharactersToXByCharArray("Hello");
    }

    //1.1. Напиши метод, который принимает два числа и возвращает их сумму.
    public static int sum(int a, int b){
        return (a + b);
    }
    //1.2. Напиши метод maxOfThree, который возвращает максимальное из трёх чисел.
    public static int maxOfThree(int a, int b, int c){
        int max = a;
        if (b > max){
            max = b;
        }
        else if (c > max){
            max = c;
        }
        return max;
    }
    //1.3. Напиши метод, который принимает число и возвращает true, если оно чётное.
    public static boolean oddChecker(int a){
        return (a % 2) == 0;
    }
    //2.0 Напиши методы printInfo; сделай 3 перегрузки и выводи разные сообщения
    public static void printInfo(String name){
        System.out.printf("\nMy name is: %s\n", name);
    }
    public static void printInfo(String name, int age){
        System.out.printf("\nMy name is: %s\nI'm %d years old\n", name, age);
    }
    public static void printInfo(String name, int age, String city){
        System.out.printf("\nMy name is: %s\nI'm %d years old\nI'm from %s\n", name, age, city);
    }
}
