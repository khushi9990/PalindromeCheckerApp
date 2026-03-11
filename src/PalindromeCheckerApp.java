import java.util.*;

public class PalindromeCheckerApp {

    // UC1 - Welcome Message
    public static void showWelcome() {
        System.out.println("=================================");
        System.out.println("      PALINDROME CHECKER APP");
        System.out.println("=================================");
    }

    // UC2 - Hardcoded Palindrome
    public static void hardcodedPalindrome() {
        String word = "madam";
        String reversed = "";

        for (int i = word.length() - 1; i >= 0; i--)
            reversed += word.charAt(i);

        if (word.equals(reversed))
            System.out.println(word + " is Palindrome");
        else
            System.out.println(word + " is NOT Palindrome");
    }

    // UC3 - Reverse String Loop
    public static void reversePalindrome(Scanner sc) {
        System.out.print("Enter word: ");
        String word = sc.nextLine();
        String reversed = "";

        for (int i = word.length() - 1; i >= 0; i--)
            reversed += word.charAt(i);

        System.out.println(word.equalsIgnoreCase(reversed) ? "Palindrome" : "Not Palindrome");
    }

    // UC4 - Char Array Method
    public static void charArrayPalindrome(Scanner sc) {
        System.out.print("Enter word: ");
        String word = sc.nextLine();
        char[] arr = word.toCharArray();
        boolean palindrome = true;

        for (int i = 0; i < arr.length / 2; i++) {
            if (arr[i] != arr[arr.length - 1 - i]) {
                palindrome = false;
                break;
            }
        }

        System.out.println(palindrome ? "Palindrome" : "Not Palindrome");
    }

    // UC5 - Stack Method
    public static void stackPalindrome(Scanner sc) {
        System.out.print("Enter word: ");
        String word = sc.nextLine();
        Stack<Character> stack = new Stack<>();

        for (char c : word.toCharArray())
            stack.push(c);

        String reversed = "";
        while (!stack.isEmpty())
            reversed += stack.pop();

        System.out.println(word.equalsIgnoreCase(reversed) ? "Palindrome" : "Not Palindrome");
    }

    // UC6 - Queue vs Stack
    public static void queueStackPalindrome(Scanner sc) {
        System.out.print("Enter word: ");
        String word = sc.nextLine();
        Queue<Character> queue = new LinkedList<>();
        Stack<Character> stack = new Stack<>();

        for (char c : word.toCharArray()) {
            queue.add(c);
            stack.push(c);
        }

        boolean palindrome = true;
        while (!queue.isEmpty()) {
            if (!queue.remove().equals(stack.pop())) {
                palindrome = false;
                break;
            }
        }

        System.out.println(palindrome ? "Palindrome" : "Not Palindrome");
    }

    // UC7 - Deque Method
    public static void dequePalindrome(Scanner sc) {
        System.out.print("Enter word: ");
        String word = sc.nextLine();
        Deque<Character> deque = new ArrayDeque<>();

        for (char c : word.toCharArray())
            deque.add(c);

        boolean palindrome = true;
        while (deque.size() > 1) {
            if (!deque.removeFirst().equals(deque.removeLast())) {
                palindrome = false;
                break;
            }
        }

        System.out.println(palindrome ? "Palindrome" : "Not Palindrome");
    }

    // UC8 - Two Pointer (Best)
    public static void twoPointerPalindrome(Scanner sc) {
        System.out.print("Enter word: ");
        String word = sc.nextLine();
        char[] arr = word.toCharArray();
        int start = 0, end = arr.length - 1;
        boolean palindrome = true;

        while (start < end) {
            if (arr[start] != arr[end]) {
                palindrome = false;
                break;
            }
            start++;
            end--;
        }

        System.out.println(palindrome ? "Palindrome" : "Not Palindrome");
    }

    // MENU
    public static void menu() {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n==== MENU ====");
            System.out.println("1 Hardcoded");
            System.out.println("2 Reverse String");
            System.out.println("3 Char Array");
            System.out.println("4 Stack");
            System.out.println("5 Queue vs Stack");
            System.out.println("6 Deque");
            System.out.println("7 Two Pointer");
            System.out.println("8 Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: hardcodedPalindrome(); break;
                case 2: reversePalindrome(sc); break;
                case 3: charArrayPalindrome(sc); break;
                case 4: stackPalindrome(sc); break;
                case 5: queueStackPalindrome(sc); break;
                case 6: dequePalindrome(sc); break;
                case 7: twoPointerPalindrome(sc); break;
            }

        } while (choice != 8);

        sc.close();
    }

    // MAIN METHOD
    public static void main(String[] args) {
        showWelcome();
        menu();
    }
}