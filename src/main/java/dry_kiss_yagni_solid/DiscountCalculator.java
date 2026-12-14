package dry_kiss_yagni_solid;

public class DiscountCalculator {
    public double calculateDiscount(double price, boolean isLoyalCustomer, boolean isFirstPurchase, boolean hasCoupon) {
        if (isLoyalCustomer && isFirstPurchase) {
            return price * (1 - 0.10);
        }
        if (isLoyalCustomer) {
            return price * (1 - 0.05);
        }
        if (hasCoupon) {
            return price * (1 - 0.07);
        }
        return price * (1 - 0.02);
    }
}
