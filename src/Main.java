import java.util.Arrays;
import java.util.Objects;
import java.util.Scanner;
import java.util.Random;

public class Main {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Random random = new Random();
        // Variable are containers of values
        // Primitive: are value stored directly inside memory(stack): int, char, boolean, double
        // reference: memory address(stack) that point (heap): array, string, object

//        System.out.println("it's working, right?");
//        System.out.println("new line");


//        System.out.print("Enter your name: ");
//        String name = scanner.nextLine(); // Read a string of characters including spaces
//
//        System.out.print("Enter your age: ");
//        int age = scanner.nextInt(); // Read integer
//
//        System.out.print("GPA: ");
//        double gpa = scanner.nextDouble();
//
//        System.out.print("Are you a student? (true/false): ");
//        boolean student = scanner.nextBoolean();
//
//
//        if (Objects.equals(name, "Cissie")) {
//            System.out.println("User entered: " + name);
//        } else if (age < 18) {
//            System.out.println("You are not the right person");
//        }
//
//


        // Calculate area of a rectangle
//        System.out.print("Enter Height: ");
//        while (!scanner.hasNextInt()) {
//            System.out.print("Enter a valid number: ");
//            scanner.next();
//        }
//        int height = scanner.nextInt();
//
//        System.out.print("Enter width: ");
//        while (!scanner.hasNextInt()) {
//            System.out.print("Enter a valid number: ");
//            scanner.next();
//        }
//        int width = scanner.nextInt();
//
//        System.out.println("The area of rectangle is: " + ( height * width));
//        System.out.println(random.nextInt(20,30));
//        System.out.println(random.nextBoolean());
//        System.out.println(Math.PI);
//        System.out.println(Math.pow(2,3));
//        System.out.println(Math.abs(-4)); //gives positive if it's negative
//        System.out.println(Math.max(1,6));

       /*
       Scanner type = new Scanner(System.in);

        System.out.print("Enter height: ");
        double height = type.nextDouble();

        System.out.print("Enter width: ");
        double width = type.nextDouble();

        System.out.printf("Hypotenuse : %d\n", Math.sqrt(( Math.pow(height, 2) + Math.pow(width, 2))));
        scanner.close();
        */

        // printf() = a method used to format output
        // %d = for interger
        // %f = for double
        // %s = for string
        // %c = for char
        // %b = boolean

//        System.out.printf("I'm %d years old\n", 30);
//        String name = "Tharcissie";
//        int age = 30;
//        System.out.printf("%s is %d year old\n", name, age);
//
//        if(name.contains(" ")){
//            System.out.println("Your name contains space");
//        }
//        if(name.equals("Tharcissie")){
//            System.out.println("you are the right person");
//        }

//        String email = "tharcissie@gmail.com";
//        String name = email.substring(0, email.indexOf("@"));
//        System.out.println(name);


        //Scanner input = new Scanner(System.in);
//        System.out.print("Enter day: ");
//        int day = input.nextInt();
//
//        switch (day) {
//            case 1, 2, 3, 4, 5 -> System.out.println("It is weekday");
//            case 6, 7 -> System.out.println("It is weekend");
//            default -> System.out.println("not a valid day");
//        }

//        String key = "";
//
//        while (!key.equals("Q")){
//            System.out.print("You are playing a game place 'Q' to quit: ");
//            key = scanner.next().toUpperCase();
//        }
//        System.out.println("You quit");


//        int number = random.nextInt(1, 5);
//        System.out.println(number);
//        int guess = 0;

//        String result = number == guess ? "write choose" : "wrong choose";
//        System.out.println(result);

//        do {
//            System.out.print("Input your guess (between 1 and 4): ");
//            guess = scanner.nextInt();
//            if (number != guess) {
//                System.out.println("wrong choose");
//            }
//
//        } while (number != guess);

//        for(int i= 0; i<=10; i++){
//            if(i ==4) continue;
//            if(i==7) break;
//            System.out.println(i);
//        }

// method = function = block of code is executed when called
// overloaded methods: share same name but with different parameters;

//JAVA BANKING PROGRAM FOR BEGINNERS
        // DISPLAY MENU
        // GET AND PROCESS USERS CHOICE
        //showBalance()
        //deposit()
        //withdraw()
        //EXIT MESSAGE

//        int initialBalance = 200;
//        boolean running = true;
//
//        System.out.println("Welcome");
//
//        while (running) {
//            System.out.print("Place 1 for showing balance, 2 for deposit and 3 to withdraw. 0 to exit: ");
//            int input = scanner.nextInt();
//            if (input == 1) {
//                showBalance(initialBalance);
//            } else if (input == 2) {
//                initialBalance = deposit(initialBalance);
//            } else if (input == 3) {
//                initialBalance = withdraw(initialBalance);
//            } else {
//                running = false;
//                System.out.print("Thanks for choosing our bank");
//            }
//        }
        //ARRAYS
//        String[] fruits = {"apple", "orange", "banana", "anana"};
//        Arrays.sort(fruits);
//
//        for(String fruit:fruits){
//            System.out.println(fruit);
//        }

        //VARARGS = allow a method to have a varying number og arguments which make method more flexible,
        // java will pack them into an array

        //add(1,2,3,4,5);

        //ROCK, PAPER AND SCISSORS

        String[] name = {"rock", "paper", "scissor"};
        int rand = random.nextInt(1, 4);

        System.out.printf("1 for rock\n2 for paper\n3 for scissor\n");

        System.out.print("input your choice: ");

        int user = scanner.nextInt();
        if (user > 3 || user < 1) {
            System.out.print("invalid input");
        }

        if (user == rand) {
            System.out.println("you won");
        } else {
            System.out.println("you failed");
        }


    }


//
//    static void showBalance(int balance) {
//        System.out.printf("You have $%d in your account\n", balance);
//    }
//
//    static int deposit(int existingMoney) {
//        System.out.print("Enter amount: ");
//        int amount = scanner.nextInt();
//        int total = amount + existingMoney;
//        System.out.printf("Your account has been debited with $%d, now you have $%d in your account\n", amount, total);
//        return total;
//
//    }
//
//    static int withdraw(int existingMoney) {
//        System.out.print("Enter amount: ");
//        int amount = scanner.nextInt();
//        int total = existingMoney - amount;
//        System.out.printf("Your account has been credited with $%d, now you have $%d in your account\n", amount, total);
//        return total;
//    }

    static void add(int... numbers) {
        System.out.println(numbers.length);
    }
}
