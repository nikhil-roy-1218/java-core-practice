import java.util.Scanner;

class Voting {
//  Check whether a person is eligible to vote (18+).
     public static void main(String[] args){
         Scanner input = new Scanner(System.in);
         System.out.print("Enter your Name: ");
         String name= input.nextLine();
         System.out.print("Enter your age: ");
         int age = input.nextInt();

         if(age>=18){
             System.out.println(name+" You are eligible for vote.");
         }else {
             System.out.println(name+" You are not eligible for vote.");
         }
     }
}
