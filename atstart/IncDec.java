public class IncDec {
    public static void main(String[] args) {
        int x = 5;
        System.out.println("Initial value of x: " + x); // This will print 5

        int result = x++;
        System.out.println("Value of result after post-increment: " + result); // This will print 5 because x is
                                                                               // incremented after being assigned to
                                                                               // result

        int y = 5;
        int preResult = ++y;
        System.out.println("Value of preResult after pre-increment: " + preResult);
    }
}
