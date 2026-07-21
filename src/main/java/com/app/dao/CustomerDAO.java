package com.app.dao;

import com.app.model.Customer;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * 顧客データのDB操作を担当するクラス (Data Access Object)
 */
public class CustomerDAO {

    /**
     * スプレッドシートから読み取った顧客データをデータベースに一括保存する
     */
    public void saveAll(List<Customer> customers) {
        String sql = "INSERT OR REPLACE INTO customers(id, name, email, phone, age, membership_type) VALUES(?, ?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(DatabaseInitializer.DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            for (Customer c : customers) {
                pstmt.setInt(1, c.getId());
                pstmt.setString(2, c.getName());
                pstmt.setString(3, c.getEmail());
                pstmt.setString(4, c.getPhone());
                pstmt.setInt(5, c.getAge());
                pstmt.setString(6, c.getMembershipType());
                pstmt.addBatch(); // バッチ処理に追加
            }
            pstmt.executeBatch(); // バッチ実行
            System.out.println("✅ [DB] " + customers.size() + " 件の顧客データを正常にDBへ保存しました。");

        } catch (SQLException e) {
            System.err.println("❌ [DB Error] データ保存失敗: " + e.getMessage());
        }
    }

    /**
     * データベースからすべての顧客データを取得する
     */
    public List<Customer> getAll() {
        List<Customer> list = new ArrayList<>();
        String sql = "SELECT * FROM customers";

        try (Connection conn = DriverManager.getConnection(DatabaseInitializer.DB_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Customer(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getInt("age"),
                        rs.getString("membership_type")
                ));
            }
        } catch (SQLException e) {
            System.err.println("❌ [DB Error] データ取得失敗: " + e.getMessage());
        }
        return list;
    }
}