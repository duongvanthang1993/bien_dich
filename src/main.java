abstract class Order {
    String id;
    protected double discount = 0;

    public Order(String id) {
        this.id = id;
    }

    public abstract double calculateFree();

    public void addVourcher(String code) {
        System.out.println("da ap dung ma giam gia [" + code + "] cho don hang " + this.id);
        this.discount = 5000;

    }

    public void addVourcher(String code, double extraDiscount) {
        System.out.println(" da ap dung ma dac biet[" + code + "] kem uu dai" + extraDiscount + " d cho don" + this.id);
        this.discount = extraDiscount;
    }
}

class StandarOder extends Order {
    public StandarOder(String id) {
        super(id);

    }

    @Override
    public double calculateFree() {
        return Math.max(0, 15000 - this.discount);
    }
}

class ExpressOrder extends Order {
    public ExpressOrder(String id) {
        super(id);
    }

    @Override
    public double calculateFree() {
        return Math.max(0, 30000 - this.discount);
    }
}

public class main {
    public static void main(String[] args) {

        Order[] order = {
                new StandarOder("std001"),
                new ExpressOrder("exp_001"),
                new StandarOder("std002"),
                new ExpressOrder("Exp_002")
        };
        order[1].addVourcher("freeship");
        order[3].addVourcher("vip_summer", 12000);
        System.out.println("bang tong ket don hang");

        for (Order o : order) {
            double funalFee = o.calculateFree();
            System.out.println("ma don: " + o.id + "| cuoc phi thuc te " + funalFee + "d");
        }

    }

}