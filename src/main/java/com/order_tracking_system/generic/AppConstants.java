package com.order_tracking_system.generic;

import lombok.Getter;

public class AppConstants {

    private AppConstants(){}

    @Getter
    public enum OrderStatus{
        CREATED("CREATED"), PROCESSING("PROCESSING"), SHIPPED("SHIPPED"), DELIVERED("DELIVERED");

        private  String status;

        OrderStatus(String status) {
            this.status = status;
        }

    }
}
