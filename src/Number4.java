public class Number4 {
    public static void main(String[] args){
        int sum = 0;
        int index = 0;
        for(int i = 0; i < 10; i++){
            int scores = Controller.input("Enter scores"+(i+1)+": ");
            if (i % 2 == 0){
                sum += i;
            }
            if(i == 1 || i == 3 || i == 9){
                System.out.println(scores);
            }
        }
        System.out.println("Sum of the even indexes: "+sum);
    }
}
