import java.util.*;
import java.util.LinkedList;
import java.util.Scanner;

import static java.lang.System.in;

public class Customer {

    private static int id_count;
    private int id;
    private long start_time;
    private long end_time;


    public Customer() {
        id_count++;
        this.id = id_count;
        this.start_time = 0;
        this.end_time = 0;
    }

    public void setStartTimeStamp(long stamp) {
        this.start_time = stamp;
    }

    public void setEndTimeStamp(long stamp) {
        this.end_time = stamp;
    }

    public int getId() {
        return id;
    }

    public long getStart_time() {
        return start_time;
    }

    public void setStart_time(long time) {
        this.start_time = time;
    }

    public long getStop_time() {
        return end_time;
    }

    public void setStop_time(long time) {
        this.end_time = time;
    }

    public long getTimeSpent() {
        return end_time - start_time;
    }
}


class CustomerTest {
    public static void main(String[] args) {

        // Write a test program and print the time spent in the queue by each removed client.
        // To measure the time, you can use the System.nanotime() method.
        LinkedList<Customer> queue = new LinkedList<>();
        boolean valid = true;

        while (valid) {

            Scanner scanner = new Scanner(in);
            System.out.println("Would you like to queue or dequeue? (Q/D): ");
            String option = scanner.nextLine();

            if (option.trim().toUpperCase().equals("Q")) { //queue
                System.out.println("Add Customer into queue? (Y/N): ");
                String output = scanner.nextLine();

                if (output.trim().toUpperCase().equals("Y")) {
                    valid = true;
                    Customer customer = new Customer();
                    queue.addLast(customer);
                    System.out.println("Added customer into queue. Customer: " + customer.getId());
                    customer.setStartTimeStamp(System.nanoTime());
                    System.out.println("Starting customer time stamp. Customer: " + customer.getId() + " Customer's Time Stamp: " + customer.getStart_time());
                }

                else if (output.trim().toUpperCase().equals("N")) {
                    valid = false;
                    System.out.println("Okay! Goodbye. ");
                }

                else {
                    valid = false;
                    System.out.println("Output was invalid. ");
                }


            }

            else if (option.trim().toUpperCase().equals("D")) { //deque
                System.out.println("Remove Customer into queue? (Y/N): ");
                String output = scanner.nextLine();

                if (output.trim().toUpperCase().equals("Y")) {
                    try {
                        Customer customer_removed = queue.removeFirst();
                        System.out.println("Removed customer from queue. Customer: " + customer_removed.getId());
                        customer_removed.setEndTimeStamp(System.nanoTime());
                        System.out.println("Stopping customer time stamp. Customer: " + customer_removed.getId() + " Customer's Ending Time Stamp: " + customer_removed.getStop_time());

                        long formula = customer_removed.getStop_time() - customer_removed.getStart_time();
                        System.out.println("Time spent: " + formula);

                    } catch (NoSuchElementException e) {
                        System.out.println("There is nothing in the queue yet. ");
                    }

                }

                else if (output.trim().toUpperCase().equals("N")) {
                    valid = false;
                    System.out.println("Okay! Goodbye. ");
                }

                else {
                    valid = false;
                    System.out.println("Output was invalid. ");
                }

            }
            else {
                valid = false;
                System.out.println("Not an option. ");
            }






        }
    }
}
