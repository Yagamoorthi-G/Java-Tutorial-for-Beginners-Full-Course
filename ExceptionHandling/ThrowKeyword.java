package ExceptionHandling;

class ThrowKeyword {
    public static void main(String[] args) {
        int i = 20;
        int j = 0;
        try {
            j = 18 / i;
            if (j == 0) // need to create object for exception
                throw new ArithmeticException("error 404");
        } catch (ArithmeticException r) {
            j = 18 /1;
            System.out.println("default output");
        }
    }
}
