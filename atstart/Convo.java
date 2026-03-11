public class Convo {

    private static void sysprint(String message) {
        System.out.println(message);
    }

    public static void main(String[] args) {
        byte b = 125;
        int a = b;

        String message = "The value of a is: " + a;

        sysprint(message);

        int c = 99000000;
        byte d = (byte) c; // This is an explicit cast that converts the int value of 99000000 to a byte,
                           // which results in overflow and gives a value of 127 (the maximum value for a
                           // byte)
        String message2 = "The value of d is: " + d;
        sysprint(message2); // This will print 127, which is the maximum value for a byte
    }
}
