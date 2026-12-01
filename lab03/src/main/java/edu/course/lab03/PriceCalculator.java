package edu.course.lab03;

public class PriceCalculator{
    DiscountPolicy discountPolicy;
    PriceCalculator(DiscountPolicy discountPolicy){
        this.discountPolicy = discountPolicy;
    }
}
//хранит в себе политику