package com.ss12bai3.component;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class HospitalInfo {

    @Value("${hospital.name}")
    private String name;

    @Value("${hospital.hotline}")
    private String hotline;

    public void printInfo() {
        System.out.println("Tên bệnh viện: " + name);
        System.out.println("Hotline: " + hotline);
    }
}