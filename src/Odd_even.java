import java.util.Scanner;
// Check whether a number is even or odd.
class Odd_even {
    public static void main(String[] args){
        Scanner input =new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = input.nextInt();

        if(num%2 ==0){
            System.out.println("This number is Even "+num);
        }else {
            System.out.println("This number is Odd "+num);
        }
    }
}
