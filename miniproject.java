import java.util.Scanner;

public class miniproject {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int mynumber=(int)(Math.random()*100);
        int number;

        do{
            System.out.println("Enter a Number :");
            number=sc.nextInt();

            if(number==mynumber){
                System.out.println("Hurray.. You guessed right!");
                break;
            }
            else if(number>mynumber){
                System.out.println("Your number is large");
            }
            else{
                System.out.println("Your number is smaller");
            }

        }while(number>=0);

        System.out.println("My Number was: "+ mynumber);
    }
}
