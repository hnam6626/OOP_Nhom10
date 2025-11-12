package model;

public abstract class Product extends Entity implements Sellable {
    protected String unit;      // đơn vị: L, quả, kg...
    protected double quantity;  // số lượng
    protected double unitPrice; // giá/đơn vị
    public static int COUNT = 0;

    public Product(String id, String name, String unit, double quantity, double unitPrice) {
        super(id, name);
        this.unit = unit;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        COUNT++;
    }

    public String getUnit() { return unit; }
    public double getQuantity() { return quantity; }
    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double p) { this.unitPrice = p; }

    @Override
    public double revenue() { return quantity * unitPrice; }

    public abstract String getType();

    public String toCSV() {
        return String.join("|",
                getType(), id, name, unit,
                String.valueOf(quantity),
                String.valueOf(unitPrice));
    }

    @Override
    public String toString() {
        return String.format("%s - %s: %.2f %s x %.2f = %.2f",
                getType(), name, quantity, unit, unitPrice, revenue());
    }
}
