public class expectionhandling {
    public static void main(String[] args){
        int[] marks={97,98,95};
        try {
            System.out.println(marks[5]);
        } catch (Exception e) {
            System.out.println("Your error is : "+e.getMessage());
        }
        System.out.println("Shahid Ansari");
    }
}
