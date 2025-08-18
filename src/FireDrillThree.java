import java.util.Scanner;

public class FireDrillThree {

    public static void taskOne(){
        Scanner scanner = new Scanner(System.in);
        int[] array = new int[10];
        for(int counter = 0; counter < 10; counter++){
            int scores = scanner.nextInt();
            array[counter] = scores;
        }


    }

    public static void taskTwo(){
        Scanner scanner = new Scanner(System.in);
        int[] array = new int[10];
        for(int counter = 0; counter < 10; counter++){
            System.out.println("Enter number " + counter);
            int scores = scanner.nextInt();
            array[counter] = scores;
        }
        for(int num : array){
            System.out.println(num);
        }
    }

    public static void taskThree(){
        Scanner scanner = new Scanner(System.in);
        int[] array = new int[10];
        for(int counter = 0; counter < 10; counter++){
            System.out.println("Enter number " + counter);
            int scores = scanner.nextInt();
            array[counter] = scores;
        }
        for(int num : array){
            System.out.print(num + " ");
        }

    }

    public static int[] taskFour(int[] scores) {
        int evenCounter = 0;
        for(int counter = 0; counter < 10; counter++){
            if(counter % 2 == 0){
                evenCounter++;
            }
        }
        int[] numsInEven = new int[evenCounter];
        int index = 0;
        for(int counter = 0; counter < scores.length; counter++){
            if(counter % 2 == 0){
                numsInEven[index] = scores[counter];
                index++;
            }
        }
        return numsInEven;
    }

    public static int[] taskFive(int[] scores) {
        int oddCounter = 0;
        for(int counter = 0; counter < 10; counter++){
            if(counter % 2 != 0){
                oddCounter++;
            }
        }
        int[] numsInOdd = new int[oddCounter];
        int index = 0;
        for(int counter = 0; counter < scores.length; counter++){
            if(counter % 2 != 0){
                numsInOdd[index] = scores[counter];
                index++;
            }
        }
        return numsInOdd;
    }

    public static int getSumOfEvenArray(int[] expected) {
        int[] numInEven = taskFour(expected);
        int sum = 0;
        for(int num : numInEven){
            sum += num;
        }
        return sum;
    }


    public static int getSumOfOddArray(int[] expected) {
        int[] numInOdd = taskFive(expected);
        int sum = 0;
        for (int num :numInOdd){
            sum += num;
        }
        return sum;
    }
}
