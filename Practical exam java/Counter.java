
public abstract class Counter implements Runnable {

    private String name;
    private String[] items;
    private DaySales daySales;

    private int bills = 0;
    private int rejected = 0;
    private int amount = 0;

    public Counter(String name, String[] items, DaySales daySales) {
        this.name = name;
        this.items = items;
        this.daySales = daySales;
    }

    public abstract int extraCharge();

    @Override
    public void run() {
        for (String item : items) {
            try {
                int price = Menu.price(item) + extraCharge();

                Thread.sleep(50);

                int billNumber = daySales.issueBill(price);

                bills++;
                amount += price;

                System.out.println(
                    String.format("B%02d", billNumber)
                    + " " + name
                    + " " + item
                    + " Rs. " + price
                );

            } catch (ItemUnavailableException e) {
                rejected++;

                System.out.println(name + " rejected: " + e.getMessage());

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    public String getName() {
        return name;
    }

    public int getBills() {
        return bills;
    }

    public int getRejected() {
        return rejected;
    }

    public int getAmount() {
        return amount;
    }
}
