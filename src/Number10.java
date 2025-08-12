import java.util.Scanner;

public class Number10 {

    public static void main(String[] args){
        int count = 0;
        int sum = 0;

        while(true) {
            try {
                Scanner scanner = new Scanner(System.in);
                Controller.print("Enter a score ("+(count+1)+"): ");
                int input = Integer.parseInt(scanner.nextLine());
                if(input < 0){
                    continue;
                }else {
                    sum = sum + input;
                    count++;
                }
                if(count == 10){
                    break;
                }

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
        System.out.println(sum/count);


    }
}
