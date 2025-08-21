import java.util.Scanner;
public class hi {
    public static void main(String[] args) {
        //System.in 
        Scanner sc = new Scanner(System.in);
        //nextInt();
        //nextFloat();
        //nextDouble();
        //next()    -->.charAt(0);
        //nextLine();

        // System.out.print("Hi Im Rubi");
        // System.out.println("Hi Im Rubi");
        // System.out.printf("Hi Im %s and My mark is %d","Reena",100);

        // for (int i = 1;i<10; i++){
        //     System.out.println("Hi");
        // }

        //Static Array
        // int arr[] = {101,102,103,104,105};
        // System.out.println(arr[3]);


        // //Dynamic Array
        // Scanner sca = new Scanner(System.in);
        // int size = sca.nextInt();
        // int arr1[] = new int[size];
        // for (int i=0; i<size; i++){
        //     arr1[i]= sca.nextInt();
        // }

        // int min = arr1[0];
        // int max = arr1[0];
        // for (int i = 1; i < arr1.length; i++) {
        //     if (min>arr1[i]) {
        //         min = arr1[i];
        //     }
        //     if (max<arr1[i]) {
        //         max = arr1[i];
        //     }
        // }
        // System.out.println("Max :"+max);
        // System.out.println("Min :"+min);
       
        // arr[0] = 105;
        // arr[1] = 103;
        // arr[2] = 10;
        // arr[3] = 130;]
        // arr[4] = 138;

        // System.out.println(arr[0]);
        // System.out.println(arr[1]);
        // System.out.println(arr[2]);
        // System.out.println(arr[3]);
        // System.out.println(arr[4]);

        // int count = 0;
        // for (int i = 0; i < 10; i++) 
        // {
        //     for (int j = 0; j < 10; j++) {
        //         System.out.println(++count+"Hi");
        //     }
        // }


        // //Linear Search Algorithm
        // int arr [] = {27,39,56,78,42};
        // int target = sc.nextInt();

        // for (int i = 0; i < arr.length; i++) {
        //     if (arr[i]==target) {
        //         System.out.printf("Target Found at %d",i+1);
        //         break;
        //     }
        //     else if(i==arr.length-1){
        //         System.out.println("No Target Found");
        //     }
        // }


        // Binary Search Algorithm
        int arr[] = {55,42,29,18,33};
        int left = 0, right = arr.length-1,mid = (left + (right-left))/2;
        while (left<right) {
            if (arr[mid]==arr[right]) {
                System.out.println("Target found at "+mid);
            }   
            else if(arr[mid]<arr[left]){
                
            }
        }
    }
}
























