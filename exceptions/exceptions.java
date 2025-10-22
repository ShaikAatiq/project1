package exceptions;


public class exceptions extends Throwable {
    public static void print_except(String[] args) {
        System.out.println("InvalidOperationException : the distance is less than zero.");
    }

    public static void InvalidOperationException(String string) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'InvalidOperationException'");
    }
}
