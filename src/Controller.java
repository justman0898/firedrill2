import java.util.Scanner;

public class Controller {
    public static int input(String message) {
        while(true) {
            try {
                Scanner scanner = new Scanner(System.in);
                System.out.println(message);
                return Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static void print(String message) {
        System.out.println(message);
    }

    public static int collectScoreTenTimesAndSum(){
        int total = 0;
        for(int i = 0; i < 10; i++){
            int num = input("Enter scores (" + i +"): ");
            total += num;
        }
        return total;
    }
    public static int collectScoreTenTimesAndSumAndAverage(){
        int total = 0;
        int counter = 0;
        for(int i = 0; i < 10; i++){
            int num = input("Enter scores (" + (counter +1) +"): ");
            counter++;
            total += num;
        }
        return total/counter;
    }

    public static String collectScoreTenTimesAndSumAndAveragePrint(){
        int total = 0;
        int counter = 0;
        for(int i = 0; i < 10; i++){
            int num = input("Enter scores (" + (counter +1) +"): ");
            counter++;
            total += num;
        }
        return "Average is: " + (total/counter) + "\nSum is: "+ total;
    }

    public static int validInput(String message) {
        while(true) {
            try {
                Scanner scanner = new Scanner(System.in);
                System.out.println(message);
                int input = Integer.parseInt(scanner.nextLine());
                if(input < 0){
                    continue;
                }
                return input;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static int collectScoreTenValidTimesAndSum(){
        int total = 0;
        for(int i = 0; i < 10; i++){
            int num = validInput("Enter scores (" + (i+1) +"): ");
            total += num;
        }
        return total;
    }

    public static int collectScoreTenValidTimesAndSumOnlyValid(){
        int total = 0;
        for(int i = 0; i < 10; i++){
            int num = validInput("Enter scores (" + (i+1) +"): ");
            total += num;
        }
        return total;
    }
}
