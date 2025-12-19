import java.util.Arrays;

public class array {
    public static void main(String[] args){
        int[] arr=new int[8];
        arr[0]=20;
        arr[1]=30;
        arr[2]=40;
        arr[3]=50;
        arr[4]=60;
        arr[5]=70;
        arr[6]=10;

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();

        System.out.println(arr.length);

        Arrays.sort(arr);

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
