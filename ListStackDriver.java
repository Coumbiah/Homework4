// ListStackDriver.java
// Starter file for the Stack portion of the Data Structures assignment.
// DO NOT change the class name or the signature of main().
// Implement ONLY the method for your assigned task (e.g., runS4_ReverseWord).

public class ListStackDriver {

    public static void main(String[] args) {
        // TODO: Uncomment EXACTLY ONE of the following lines,
        // then implement that method below.

        //runS1_BrowserBackButton();
        //runS2_TextEditorUndo();
        //runS3_BalancedParentheses();
        //runS4_ReverseWord();
        //runS5_DirectoryNavigation();
        //runS6_CalculatorHistory();
        //runS7_PalindromeChecker();
        //runS8_FunctionCallStack();
        runS9_StackOfPlates();
    }

    // S1 – Browser Back Button
    private static void runS1_BrowserBackButton() {

        ListStack<String> history = new ListStack<>();

        // Simulate visiting pages
        history.push("google.com");
        System.out.println("Visiting: google.com");
        history.push("stackoverflow.com");
        System.out.println("Visiting: stackoverflow.com");
        history.push("github.com");
        System.out.println("Visiting: github.com");

        // Current page is at the top
        System.out.println("\nCurrent page: " + history.peek());

        // Press Back button
        System.out.println("\nPressing Back...");
        String backPage = history.pop();
        System.out.println("Went back from: " + backPage);

        // Show current page after going back
        if (!history.isEmpty()) {
            System.out.println("Current page now: " + history.peek());
        } else {
            System.out.println("No pages in history.");
        }

        // Press Back again
        System.out.println("\nPressing Back again...");
        backPage = history.pop();
        System.out.println("Went back from: " + backPage);

        if (!history.isEmpty()) {
            System.out.println("Current page now: " + history.peek());
        } else {
            System.out.println("No pages in history.");
        }

        // Press Back once more
        System.out.println("\nPressing Back once more...");
        backPage = history.pop();
        System.out.println("Went back from: " + backPage);

        if (!history.isEmpty()) {
            System.out.println("Current page now: " + history.peek());
        } else {
            System.out.println("No pages in history.");
        }
    }


    // S2 – Undo in a Text Editor
    private static void runS2_TextEditorUndo() {

        ListStack<String> undoStack = new ListStack<>();
        String document = ""; // initial empty document

        // Initial content
        document = "Hello";
        undoStack.push(document); // save state
        System.out.println("Document after first change: " + document);

        // Second change
        document += ", world!";
        undoStack.push(document); // save state
        System.out.println("Document after second change: " + document);

        // Third change
        document += " How are you?";
        undoStack.push(document); // save state
        System.out.println("Document after third change: " + document);

        // Undo last change
        System.out.println("\nPerforming undo...");
        if (!undoStack.isEmpty()) {
            undoStack.pop(); // discard current state
            document = undoStack.peek(); // restore previous state
        }
        System.out.println("Document after undo: " + document);

        // Undo another change
        System.out.println("\nPerforming another undo...");
        if (!undoStack.isEmpty()) {
            undoStack.pop();
            document = undoStack.peek();
        }
        System.out.println("Document after second undo: " + document);
    }

                // S3 – Checking Balanced Parentheses
    private static void runS3_BalancedParentheses() {

        String[] testExpressions = {
              "(a + b) * (c + d)",
                "((x + y)",
                "[{()}]",
                "{[(])}",
                "((()))"
        };

                    for (String expr : testExpressions) {
                        boolean balanced = isBalanced(expr);
                        System.out.println("\"" + expr + "\" is " + (balanced ? "balanced" : "NOT balanced"));
                    }
                }

    /** Helper method to check if parentheses/brackets/braces are balanced */
    private static boolean isBalanced(String expression) {

        ListStack<Character> stack = new ListStack<>();

        for (char ch : expression.toCharArray()) {
            switch (ch) {
                case '(':
                case '{':
                case '[':
                    stack.push(ch);
                    break;
                case ')':
                    if (stack.isEmpty() || stack.pop() != '(') return false;
                    break;
                case '}':
                    if (stack.isEmpty() || stack.pop() != '{') return false;
                    break;
                case ']':
                    if (stack.isEmpty() || stack.pop() != '[') return false;
                    break;
            }
        }
        return stack.isEmpty();
    }

    // S4 – Reversing a Word Using a Stack
    private static void runS4_ReverseWord() {

        String[] words = { "hello", "world", "stack", "java" };

        for (String word : words) {
            String reversed = reverseWord(word);
            System.out.println("Original: " + word + " | Reversed: " + reversed);
        }
    }

    /** Helper method to reverse a word using a stack */
    private static String reverseWord(String word) {
        ListStack<Character> stack = new ListStack<>();

        // Push all characters onto the stack
        for (char ch : word.toCharArray()) {
            stack.push(ch);
        }

        // Pop characters to build the reversed word
        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }

        return reversed.toString();
    }


    // S5 – Directory Navigation (cd / cd ..)
    private static void runS5_DirectoryNavigation() {

        ListStack<String> pathStack = new ListStack<>();

        // Simulate navigating directories
        cd(pathStack, "home");
        cd(pathStack, "user");
        cd(pathStack, "documents");
        cd(pathStack, "projects");

        System.out.println("\nCurrent path: " + getCurrentPath(pathStack));

        // Go up one directory
        cdUp(pathStack);
        System.out.println("After cd .. : " + getCurrentPath(pathStack));

        // Go up another directory
        cdUp(pathStack);
        System.out.println("After another cd .. : " + getCurrentPath(pathStack));

        // Go into a new folder
        cd(pathStack, "downloads");
        System.out.println("After cd downloads: " + getCurrentPath(pathStack));
    }

    /** Simulate cd folder */
    private static void cd(ListStack<String> stack, String folder) {
        stack.push(folder);
        System.out.println("cd " + folder);
    }

    /** Simulate cd .. */
    private static void cdUp(ListStack<String> stack) {
        if (!stack.isEmpty()) {
            String folder = stack.pop();
            System.out.println("cd .. (leaving " + folder + ")");
        } else {
            System.out.println("Already at root directory.");
        }
    }

    /** Get full path as string */
    private static String getCurrentPath(ListStack<String> stack) {
        // Build path from stack
        StringBuilder path = new StringBuilder("/");
        ListStack<String> temp = stack.copy(); // create a copy to avoid modifying the original
        ListStack<String> folders = new ListStack<>();

        while (!temp.isEmpty()) {
            folders.push(temp.pop());
        }

        // Stack is LIFO, so reverse the order
        for (int i = folders.size() - 1; i >= 0; i--) {
            path.append(folders.pop());
            if (i != 0) path.append("/");
        }

        return path.toString();
    }


    // S6 – History of Calculator Operations
    private static void runS6_CalculatorHistory() {

        ListStack<String> history = new ListStack<>();

        // Simulate performing calculations
        addOperation(history, "5 + 3 = 8");
        addOperation(history, "10 - 4 = 6");
        addOperation(history, "7 * 2 = 14");
        addOperation(history, "20 / 5 = 4");

        // Print current history
        System.out.println("\nCurrent calculator history:");
        printHistory(history);

        // Undo last operation
        System.out.println("\nUndoing last operation...");
        undoOperation(history);

        // Undo another operation
        System.out.println("\nUndoing another operation...");
        undoOperation(history);

        // Print history after undos
        System.out.println("\nCalculator history after undos:");
        printHistory(history);
    }

    /** Add an operation to the history */
    private static void addOperation(ListStack<String> stack, String operation) {
        stack.push(operation);
        System.out.println("Performed: " + operation);
    }

    /** Undo the last operation */
    private static void undoOperation(ListStack<String> stack) {
        if (!stack.isEmpty()) {
            String last = stack.pop();
            System.out.println("Undid operation: " + last);
        } else {
            System.out.println("No operations to undo.");
        }
    }

    /** Print all operations in history (most recent first) */
    private static void printHistory(ListStack<String> stack) {
        ListStack<String> temp = stack.copy();
        int index = 1;
        while (!temp.isEmpty()) {
            System.out.println(index + ": " + temp.pop());
            index++;
        }
    }


    // S7 – Palindrome Checker
    private static void runS7_PalindromeChecker() {

        String[] words = { "radar", "hello", "level", "world", "madam" };

        for (String word : words) {
            boolean isPalindrome = checkPalindrome(word);
            System.out.println(word + " is " + (isPalindrome ? "a palindrome" : "NOT a palindrome"));
        }
    }

    /** Helper method to check if a word is a palindrome */
    private static boolean checkPalindrome(String word) {
        ListStack<Character> stack = new ListStack<>();

        // Push all characters onto the stack
        for (char ch : word.toCharArray()) {
            stack.push(ch);
        }

        // Pop characters to build the reversed word
        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }

        // Compare original word with reversed
        return word.equals(reversed.toString());
    }


    // S8 – Function Call Stack Simulator
    private static void runS8_FunctionCallStack() {

        ListStack<String> callStack = new ListStack<>();

        // Simulate function calls
        callFunction(callStack, "main");
        callFunction(callStack, "login");
        callFunction(callStack, "validateUser");
        callFunction(callStack, "loadDashboard");

        // Print current call stack
        System.out.println("\nCurrent call stack:");
        printCallStack(callStack);

        // Return from functions
        returnFromFunction(callStack);
        returnFromFunction(callStack);

        // Print call stack after returns
        System.out.println("\nCall stack after returns:");
        printCallStack(callStack);

        // Call another function
        callFunction(callStack, "showNotifications");
        System.out.println("\nCall stack after new function call:");
        printCallStack(callStack);
    }

    /** Simulate calling a function */
    private static void callFunction(ListStack<String> stack, String functionName) {
        stack.push(functionName);
        System.out.println("Calling function: " + functionName);
    }

    /** Simulate returning from a function */
    private static void returnFromFunction(ListStack<String> stack) {
        if (!stack.isEmpty()) {
            String functionName = stack.pop();
            System.out.println("Returning from function: " + functionName);
        } else {
            System.out.println("Call stack is empty, nothing to return from.");
        }
    }

    /** Print the current call stack (top to bottom) */
    private static void printCallStack(ListStack<String> stack) {
        ListStack<String> temp = stack.copy();
        int level = 1;
        while (!temp.isEmpty()) {
            System.out.println(level + ": " + temp.pop());
            level++;
        }
    }


    // S9 – Stack of Plates (Capacity-Limited Stack)
    private static void runS9_StackOfPlates() {

        LimitedListStack<String> plates = new LimitedListStack<>(3); // max 3 plates

        pushPlate(plates, "Plate 1");
        pushPlate(plates, "Plate 2");
        pushPlate(plates, "Plate 3");
        pushPlate(plates, "Plate 4"); // should print warning

        System.out.println("\nCurrent stack of plates:");
        printPlates(plates);

        popPlate(plates);
        popPlate(plates);
        popPlate(plates);
        popPlate(plates); // stack is empty now
    }

    /** Push a plate onto the stack */
    private static void pushPlate(LimitedListStack<String> stack, String plate) {
        System.out.println("Pushing: " + plate);
        stack.push(plate);
    }

    /** Pop a plate from the stack */
    private static void popPlate(LimitedListStack<String> stack) {
        if (!stack.isEmpty()) {
            String plate = stack.pop();
            System.out.println("Popped: " + plate);
        } else {
            System.out.println("Stack is empty, cannot pop.");
        }
    }

    /** Print all plates in the stack */
    private static void printPlates(LimitedListStack<String> stack) {
        ListStack<String> temp = stack.copy();
        int index = 1;
        while (!temp.isEmpty()) {
            System.out.println(index + ": " + temp.pop());
            index++;
        }
    }

    public static class LimitedListStack<E> extends ListStack<E> {

        private final int capacity;

        public LimitedListStack(int capacity) {
            super();
            this.capacity = capacity;
        }

        @Override
        public E push(E item) {
            if (size() >= capacity) {
                System.out.println("Cannot push \"" + item + "\": stack is full (capacity = " + capacity + ")");
                return null;
            }
            return super.push(item);
        }
    }
}
