import java.util.Scanner;

class Greater {
//Find the greater of two numbers.
    public static void main(String[] args){
        Scanner input =new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num1=input.nextInt();
        System.out.print("Enter Second number: ");
        int num2= input.nextInt();

        if(num1 > num2){
            System.out.println(num1+" is greater number");
        } else if (num1 == num2) {
            System.out.println("Both number is same");
        }else {
            System.out.println(num2+" is number greater");
        }
    }
}
