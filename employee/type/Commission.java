public class Commission extends Hourly {
    private double total_sales;
    private double commission_rate;

    public Commission(String eName, String eAddress, String ePhone,
            String socSecNumber, double rate, double commission_rate) {
        super(eName, eAddress, ePhone, socSecNumber, rate);
        this.commission_rate = commission_rate;
        this.total_sales = 0.0;
    }

    public void addSales(double total_sales) {
        this.total_sales += total_sales;
    }

    @Override
    public double pay() {
        double payment = super.pay();
        // add commission on total sales
        payment += this.total_sales * this.commission_rate;
        // reset total sales after paying commission
        this.total_sales = 0.0;
        return payment;
    }

    @Override
    public String toString() {
        String result = super.toString();
        result += "\nTotal Sales: " + total_sales;
        return result;
    }
}
