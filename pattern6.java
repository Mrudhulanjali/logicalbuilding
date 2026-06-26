// 12345
// 1234
// 123
// 12
// 1

public class pattern6 {
    public static void pattern6(int n)
    {
        for(int i =n;i>= 1;i--)
        {
            for(int j=0;j<i;j++)
            {
                System.out.print(j+1);
            }
            System.out.println();
        }
    }
    public static void main(String[] args)
    {
        pattern6(5);
    }
}
