package com.interswitchtest.TaskManagement.otherTestSections;

public class Section3 {

    public double discount (double price, int qty){
        if (qty>10){
            return price*0.9;
        }else return price;

    }


    public double calculateDiscount(double price, int qty){
        //we can add the property to the config file so it can be modified anytime
        final double Discount_threshold = 10;
        final double Discount_rate = 0.1;
        return qty > Discount_threshold?price *(1-Discount_rate):price;
    }
}
