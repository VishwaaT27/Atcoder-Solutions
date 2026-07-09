import java.util.*;
public class Rings
{
  public static void main(String[] args) 
  {
    Scanner sc = new Scanner(System.in);
    if (sc.hasNextInt()) 
    {
      int t = sc.nextInt();
      for (int i = 0; i < t; i++) 
      {
        long x1 = sc.nextLong();
        long y1 = sc.nextLong();
        long r1 = sc.nextLong();
        long x2 = sc.nextLong();
        long y2 = sc.nextLong();
        long r2 = sc.nextLong();
        long dSq = ((x2 - x1) * (x2 - x1)) + ((y2 - y1) * (y2 - y1));
        long raSq = (r1 + r2) * (r1 + r2);
        long rmSq = (r1 - r2) * (r1 - r2);
        if (dSq >= rmSq && dSq <= raSq) 
        {
          System.out.println("Yes");
        } 
        else 
        {
          System.out.println("No");
        }
      }
    }
    sc.close();
  }
}
