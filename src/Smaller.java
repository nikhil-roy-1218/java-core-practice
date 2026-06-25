import java.util.Scanner;
//Find the smaller of two numbers.
class Smaller {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num1= input.nextInt();
        System.out.print("Enter Second number: ");
        int num2= input.nextInt();

        if(num1 < num2){
            System.out.println(num1+ " is a smaller number");
        } else if (num1==num2) {
            System.out.println("Both number are same.. ");
        }else {
            System.out.println(num2+ " is a Smaller number");
        }
    }
}
