// A 
// B B 
// C C C 
// D D D D
// E E E E E

public class pattern16 {
    public static void pattern16(int n)
    {
        for(int i=0;i<n;i++)
        {
            char ch=(char)('A'+i);
            for(int j=0;j<=i;j++)
            {
                System.out.print(ch + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args)
    {
        pattern16(5);
    }
}
