// ArrayQueueDriver.java
// Starter file for the Queue portion of the Data Structures assignment.
// DO NOT change the class name or the signature of main().
// Implement ONLY the method for your assigned task (e.g., runQ2_CallCenterQueue).

public class ArrayQueueDriver {

    public static void main(String[] args) {
        // TODO: Uncomment EXACTLY ONE of the following lines,
        // then implement that method below.

        //runQ1_PrintQueue();
        //runQ2_CallCenterQueue();
        //runQ3_ThemeParkRideLine();
        //runQ4_CustomerServiceTickets();
        //runQ5_TaskSchedulingQueue();
        //runQ6_CheckoutLine();
        //runQ7_MessageQueueChatApp();
        //runQ8_PrintSpoolingBurst();
        runQ9_RoundRobinService();
    }

    // Q1 – Print Queue
    private static void runQ1_PrintQueue() {
        ArrayQueue<String> printerQueue = new ArrayQueue<>();

        // Enqueue documents
        printerQueue.offer("Document1.pdf");
        printerQueue.offer("Document2.docx");
        printerQueue.offer("Document3.pptx");
        printerQueue.offer("Document4.txt");

        System.out.println("Initial printer queue:");
        printQueue(printerQueue);

        // Print (dequeue) documents
        System.out.println("\nPrinting documents...");
        while (!printerQueue.isEmpty()) {
            System.out.println("Printing: " + printerQueue.poll());
        }

        System.out.println("\nPrinter queue is now empty.");
    }

    // Q2 – Call Center Queue
    private static void runQ2_CallCenterQueue() {
        ArrayQueue<String> callQueue = new ArrayQueue<>();

        // Incoming calls
        callQueue.offer("Alice");
        callQueue.offer("Bob");
        callQueue.offer("Charlie");
        callQueue.offer("Diana");

        System.out.println("Incoming call queue:");
        printQueue(callQueue);

        // Answer calls
        System.out.println("\nAnswering calls...");
        while (!callQueue.isEmpty()) {
            String caller = callQueue.poll();
            System.out.println("Answering call from: " + caller);
        }

        System.out.println("\nAll calls have been answered.");
    }

    // Q3 – Theme Park Ride Line
    private static void runQ3_ThemeParkRideLine() {
        ArrayQueue<String> rideLine = new ArrayQueue<>();

        // Riders entering the line
        rideLine.offer("Emma");
        rideLine.offer("Liam");
        rideLine.offer("Olivia");
        rideLine.offer("Noah");

        System.out.println("Initial ride line:");
        printQueue(rideLine);

        // Riders boarding the ride
        System.out.println("\nBoarding the ride...");
        while (!rideLine.isEmpty()) {
            String rider = rideLine.poll();
            System.out.println(rider + " boards the ride.");
        }

        System.out.println("\nAll riders have boarded.");
    }

    /** Helper method to print queue contents */
    private static void printQueue(ArrayQueue<String> queue) {
        ArrayQueue<String> temp = new ArrayQueue<>(queue.size());
        for (String person : queue) {
            System.out.println(person);
            temp.offer(person);
        }
    }

    // Q4 – Customer Service Tickets
    private static void runQ4_CustomerServiceTickets() {
        ArrayQueue<Integer> ticketQueue = new ArrayQueue<>();

        // Tickets submitted
        ticketQueue.offer(101);
        ticketQueue.offer(102);
        ticketQueue.offer(103);
        ticketQueue.offer(104);

        System.out.println("Tickets in queue:");
        printTicketQueue(ticketQueue);

        // Handling tickets
        System.out.println("\nHandling tickets...");
        while (!ticketQueue.isEmpty()) {
            int ticket = ticketQueue.poll();
            System.out.println("Handling ticket #" + ticket);
        }

        System.out.println("\nAll tickets have been handled.");
    }

    private static void printTicketQueue(ArrayQueue<Integer> queue) {
        ArrayQueue<Integer> temp = new ArrayQueue<>(queue.size());
        for (Integer ticket : queue) {
            System.out.println("Ticket #" + ticket);
            temp.offer(ticket);
        }
    }

    // Q5 – Task Scheduling Queue
    private static void runQ5_TaskSchedulingQueue() {
        ArrayQueue<String> taskQueue = new ArrayQueue<>();

        // Enqueue tasks
        taskQueue.offer("Task1: Load Data");
        taskQueue.offer("Task2: Process Data");
        taskQueue.offer("Task3: Save Results");
        taskQueue.offer("Task4: Send Report");

        System.out.println("Initial CPU task queue:");
        printTaskQueue(taskQueue);

        // Run tasks
        System.out.println("\nProcessing tasks...");
        while (!taskQueue.isEmpty()) {
            String task = taskQueue.poll();
            System.out.println("Running: " + task);
        }

        System.out.println("\nAll tasks have been processed.");
    }

    private static void printTaskQueue(ArrayQueue<String> queue) {
        ArrayQueue<String> temp = new ArrayQueue<>(queue.size());
        for (String task : queue) {
            System.out.println(task);
            temp.offer(task);
        }
    }


    // Q6 – Checkout Line at a Store
    private static void runQ6_CheckoutLine() {
        ArrayQueue<String> checkoutQueue = new ArrayQueue<>();

        // Customers arriving at the checkout
        checkoutQueue.offer("John");
        checkoutQueue.offer("Mary");
        checkoutQueue.offer("Alex");
        checkoutQueue.offer("Sophia");

        System.out.println("Current checkout line:");
        printQueue(checkoutQueue);

        // Customers checking out
        System.out.println("\nProcessing checkout...");
        while (!checkoutQueue.isEmpty()) {
            String customer = checkoutQueue.poll();
            System.out.println(customer + " has checked out.");
        }

        System.out.println("\nAll customers have been served.");
    }

    private static void runQ7_MessageQueueChatApp() {
        ArrayQueue<String> messageQueue = new ArrayQueue<>();

        // Messages being sent
        messageQueue.offer("Hi Alice!");
        messageQueue.offer("Are you coming to the meeting?");
        messageQueue.offer("Don't forget the report.");
        messageQueue.offer("See you later!");

        System.out.println("Messages queued for delivery:");
        printQueue(messageQueue);

        // Deliver messages
        System.out.println("\nDelivering messages...");
        while (!messageQueue.isEmpty()) {
            String message = messageQueue.poll();
            System.out.println("Delivered: " + message);
        }

        System.out.println("\nAll messages have been delivered.");
    }

    // Q8 – Print Spooling with Burst of Jobs
    private static void runQ8_PrintSpoolingBurst() {
        ArrayQueue<String> printQueue = new ArrayQueue<>();

        // Burst of print jobs arrives
        System.out.println("Adding print jobs to the spool:");
        printQueue.offer("Job1: Document_A.pdf");
        printQueue.offer("Job2: Document_B.docx");
        printQueue.offer("Job3: Spreadsheet.xlsx");
        printQueue.offer("Job4: Presentation.pptx");
        printQueue.offer("Job5: Report.pdf");

        printQueueStatus(printQueue);

        // Processing print jobs
        System.out.println("\nPrinting jobs...");
        while (!printQueue.isEmpty()) {
            String job = printQueue.poll();
            System.out.println("Printing: " + job);
        }

        System.out.println("\nAll print jobs have been completed.");
    }

    /** Helper method to print queue status */
    private static void printQueueStatus(ArrayQueue<String> queue) {
        ArrayQueue<String> temp = new ArrayQueue<>(queue.size());
        System.out.println("Current print queue:");
        for (String job : queue) {
            System.out.println(job);
            temp.offer(job);
        }
    }


    // Q9 – Round-Robin Service (Single Queue Version)
    private static void runQ9_RoundRobinService() {
        ArrayQueue<String> serviceQueue = new ArrayQueue<>();

        // People needing service
        serviceQueue.offer("Alice");
        serviceQueue.offer("Bob");
        serviceQueue.offer("Charlie");
        serviceQueue.offer("Diana");

        System.out.println("Initial service queue:");
        printQueue(serviceQueue);

        int rounds = 3; // number of full cycles through the queue
        System.out.println("\nStarting round-robin service for " + rounds + " rounds...\n");

        for (int r = 0; r < rounds; r++) {
            int size = serviceQueue.size(); // process current queue size per round
            for (int i = 0; i < size; i++) {
                String person = serviceQueue.poll();
                System.out.println("Serving: " + person);
                // Person still needs service, put them back at the rear
                serviceQueue.offer(person);
            }
            System.out.println("Queue after round " + (r + 1) + ":");
            printQueue(serviceQueue);
            System.out.println();
        }

        System.out.println("Round-robin service complete.");
    }
}
