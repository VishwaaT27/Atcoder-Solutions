import java.util.*;
public class ModPositive 
{
    public static void main(String[] args) 
    {
       Scanner in = new Scanner(System.in);
       int n = in.nextInt();
       int m = in.nextInt(); 
       int i = 0;
        while(m!=0)
        {
            m = n % m;
            i=i+1;
        }
        System.out.println(i);
        in.close();
    }
}
