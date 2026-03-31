public class Main {
    public static void main(String[] args) {
        System.out.println(System.getProperty("user.dir"));
        // Test case for FileNotFoundException
        new PopulationSpace("./FileDoesNotExist.txt").fileRead();

        System.out.println("");

        // Test case for the Space delimiter
        // .... 1). Null line detector;
        // .... 2). Get the average
        PopulationHandler pop_space = new PopulationSpace("./worldpop_Space.txt");
        pop_space.fileRead();
        pop_space.getNumber();

        System.out.println("");

        // Test case for the Space delimiter
        // ... 1). Use = as the delimiter;
        // ... 2). Get the sum
        PopulationHandler pop_equal = new PopulationEqual("./worldpop_EqualSign.txt");
        pop_equal.fileRead();
        pop_equal.getNumber();
    }
}

