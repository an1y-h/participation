//implement the factorial function n! = 1 x 2 x...x n recursively.
//write a program then compute 6
public class RecursionFactor {
    public static void main(String[] args) {
        RecursionFactor factor = new RecursionFactor();
        int sum = factor.Recursion(6);
        System.out.println(sum);
    }

    public int Recursion(int x){
        if (x <= 1){
            return 1;
        }
        else{
            return x * Recursion(x - 1);
        }

    }
}
