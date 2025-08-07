package Lib.Discount;

import Lib.CartItem;

public interface DiscountStrategy {
    double calculateItemPrice(CartItem item);    
}
