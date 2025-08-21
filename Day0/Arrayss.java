import java.util.Scanner;

public class Arrayss {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        //Dynamic Array
        int arr1[] = new int[5];
        for(int j=0; j<5; j++){
             arr1[j]= scan.nextInt();
        }

        for (int i = 0; i < arr1.length; i++) {
            System.out.println(arr1[i]);
        }
    }
}
