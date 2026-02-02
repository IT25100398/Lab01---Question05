public class Calculator {

    // add two integers
    public int add(int a, int b) {
        return a + b;
    }

    // multiply two integers
    public int multiply(int a, int b) {
        return a * b;
    }

    // square an integer
    public int square(int a) {
        return a * a;
    }

    public static void main(String[] args) 
	{
       
        Calculator calc = new Calculator();

        // 1) (3 * 4 + 5 * 7)^2
        int result1 = calc.square(calc.add(calc.multiply(3, 4), calc.multiply(5, 7)));
        System.out.println("Result of (3*4 + 5*7)^2 : " + result1);

        // 2) (4 + 7)^2 + (8 + 3)^2
        int result2 = calc.add(calc.square(calc.add(4, 7)), calc.square(calc.add(8, 3)));
        System.out.println("Result of (4+7)^2 + (8+3)^2 : " + result2);
    }
}
