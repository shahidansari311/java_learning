import java.util.Scanner;

public class methods {

    public static void printjava(){
        for (int i = 0; i < 5; i++) {
            System.out.println("Hello Java");
        }
    }

    public static void name(String n){
        System.out.println("Name is :" +n);
    }
    public static void main(String[] args){
        printjava();
        System.out.println();

        Scanner sc=new Scanner(System.in);
        String na=sc.next();
        name(na);
    }
}
