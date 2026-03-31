public class Test {
    public static void main(String[] args){
        int counter = 0;
        int n = 100;
         for(int i = 1; i<= n; i++){
            counter++;
            for(int j = 1; j <= n; j++){
                counter++;
                System.out.println(i + " " + j);
                counter++;
            }
         }
         System.out.println("Total count: " + counter);
    }
}
