import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.PrintWriter;

public class PopulationEqual implements PopulationHandler
{
    private String inputFile;
    private long sum;

    public PopulationEqual(String inputF) //The constructor method to accept the input file path
    {
        inputFile = inputF;
        sum = 0;
    }

    public void fileRead() // open file, parse with = delimiter, fetch population num from the file and calculate the sum
    {
        try
        {
            File input = new File(inputFile);
            Scanner in = new Scanner(input);
            

            while(in.hasNext())
            {
                /*String line = in.next().trim();
                
                if(line.isEmpty())
                {
                    continue;
                }*/
                String line = in.next().trim();
                Scanner lineScanner = new Scanner(line);
                lineScanner.useDelimiter("=");
                while(lineScanner.hasNextInt())
                {
                    //String popstr = lineScanner.next().trim();
                    //if(lineScanner.hasNext())
                    //{
                    //        long pop = Long.parseLong(popstr);
                    //        sum += pop;
                    //}
                    sum += lineScanner.nextInt();
                }
                lineScanner.close();
            }
            in.close();
        }

        catch(FileNotFoundException e)
        {
            System.out.println("File not found exception!");
        }
    }

    public void getNumber()//output the sum value into terminal and a txt file(data_equal.txt)
    {
        try
        {
            PrintWriter out = new PrintWriter("data_equal.txt");
            out.println("The total population for the Equal delimiter is " + sum);
            System.out.println("The total population for the Equal delimiter is " + sum);
            out.close();
        }
        catch(FileNotFoundException e)
        {
            System.out.println("Error writing output file - PopulationEqual");
        }
    }
}
