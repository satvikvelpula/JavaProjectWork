public class Customer {

    private static int id_count;
    private int id;
    private long start_time;
    private long end_time;


    public Customer(long start_time, long end_time) {
        id_count++;
        this.id = id_count;
        this.start_time = start_time;
        this.end_time = end_time;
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

        Customer c1 = new Customer(1000, 5000);
        Customer c2 = new Customer(2000, 7000);

        System.out.println("Customer ID: " + c1.getId());
        System.out.println("Time spent: " + c1.getTimeSpent());

        System.out.println("Customer ID: " + c2.getId());
        System.out.println("Time spent: " + c2.getTimeSpent());
    }
}
