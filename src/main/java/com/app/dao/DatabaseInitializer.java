package com.app.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * データベース初期化クラス (Database Initializer Class)
 * アプリケーション起動時に必要なデータベースとテーブルの自動作成を行います。
 */
public class DatabaseInitializer {
    // SQLiteデータベースファイルへの接続URL
    public static final String DB_URL = "jdbc:sqlite:customers.db";

    /**
     * データベースおよびテーブルが存在しない場合、新規作成するメソッド
     */
    public static void initDatabase() {
        // 顧客(customers)テーブル作成のSQL文
        String sql = "CREATE TABLE IF NOT EXISTS customers ("
                + " id INTEGER PRIMARY KEY,"
                + " name TEXT NOT NULL,"
                + " email TEXT,"
                + " phone TEXT,"
                + " age INTEGER,"
                + " membership_type TEXT"
                + ");";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement()) {
            
            // SQL文を実行してテーブルを作成
            stmt.execute(sql);
            System.out.println("✅ [DB] データベースとテーブルの初期化が完了しました。");
            
        } catch (SQLException e) {
            System.err.println("❌ [DB Error] テーブル作成失敗: " + e.getMessage());
        }
    }
}