// CSLinkedListDriver.java
// Starter file for the Linked List portion of the Data Structures assignment.
// DO NOT change the class name or the signature of main().
// Implement ONLY the method for your assigned task (e.g., runLL3_CourseWaitlist).

import java.util.Comparator;

public class CSLinkedListDriver {

    public static void main(String[] args) {
        // TODO: Uncomment EXACTLY ONE of the following lines,
        // then implement that method below.

        runLL1_Playlist();
        runLL2_TodoList();
        runLL3_CourseWaitlist();
        runLL4_TextEditorLines();
        runLL5_RecentlyContacted();
        runLL6_ShoppingListAddAfter();
        runLL7_BusRouteStops();
        runLL8_EventScheduleSorted();
        runLL9_BugTrackerRemoveById();
        runLL10_PlaylistShuffleCopy();
    }

    // LL1 – Music Playlist Manager

    private static void runLL1_Playlist() {

        // Create the playlist
        CSLinkedList<String> playlist = new CSLinkedList<>();

        playlist.add("Bohemian Rhapsody");
        playlist.add("American Idiot");
        playlist.add("Blame It On The Boogie");

        System.out.println("Initial playlist:");
        playlist.printList();

        // Insert a new song at index 0
        playlist.add(0, "Smells Like Teen Spirit");

        System.out.println("\nAfter inserting a new song at the top:");
        playlist.printList();

        // Remove a song from the middle (example: index 2)
        playlist.remove(2);

        System.out.println("\nAfter removing the song at index 2:");
        playlist.printList();
    }


    // LL2 – To-Do List with Priorities
    private static void runLL2_TodoList() {

        CSLinkedList<String> todo = new CSLinkedList<>();

        // Add regular tasks (go to the end)
        todo.add("Do laundry");
        todo.add("Buy groceries");
        todo.add("Cook Dinner");
        todo.add("Finish homework");

        System.out.println("Initial To-Do list:");
        todo.printList();

        // Insert urgent task at the front (index 0)
        todo.add(0, "URGENT: Pay rent");

        System.out.println("\nAfter adding urgent task at the front:");
        todo.printList();

        // Another regular task at the end
        todo.add("Wash dishes");

        System.out.println("\nAfter adding another regular task:");
        todo.printList();

        // Remove a completed task
        todo.remove(2);

        System.out.println("\nAfter removing completed task at index 2:");
        todo.printList();
    }


    // LL3 – Course Waitlist (No Duplicates)
    private static void runLL3_CourseWaitlist() {

        CSLinkedList<String> waitlist = new CSLinkedList<>();

        System.out.println("Adding students to waitlist (duplicates are ignored):");

        waitlist.addIfAbsent("Alice");
        waitlist.addIfAbsent("Bob");
        waitlist.addIfAbsent("Charlie");
        waitlist.addIfAbsent("Alice");   // duplicate
        waitlist.addIfAbsent("Diana");
        waitlist.addIfAbsent("Bob");     // duplicate
        waitlist.addIfAbsent("Eve");

        System.out.println("\nFinal waitlist:");
        waitlist.printList();
    }


    // LL4 – Text Editor Line Manager
    private static void runLL4_TextEditorLines() {

        CSLinkedList<String> lines = new CSLinkedList<>();

        // Initial lines (simulating loading a small file)
        lines.add("public class HelloWorld {");
        lines.add("    public static void main(String[] args) {");
        lines.add("        System.out.println(\"Hello world!\");");
        lines.add("    }");
        lines.add("}");

        System.out.println("Initial text:");
        lines.printList();

        // Insert a new line in the middle (simulate pressing Enter)
        int insertIndex = 2;
        lines.add(insertIndex, "        // TODO: Add more features");

        System.out.println("\nAfter inserting a new line at index " + insertIndex + ":");
        lines.printList();

        // Delete a line (simulate backspace/delete)
        int deleteIndex = 4;
        lines.remove(deleteIndex);

        System.out.println("\nAfter deleting the line at index " + deleteIndex + ":");
        lines.printList();
    }


    // LL5 – Recently Contacted Friends (Move to Front)
    private static void runLL5_RecentlyContacted() {

        CSLinkedList<String> contacts = new CSLinkedList<>();

        // Initial contact list
        contacts.add("Alice");
        contacts.add("Bob");
        contacts.add("Charlie");
        contacts.add("Diana");
        contacts.add("Steve");

        System.out.println("Initial contacts:");
        contacts.printList();

        // Message some friends, moving them to the front
        System.out.println("\nMessaging Charlie...");
        contacts.moveToFront("Charlie");
        contacts.printList();

        System.out.println("\nMessaging Steve...");
        contacts.moveToFront("Steve");
        contacts.printList();

        System.out.println("\nMessaging Alice...");
        contacts.moveToFront("Alice");
        contacts.printList();
    }


    // LL6 – Shopping List: Insert After Item
    private static void runLL6_ShoppingListAddAfter() {

        CSLinkedList<String> shopping = new CSLinkedList<>();

        // Initial shopping items
        shopping.add("Coffee");
        shopping.add("Bread");
        shopping.add("Milk");
        shopping.add("Eggs");

        System.out.println("Initial shopping list:");
        shopping.printList();

        // Insert "Sugar" after "Coffee"
        System.out.println("\nAdding 'Sugar' after 'Coffee'...");
        shopping.addAfter("Coffee", "Sugar");
        shopping.printList();

        // Insert "Butter" after "Bread"
        System.out.println("\nAdding 'Butter' after 'Bread'...");
        shopping.addAfter("Bread", "Butter");
        shopping.printList();

        // Try adding after an item not in the list
        System.out.println("\nAttempting to add 'Jam' after 'Tea' (not in list)...");
        boolean added = shopping.addAfter("Tea", "Jam");
        System.out.println("Added? " + added);
        shopping.printList();
    }


    // LL7 – Bus Route Stops
    private static void runLL7_BusRouteStops() {

        CSLinkedList<String> route = new CSLinkedList<>();

        // Initial bus stops
        route.add("1st Street");
        route.add("2nd Street");
        route.add("3rd Street");
        route.add("4th Street");
        route.add("5th Street");

        System.out.println("Initial bus route:");
        route.printList();

        // Insert a new stop in the middle
        int insertIndex = 2;
        System.out.println("\nAdding new stop 'Museum' at index " + insertIndex + "...");
        route.add(insertIndex, "Museum");
        route.printList();

        // Remove a stop that is closed
        String closedStop = "4th Street";
        int removeIndex = route.indexOf(closedStop);
        if (removeIndex != -1) {
            System.out.println("\nRemoving closed stop '" + closedStop + "'...");
            route.remove(removeIndex);
        } else {
            System.out.println("\nStop '" + closedStop + "' not found.");
        }
        route.printList();
    }


    // LL8 – Event Schedule (Insert by Time)
    private static void runLL8_EventScheduleSorted() {

        CSLinkedList<String> schedule = new CSLinkedList<>();

        // Comparator to sort strings by time prefix (HH:MM)
        Comparator<String> timeCmp = (a, b) -> {
            String timeA = a.split(" ")[0]; // get "HH:MM"
            String timeB = b.split(" ")[0];
            return timeA.compareTo(timeB);
        };

        // Insert events in arbitrary order
        schedule.addInOrder("12:00 Lunch", timeCmp);
        schedule.addInOrder("09:00 Breakfast", timeCmp);
        schedule.addInOrder("18:00 Dinner", timeCmp);
        schedule.addInOrder("15:00 Meeting", timeCmp);
        schedule.addInOrder("10:30 Coffee Break", timeCmp);

        System.out.println("Scheduled events in order:");
        schedule.printList();
    }


    // LL9 – Bug Tracker List (Remove by ID)
    private static void runLL9_BugTrackerRemoveById() {

        CSLinkedList<String> bugs = new CSLinkedList<>();

        // Add some bug IDs (with duplicates)
        bugs.add("BUG-101");
        bugs.add("BUG-102");
        bugs.add("BUG-103");
        bugs.add("BUG-101");
        bugs.add("BUG-104");

        System.out.println("Initial bug list:");
        bugs.printList();

        // Remove first occurrence of BUG-101
        System.out.println("\nRemoving first occurrence of BUG-101...");
        bugs.removeFirstOccurrence("BUG-101");
        bugs.printList();

        // Remove first occurrence of a bug that doesn't exist
        System.out.println("\nRemoving BUG-999 (nonexistent)...");
        boolean removed = bugs.removeFirstOccurrence("BUG-999");
        System.out.println("Removed? " + removed);
        bugs.printList();
    }


    // LL10 – Playlist Shuffle Copy
    private static void runLL10_PlaylistShuffleCopy() {

        CSLinkedList<String> playlist = new CSLinkedList<>();

        // Original playlist
        playlist.add("Song A");
        playlist.add("Song B");
        playlist.add("Song C");
        playlist.add("Song D");

        System.out.println("Original playlist:");
        playlist.printList();

        // Make a copy
        CSLinkedList<String> shuffled = playlist.copy();

        // Shuffle / swap some elements in the copy
        System.out.println("\nShuffling the copied playlist...");
        // Simple swap: swap index 0 and 2
        String temp = shuffled.get(0);
        shuffled.set(0, shuffled.get(2));
        shuffled.set(2, temp);

        System.out.println("\nShuffled playlist (copy):");
        shuffled.printList();

        System.out.println("\nOriginal playlist (unchanged):");
        playlist.printList();
    }

}
