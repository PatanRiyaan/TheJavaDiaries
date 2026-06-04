package BounteousNature;

class DDASortDemo
{
    public static void main(String[] args)
    {
        int[][] a = {
            {9, 4, 1},
            {7, 3, 6},
            {2, 8, 5}
        };

        int r = a.length;
        int c = a[0].length;

        // In-place selection sort using linear index
        for (int i = 0; i < r * c - 1; i++)
        {
            int min = i;
            for (int j = i + 1; j < r * c; j++)
            {
                if (a[j / c][j % c] < a[min / c][min % c])
                    min = j;
            }
            int temp = a[i / c][i % c];
            a[i / c][i % c] = a[min / c][min % c];
            a[min / c][min % c] = temp;
        }
        // Display sorted matrix
        for (int i = 0; i < r; i++)
        {
            for (int j = 0; j < c; j++)
                System.out.print(a[i][j] + " ");
            System.out.println();
        }
    }
}
