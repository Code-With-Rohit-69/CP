import java.util.*;

/**
 * AHeating
 */
public class AHeating {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while(t-- > 0) {
            long k = sc.nextLong();
            long n = sc.nextLong();

            long q = n / k;
            long r = n % k;

            long ans = (k-r) * q * q
                     + r * (q+1) * (q+1);

            System.out.println(ans);
        }
    }
}