import java.util.ArrayList;

public class Invoice {
    private Customer customer;
    private ArrayList<LineItem> lineItems = new ArrayList<>();

    public Invoice(Customer customer) {
        this.customer = customer;
    }

    public void addLineItem(LineItem item) {
        lineItems.add(item);
    }

    public double getTotalAmount() {
        return lineItems.stream().mapToDouble(LineItem::getTotal).sum();
    }

    public String getInvoiceText() {
        StringBuilder sb = new StringBuilder();
        sb.append("===== INVOICE =====\n");
        sb.append("Customer: ").append(customer.getName()).append("\n");
        sb.append(customer.getAddress()).append("\n");
        sb.append("--------------------\n");
        for (LineItem item : lineItems) {
            sb.append(item).append("\n");
        }
        sb.append("--------------------\n");
        sb.append(String.format("Total Due: $%.2f\n", getTotalAmount()));
        sb.append("====================\n");
        return sb.toString();
    }
}

