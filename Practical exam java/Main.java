


class DaySales {
    private int billCount = 0;
    private double total = 0;

    public synchronized void addSale(double amount) {
        billCount++;
        total += amount;
    }

    public synchronized int getBillCount() {
        return billCount;
    }

    public synchronized double getTotal() {
        return total;
    }
}

abstract class Counter implements Runnable {
    protected String[] items;
    protected DaySales daySales;
    protected int bills = 0;
    protected int rejected = 0;
    protected double amount = 0;

    public Counter(String[] items, DaySales daySales) {
        this.items = items;
        this.daySales = daySales;
    }

    public abstract String getName();

    protected abstract double getPrice(String item);

    @Override
    public void run() {
        for (String item : items) {
            double price = getPrice(item);

            if (price > 0) {
                bills++;
                amount += price;
                daySales.addSale(price);
            } else {
                rejected++;
            }
        }
    }

    public int getBills() {
        return bills;
    }

    public int getRejected() {
        return rejected;
    }

    public double getAmount() {
        return amount;
    }
}

class DineInCounter extends Counter {

    public DineInCounter(String[] items, DaySales daySales) {
        super(items, daySales);
    }

    @Override
    public String getName() {
        return "Dine-In Counter";
    }

    @Override
    protected double getPrice(String item) {
        switch (item) {
            case "Pizza": return 250;
            case "Soup": return 100;
            case "Sushi": return 300;
            case "Pasta": return 200;
            default: return -1;
        }
    }
}

class OnlineCounter extends Counter {

    public OnlineCounter(String[] items, DaySales daySales) {
        super(items, daySales);
    }

    @Override
    public String getName() {
        return "Online Counter";
    }

    @Override
    protected double getPrice(String item) {
        switch (item) {
            case "Pizza": return 250;
            case "Soup": return 100;
            case "Burger": return 150;
            case "Pasta": return 200;
            default: return -1;
        }
    }
}

public class Main {

    public static void main(String[] args) {

        DaySales daySales = new DaySales();

        String[] dineInItems = {
            "Pizza", "Soup", "Sushi", "Pasta"
        };

        String[] onlineItems = {
            "Soup", "Pasta", "Burger", "Pizza"
        };

        Counter[] counters = {
            new DineInCounter(dineInItems, daySales),
            new OnlineCounter(onlineItems, daySales)
        };

        Thread[] threads = new Thread[counters.length];

        for (int i = 0; i < counters.length; i++) {
            threads[i] = new Thread(counters[i], counters[i].getName());
            threads[i].start();
        }

        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        int totalRejected = 0;

        for (Counter counter : counters) {
            System.out.println(
                counter.getName()
                + " Bills: " + counter.getBills()
                + ", Rejected: " + counter.getRejected()
                + ", Amount: Rs. " + counter.getAmount()
            );

            totalRejected += counter.getRejected();
        }

        System.out.println("Total Bills: " + daySales.getBillCount());
        System.out.println("Total Rejected: " + totalRejected);
        System.out.println("Day Total: Rs. " + daySales.getTotal());
    }
}
