// E 
// D E 
// C D E 
// B C D E
// A B C D E 
public class pattern18 {
    public static void pattern18(int n)
    {
        for(int i=0;i<n;i++)
        {
            for(char ch=(char)('A'+n-1-i);ch <= (char)('A'+n-1);ch++)
            {
                System.out.print(ch + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args)
    {
        pattern18(5);
    }
}
