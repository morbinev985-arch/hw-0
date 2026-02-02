import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Задание 1");

        int[] firstArray = new int[]{1, 2, 3};
        double[] secondArray = {1.57, 7.654, 9.986};
        char[] thirdArray = {'t', 'e', 's', 't'};

        System.out.println("Задание 2");

        for (int i = 0; i < firstArray.length; i++) {
            System.out.println(firstArray[i]);

            if (i != firstArray.length - 1) {
                System.out.println(", ");
            }
        }

        System.out.println();

        for (int i = 0; i < secondArray.length; i++) {
            System.out.println(secondArray[i]);

            if (i != firstArray.length - 1) {
                System.out.println(", ");
            }
        }

        System.out.println();

        for (int i = 0; i < thirdArray.length; i++) {
            System.out.println(thirdArray[i]);

            if (i != thirdArray.length - 1) {
                System.out.println(", ");
            }
        }
        System.out.println();

        System.out.println("Задание 3");

        for (int i = firstArray.length - 1; i>=0; i--) {
            System.out.println(firstArray[i]);

            if (i !=0) {
                System.out.println(", ");
            }
        }

        System.out.println();

        for (int i = secondArray.length - 1; i>=0; i--) {
            System.out.println(secondArray[i]);

            if (i !=0) {
                System.out.println(", ");
            }
        }

        System.out.println();

        for (int i = thirdArray.length - 1; i>=0; i--) {
            System.out.println(thirdArray[i]);

            if (i !=0) {
                System.out.println(", ");
            }
        }

        System.out.println();

        for (int i = firstArray.length - 1; i>=0; i--) {
            System.out.println(firstArray[i]);

            if (i !=0) {
                System.out.println(", ");
            }
        }

        System.out.println("Задание 4");

        for (int i = 0; i< firstArray.length;i++) {
            if (firstArray[i] % 2 != 0) {
                firstArray[i]++;
            }
        }

        System.out.println(Arrays.toString(firstArray));
        System.out.println();
        System.out.println("end");
    }
}


