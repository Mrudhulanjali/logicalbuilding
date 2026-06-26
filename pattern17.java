//       A 
//     A B A
//   A B C B A 
// A B C D C B A
public class pattern17 {
    public static void pattern17(int n)
    {
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n-i-1;j++)
            {
                System.out.print(" ");
            }
            char ch='A';
            int bp= (2*i+1)/2;
            for(int j=1;j<=2*i+1;j++)
            {
                System.out.print(ch);
                if(j<=bp) ch++;
                else ch--;
            }
            for(int j=0;j<n-i-1;j++)
            {
                System.out.print(" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args)
    {
        pattern17(5);
    }
}
