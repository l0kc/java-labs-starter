package edu.course.lab03;

public class PercentDiscount implements DiscountPolicy{
    private final int dis;
    PercentDiscount(int dis){
        if (dis < 0 || dis > 100) {
            throw new IllegalArgumentException("так нельзя");
        }
        this.dis = dis;
    }
    @Override
    public double apply(double price){
        if (price < 0){
            throw new IllegalArgumentException("так нельзя");
        }
        return price - (price * dis / 100);
    }
}
// прмиеняет скидку на цену

class NoDiscount implements DiscountPolicy {
    @Override
    public double apply(double price) {
        if (price < 0){
            throw new IllegalArgumentException("так нельзя");
        }
        return price;
    }
}
//просто возвращает цену