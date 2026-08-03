public class ArrayShifting
{
    public static void main(String[] args)
    {
        
        int[][] numArray = {
            {1, 2, 3, 4, 5},
            {11, 22, 33, 44, 55},
            {111, 222, 333, 444, 555},
            {1111, 2222, 3333, 4444, 5555}
        };
        System.out.println("Here is the original array");
        printArray(numArray);
        System.out.println("Here is the same array, flipped horizontally");
        flipHorizontal(numArray);
        printArray(numArray);
        System.out.println("Here is the same array, flipped vertically");
        flipVertical(numArray);
        printArray(numArray);
    }

    public static void flipHorizontal(int[][] numarray)
    {
        for (int row = 0; row < numarray.length; row++)
        {
            int first = 0;
            int last = numarray[row].length - 1;
            for (int col = numarray[row].length - 1; col >= 0; col--)
            {
                if (first == last)
                {
                    break;
                }
                int temp = numarray[row][first];
                numarray[row][first] = numarray[row][last];
                numarray[row][last] = temp;
                first++;
                last--;
            }
        }
    }

    public static void flipVertical(int[][] numarray)
    {
        int first = 0;
        int last = numarray.length - 1;

        for (first = 0; first < last; first++)
            {
                if (a>=z) {
                    break;
                }
                int[] temp = numarray[first];
                numarray[first] = numarray[last];
                numarray[last] = temp;
                last--;
            }
    }
    public static void printArray(int[][] numbers)
    {
        for (int[] row : numbers)
        {
            for (int num : row)
            {
                System.out.print(num + "\t");
            }
            System.out.println();
        }
    }
    public static void shiftRight(int[][] numbers)
    {
        for (int row = 0; row < numbers.length; row++)
            {
                int lastIndex = numbers[row].length - 1;
                int tempLastValue = numbers[row][lastIndex];

                for (int col = lastIndex; col > 0; col--)
                    {
                        numbers[row][col] = numbers[row][col - 1];
                    }
                numbers[row][0] = tempLastValue;
            }
    }
}
