package edu.course.lab03;

public class PriceCalculator{
    DiscountPolicy policy;
    PriceCalculator(DiscountPolicy policy){
        if (policy == null){
            throw new NullPointerException("nolik");
        }
        this.policy = policy;
    }
    public double finalPrice(double price) {
        return policy.apply(price);
    }
    public DiscountPolicy set(DiscountPolicy pol){
        policy = pol;
        return  pol;
    }
}
//хранит в себе политику