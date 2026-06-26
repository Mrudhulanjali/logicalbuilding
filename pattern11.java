// 1
// 01
// 101
// 0101
// 10101

public class pattern11 {
    public static void pattern11(int n)
    {
        int start;
        for(int i=0;i<n;i++)
        {
            if(i%2 == 1) start =0;
            else start =1;
            for(int j=0;j<=i;j++)
            {
                System.out.print(start);
                start=1-start;
            }
            System.out.println();
        }
    }
    public static void main(String[] args)
    {
        pattern11(5);
    }
}
