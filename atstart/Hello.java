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

        // Primitive data types
        int age = 30; // This is an integer variable that holds the value 30
        byte smallNumber = 100; // This is a byte variable that holds the value 100
        short mediumNumber = 1000; // This is a short variable that holds the value 1000
        long bigNumber = 1000000; // This is a long variable that holds the value 1000000

        double price = 19.99; // This is a double variable that holds the value 19.99
        float discount = 0.15f; // This is a float variable that holds the value 0.15 (the 'f' suffix indicates
                                // it's a float)
        String name = "Alice"; // This is a String variable that holds the value "Alice"
        char grade = 'A'; // This is a char variable that holds the value 'A'
        boolean isStudent = true; // This is a boolean variable that holds the value true

        // literals
        int literalInt = 42; // This is an integer literal
        double literalDouble = 3.14; // This is a double literal
        String literalString = "Hello, Java!"; // This is a string literal
        char literalChar = 'J'; // This is a char literal
        boolean literalBoolean = false; // This is a boolean literal

        char a = 'b';
        a++;
        System.out.println(a); // This will print 'c' because the char 'b' is incremented to the next character
                               // in the
                               // Unicode table, which is 'c'
    }
}
