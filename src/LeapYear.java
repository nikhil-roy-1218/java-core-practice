import java.util.Scanner;

class LeapYear {
    public static void main(String[] args){
        Scanner input=new Scanner (System.in);
        System.out.println("Enter a year to check leap Year: ");
        int year=input.nextInt();
// here we check year divide by 400 and year divide by 4 and year divide by 100 but not equal to 100.
        if(year %400==0 || (year%4==0 && year % 100!=0)){
            System.out.print(year+" This year is a leap year");
        }else{
            System.out.println(year+" This year is not a leap year");
        }
    }
}
