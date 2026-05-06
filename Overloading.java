public class Overloading {
    static int power(int base, int exp) {
        return (int) Math.pow(base, exp);
    }
    static double power(double base, double exp) {
        return Math.pow(base, exp);
    }
    static int absolute(int n) { return Math.abs(n); }
    static double absolute(double n) { return Math.abs(n); }

    public static void main(String[] args) {
        System.out.println("power(2, 3) = " + power(2, 3));
        System.out.println("power(2.5, 2.0) = " + power(2.5, 2.0));
        System.out.println("absolute(-5) = " + absolute(-5));
        System.out.println("absolute(-3.7) = " + absolute(-3.7));
        System.out.println("Math.pow(3,4) = " + Math.pow(3, 4));
        System.out.println("Math.abs(-9) = " + Math.abs(-9));
    }
}