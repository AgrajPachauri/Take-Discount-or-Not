import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        for(int k=0;k<t;k++)
        {
            while (t-- > 0) 
            {
                int n = scanner.nextInt();
                int x = scanner.nextInt();
                int y = scanner.nextInt();
                int[] a = new int[n];   
                
                for (int i = 0; i < n; i++) 
                {
                    a[i] = scanner.nextInt();
                }
                int cost=0;
                for (int i=0;i<n;i++)
                {
                    cost=cost+a[i];
                }
                int coupon=x;
                for(int i=0;i<n;i++)
                {
                    if(a[i]-y>0)
                    {
                        coupon=coupon+a[i]-y;
                    }
                    else
                    {
                            coupon=coupon;
                    }
                }
                if(cost>coupon)
                {
                    System.out.println("COUPON");
                }
                else
                {
                    System.out.println("NO COUPON");
                }
            } 
        }
    }
}
