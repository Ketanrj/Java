

public class Prime {
    public static void main(String[] args) {
        System.out.println("Enter a Number:");  // Input 17
        boolean result = isPrime(6);
        if(result){
            System.out.println("prime");
        }else System.out.println("NotPrime");
    }

    static boolean isPrime(int x) {
        for (int d = 2; d * d <= x; d++) {
            if (x % d == 0)
                return false;
        }
        return x >= 2;
    }
}

/*
static boolean isPrime(int n) {
    if (n <= 1) {
        return false;
    }
    for (int c = 2; c * c <= n; c++) {
        if (n % c == 0) {
            return false;
        }
    }
    return true;
}
 */



/*
static boolean isPrime(int n) {
    if (n <= 1) {
        return false;
    }
    if (n <= 3) {
        return true;
    }
    if (n % 2 == 0 || n % 3 == 0) {
        return false;
    }
    for (int i = 5; i * i <= n; i += 6) {
        if (n % i == 0 || n % (i + 2) == 0) {
            return false;
        }
    }
    return true;
}
 */









