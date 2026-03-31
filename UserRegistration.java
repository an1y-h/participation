import java.util.Scanner;
import java.util.InputMismatchException;

public class UserRegistration {
    
    public static void main(String[] args){ 
        Scanner scanner = new Scanner(System.in);

        try{
            System.out.print("Enter your name: ");
            String name = scanner.nextLine();

            System.out.print("Enter your age: ");
            int age = scanner.nextInt(); // This might throw InputMismatchException
            validateAge(age);
        
        }

        //***Put your code here. (Finish the code with catch branches.)
        catch(InputMismatchException e)
        {
            System.out.println("Error: Age must be an integer.");
        }

        catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        finally {
            scanner.close();
        }
    }

    public static void validateAge(int age) throws IllegalArgumentException {
        // "Age must be a positive number.
        //*** Put your code here.
        if (age < 0) {
            //System.out.println("Error: Age must be a positive number.");
            throw new IllegalArgumentException("Error: Age must be a positive number.");
        }
        else {
            System.out.println("User successfully registered.");
        }
    }
}