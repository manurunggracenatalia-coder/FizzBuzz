package lab1;

public class Multiples {
    public static void main() {
        int count = multiples(10,3,5);
        System.out.println(count);
    }

    public static int multiples(int n, int a, int b) {
        int i = 1;
        int numbers = 0;
        while (i < n){
            if(i % a == 0 || i % b == 0){
                numbers++;
            }
            i++;
        }
        return numbers;
    }

    public static int multiples(){
        int i = 1;
        int numbers = 0;
        while (i < 1000){
            if(i % 3 == 0 || i % 5 == 0){
                numbers++;
            }
            i++;
        }
        return numbers;
    }
}
