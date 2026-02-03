import java.util.*;
import java.util.LinkedList;
import java.util.Scanner;

import static java.lang.System.in;

public class Customer {

    private static int id_count;
    private int id;
    private long start_time;
    private long end_time;
    private long serviceTime;


    public Customer() {
        id_count++;
        this.id = id_count;
        this.start_time = 0;
        this.end_time = 0;
    }

    public void setServiceTime(long serviceTime) {
        this.serviceTime = serviceTime;
    }

    public long getServiceTime() {
        return serviceTime;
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

class ServicePoint {
    LinkedList<Customer> customer_queue;
    private List<Customer> servedCustomers;

    public ServicePoint(LinkedList<Customer> queue) {
        this.customer_queue = queue;
        this.servedCustomers = new ArrayList<>();
    }

    public void addToQueue(Customer customer) {
        customer_queue.addLast(customer);
        System.out.println("Added customer into queue. Customer: " + customer.getId());
        customer.setStartTimeStamp(System.nanoTime());
        System.out.println("Starting customer time stamp. Customer: " + customer.getId() + " Customer's Time Stamp: " + customer.getStart_time());
    }

    public Customer removeFromQueue() {
        Customer removed = customer_queue.removeFirst();
        System.out.println("Removed customer from queue. Customer: " + removed.getId());
        return removed;
    }

    public void serve() {
        while (!customer_queue.isEmpty()) {

            Customer customer = this.removeFromQueue();

            long serviceStarts = System.nanoTime();
            long waitingTime = serviceStarts - customer.getStart_time();
            long serviceTime = (long)(Math.random() * 5000);
            try {
                customer.setServiceTime(serviceTime);
                Thread.sleep(serviceTime);
            } catch(InterruptedException e) {
                System.out.println("Interrupted exception. ");
            }

            customer.setEndTimeStamp(System.nanoTime());
            servedCustomers.add(customer);

            long totalTime = customer.getStop_time() - customer.getStart_time();
            System.out.println("Customer " + customer.getId() +
                    " waiting time: " + waitingTime +
                    ", service time: " + serviceTime +
                    ", total time: " + totalTime);

        }
    }

    public double calculateAverageServiceTime() {
        if (servedCustomers.isEmpty()) return 0;
        long sum = 0;
        for (Customer c : servedCustomers) {
            sum += c.getServiceTime();
        }
        return sum / (double) servedCustomers.size();
    }

}

class CustomerGenerator {
    private ServicePoint servicePoint;

    public CustomerGenerator(ServicePoint servicePoint) {
        this.servicePoint = servicePoint;
    }

    public void generateCustomers(int n) {
        for (int i = 0; i < n; i++) {
            Customer customer = new Customer();
            servicePoint.addToQueue(customer);
        }
    }


        public static void main(String[] args) {

            LinkedList<Customer> queue = new LinkedList<>();
            ServicePoint sp = new ServicePoint(queue);

            CustomerGenerator generator = new CustomerGenerator(sp);
            generator.generateCustomers(5);
            sp.serve();

            double avgServiceTime = sp.calculateAverageServiceTime();
            System.out.println("Average service time: " + avgServiceTime + " ns");
        }

}



