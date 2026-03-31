class BillGenerator {
    public double generateBill(int itemTotal) {
        return itemTotal;
    }
    public double generateBill(int itemTotal, int discount) {
        return itemTotal - discount;
    }

    public double generateBill(int itemTotal, double discountPercent) {
        return itemTotal - (itemTotal * discountPercent / 100);
    }
}
class P2_4 {
    public static void main(String[] args) {
        BillGenerator bill = new BillGenerator();

        double regularCustomer = bill.generateBill(5000);
        System.out.println("Regular Customer Bill: " + regularCustomer);

        double privilegedCustomer = bill.generateBill(5000, 500); 

        System.out.println("Privileged Customer Bill: " + privilegedCustomer);

        double festiveOffer = bill.generateBill(5000, 10.0);
        System.out.println("Festive Offer Bill: " + festiveOffer);
    }
}

