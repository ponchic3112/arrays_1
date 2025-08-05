import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("Домашнее задание. Массивы");

        System.out.println("Задача 1");
        int [] a = new int []{1,2,3};
        float [] b = {1.57f, 7.654f, 9.986f};
        int [] c = {2,4};

        System.out.println("Задача 2");
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.toString(b));
        System.out.println(Arrays.toString(c));

        System.out.println("Задача 3");
        for (int i = a.length-1; i>=0; i--) {
            if (i == 0) {
                System.out.print(a[i]);
                break;
            }
            System.out.print(a[i] + " , ");
        }
        System.out.println();
        for (int j = b.length-1; j>=0; j--) {
            if (j == 0) {
                System.out.print(b[j]);
                break;
            }
            System.out.print(b[j] + " , ");
        }
        System.out.println();
        for (int k = c.length-1; k>=0; k--) {
            if (k == 0) {
                System.out.print(c[k]);
                break;
            }
            System.out.print(c[k] + " , ");
        }
        System.out.println();

        System.out.println("Задача 4");
        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 != 0) {
                a[i] = a[i] + 1;
            }
        }
        System.out.println(Arrays.toString(a));

    }
}