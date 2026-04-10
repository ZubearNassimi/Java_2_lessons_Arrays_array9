package Arrays;

/**
 * This class +++Insert Description Here+++
 *
 * @author Zubear Nassimi
 */
public class Array9
{
    public static void main(String[]args)
    {
        int[] myArray      = {0, 1, 2, 3};
        
        doubleMyArray(myArray);
        
        for (int i : myArray)
        {
            System.out.println(i + " ");
        }
    }
    
    public static int[] doubleMyArray(int[] someArray)
    {
        // double each element
        for(int i = 0; i < someArray.length; i++)
        {
           someArray[i] = someArray[i] * 2;
        }
        
        return someArray;
    }
}
