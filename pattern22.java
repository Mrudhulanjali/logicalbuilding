// 444444
// 433334
// 432234
// 432134
// 432234
// 433334
// 444444
public class pattern22 {
    public static void pattern22(int n)
    {
        for(int i=0;i<2*n-1;i++)
        {
            for(int j=0;j<2*n-1;j++)
            {
                int top=i;
                int left=j;
                int bot=(2*n-2)-i;
                int right=(2*n-2)-j;
                int mindist=Math.min(Math.min(top,bot),Math.min(left,right));
                System.out.print((n-mindist) + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args)
    {
        pattern22(5);
    }
}
