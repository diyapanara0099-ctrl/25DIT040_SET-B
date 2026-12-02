
public class DineInCounter extends Counter {

    public DineInCounter(String[] items, DaySales daySales) {
        super("Dine-in", items, daySales);
    }

    @Override
    public int extraCharge() {
        return 20;
    }
}
