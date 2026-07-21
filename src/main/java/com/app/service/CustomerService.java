package com.app.service;

import com.app.model.Customer;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 読み取ったデータを利用したビジネスロジック処理クラス
 */
public class CustomerService {

    /**
     * 指定された会員種別(Gold, Platinumなど)の顧客を抽出する
     */
    public List<Customer> filterByMembership(List<Customer> customers, String targetType) {
        return customers.stream()
                .filter(c -> c.getMembershipType().equalsIgnoreCase(targetType))
                .collect(Collectors.toList());
    }

    /**
     * 顧客の平均年齢を計算する
     */
    public double calculateAverageAge(List<Customer> customers) {
        if (customers.isEmpty()) return 0.0;
        return customers.stream()
                .mapToInt(Customer::getAge)
                .average()
                .orElse(0.0);
    }
}