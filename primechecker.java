import java.util.Scanner;

public class primechecker {
    public static boolean isprime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your number:");
        int a = sc.nextInt();
        if (isprime(a)) {
            System.out.println(a + " " + "is a prime number");
        } else {
            System.out.println(a + " " + "is not a prime number");
        }

    }

}
