import java.util.ArrayList;
import java.util.List;

abstract class Product {
    protected String id;
    protected String name;
    protected double price;
    protected String category;

    public Product(String productId, String name, double price, String category) {
        this.id = productId;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public abstract String getInfo();
}

class ElectronicProduct extends Product {
    private final String imei;
    private int warrantyMonths;

    public ElectronicProduct(String productId, String name, double price, String imei, int warrantyMonths) {
        super(productId, name, price, "Electronic");
        this.imei = imei;
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public String getInfo() {
        return "[Electronic] " + name + " - " + price + "₫ - IMEI: " + imei + ", BH: " + warrantyMonths + " tháng";
    }
}

class FoodProduct extends Product {
    private final String expiryDate;

    public FoodProduct(String productId, String name, double price, String expiryDate) {
        super(productId, name, price, "Food");
        this.expiryDate = expiryDate;
    }

    @Override
    public String getInfo() {
        return "[Food] " + name + " - " + price + "₫ - HSD: " + expiryDate;
    }
}

interface PaymentMethod {
    void pay(double amount, String customerName);
}

class CashPayment implements PaymentMethod {
    @Override
    public void pay(double amount, String customerName) {
        System.out.println("Khách hàng: " + customerName + ". Tổng tiền: " + String.format("%,.0f", amount) + "₫. Thanh toán tiền mặt thành công.");
    }
}

class CreditCardPayment implements PaymentMethod {
    @Override
    public void pay(double amount, String customerName) {
        System.out.println("Khách hàng: " + customerName + ". Tổng tiền: " + String.format("%,.0f", amount) + "₫. Thanh toán bằng thẻ tín dụng thành công.");
    }
}

class MomoPayment implements PaymentMethod {
    @Override
    public void pay(double amount, String customerName) {
        System.out.println("Khách hàng: " + customerName + ". Tổng tiền: " + String.format("%,.0f", amount) + "₫. Thanh toán bằng ví Momo thành công.");
    }
}

class Order {
    private String customerName;
    private List<Product> products;
    private PaymentMethod paymentMethod;

    public Order(String customerName, PaymentMethod paymentMethod) {
        this.customerName = customerName;
        this.paymentMethod = paymentMethod;
        this.products = new ArrayList<>();
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public double getTotal() {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice();
        }
        return total;
    }

    public void checkout() {
        double total = getTotal();
        paymentMethod.pay(total, customerName);
    }
}

public class Test {
    public static void main(String[] args) {
        // Danh sách sản phẩm
        Product p1 = new ElectronicProduct("E01", "Tai nghe Bluetooth", 200000, "123456789", 12);
        Product p2 = new FoodProduct("F01", "Bánh quy Oreo", 50000, "2025-12-31");

        // Đơn hàng 1 - Thanh toán tiền mặt
        Order order1 = new Order("Nguyễn Văn A", new CashPayment());
        order1.addProduct(p1);
        order1.addProduct(p2);
        order1.checkout();

        // Đơn hàng 2 - Thanh toán bằng thẻ tín dụng
        Product p3 = new ElectronicProduct("E02", "Laptop Dell", 5000000, "987654321", 24);
        Order order2 = new Order("Nguyễn Văn B", new CreditCardPayment());
        order2.addProduct(p3);
        order2.checkout();

        // Đơn hàng 3 - Thanh toán bằng ví Momo
        Product p4 = new FoodProduct("F02", "Sữa tươi Vinamilk", 30000, "2025-02-01");
        Order order3 = new Order("Nguyễn Văn C", new MomoPayment());
        order3.addProduct(p4);
        order3.checkout();
    }
}