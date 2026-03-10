public class Hello {
    public static void main(String[] args) {
        // Explain the below code line by line
        // This is the main method where the program starts execution
        // System.out.println() is used to print output to the console
        System.out.println("Hello, World!");

        int num = 2;
        String message = "The number is: " + num;
        Boolean isCorrect = num == 3; // This checks if num is equal to 3 and assigns the result (true or false) to
                                      // isCorrect
        System.out.println(message);
        System.out.println("Is the number above 3? " + isCorrect);
    }
}
