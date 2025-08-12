public class Number5 {
    public static void main(String[] args) {
        int sum = 0;
        for(int i = 0; i < 10; i++){
            int scores = Controller.input("Enter scores "+(i+1)+": ");
            if (scores % 2 == 0){
                sum += scores;
            }
        }
        System.out.println(sum);

    }
}
