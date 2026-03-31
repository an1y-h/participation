import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.PrintWriter;
import java.nio.file.FileSystemNotFoundException;


public class PopulationSpace implements PopulationHandler{
    // Put your code here.
    private String fileName;
    private int country_count = 0;
    private long sum_population = 0;

    public PopulationSpace(String file) // the constructor method to accept the input file path
    {
        fileName = file;
    }

    public void fileRead() // Open file, parse with the space delimiters and fetch popnumbers to calculate the average value
    {    
        try{
            File inputF = new File(fileName);
            Scanner input = new Scanner(inputF);

            while(input.hasNextLine())
            {
                String line = input.nextLine().trim();

                if(line.isEmpty())
                {
                    continue;
                }

                String popstr = line.replaceAll(".*\\s+", "");
                if(!popstr.isEmpty())
                {
                    try
                    {
                        long pop = Long.parseLong(popstr);
                        sum_population += pop; 
                        country_count++;
                    }
                    catch(NumberFormatException e)
                    {
                        System.out.println("Invalid population number in line: " + line);
                    }
                }
            }
            input.close();
        }
        
        catch(FileNotFoundException e)
        {
            System.out.println("File not found exception!");
        }
    }
    
    public void getNumber()
    {
        if(country_count > 0)
        {
            double average = (double)sum_population / country_count;
            try
            {
                PrintWriter out = new PrintWriter("data_space.txt");
                out.println("The average population for the Space delimiter is " + average);
                out.close();
            }
            catch(FileNotFoundException e)
            {
                System.out.println("Error writing output file - PopulationSpace");
            }
            System.out.println("The average population for the Space delimiter is " + average);
        }
        else
        {
            System.out.println("No valid data found to calculate average");
        }
    }    
}
