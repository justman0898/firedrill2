public class Number7 {

    public static void main(String[] args) {
        int sum = 0;
        int counter = 0;
        for(int i = 0; i < 10; i++){
            int scores = Controller.input("Enter scores "+(i+1)+": ");
            if (scores % 2 == 0){
                counter++;
                sum += scores;
            }
        }
        System.out.println("Average is " +(sum/counter)+ " And sum is " +(sum));

    }
}
