import java.util.Scanner;
// Check whether a number is positive or negative.
public class Main{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = input.nextInt();

        if(num >0){
            System.out.println("This is positive number "+num);
        } else if (num<0) {
            System.out.println("This is negative number "+num);
        }else {
            System.out.println("This number is Zero "+num);
        }
    }
}