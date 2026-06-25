import java.util.Scanner;
//Check whether a number is divisible by 5.
class Divisible {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num= input.nextInt();

        if(num %5==0){
            System.out.println(num+" is number Divisable by 5");
        }else {
            System.out.println(num+" is number not Divisible by 5");
        }
    }
}
