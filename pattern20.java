// *                 *
// * *             * *
// * * *         * * *
// * * * *     * * * *
// * * * * * * * * * * 
// * * * *     * * * *
// * * *         * * *
// * *             * *
// *                 *
public class pattern20 {
    public static void pattern20(int n)
    {
        int sp=2*n-2;
        for(int i=1;i<=2*n-1;i++){
            int stars=i;
            if(i>n) stars=2*n-i;
            for(int j=1;j<=stars;j++)
            {
                System.out.print("*");
            }
            for(int j=1;j<=sp;j++)
            {
                System.out.print(" ");
            }
            for(int j=1;j<=stars;j++)
            {
                System.out.print("*");
            }
            System.out.println();
            if(i<n) sp -= 2;
            else sp += 2;
        }
    }
    public static void main(String[] args)
    {
        pattern20(5);
    }
}
