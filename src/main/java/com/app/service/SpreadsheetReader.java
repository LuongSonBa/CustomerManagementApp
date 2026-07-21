package com.app.service;

import com.app.model.Customer;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * GoogleスプレッドシートのURLから直接CSVデータを読み込むクラス
 */
public class SpreadsheetReader {

    /**
     * Web上のスプレッドシート(CSV URL)からデータを取得し、List<Customer>に変換する
     */
    public List<Customer> readFromUrl(String urlString) {
        List<Customer> customers = new ArrayList<>();

        try {
            // URLからデータストリームを開く (UTF-8)
            URL url = new URL(urlString);
            try (BufferedReader br = new BufferedReader(new InputStreamReader(url.openStream(), StandardCharsets.UTF_8))) {
                
                String line;
                boolean isHeader = true;

                while ((line = br.readLine()) != null) {
                    // 1行目のヘッダーをスキップ
                    if (isHeader) {
                        isHeader = false;
                        continue;
                    }

                    // CSVのカンマ区切りで分割
                    String[] data = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
                    
                    if (data.length >= 6) {
                        int id = Integer.parseInt(cleanString(data[0]));
                        String name = cleanString(data[1]);
                        String email = cleanString(data[2]);
                        String phone = cleanString(data[3]);
                        int age = Integer.parseInt(cleanString(data[4]));
                        String membershipType = cleanString(data[5]);

                        customers.add(new Customer(id, name, email, phone, age, membershipType));
                    }
                }
                System.out.println("✅ [URL] スプレッドシートからのデータ取得成功: " + customers.size() + " 件");
            }
        } catch (IOException e) {
            System.err.println("❌ [URL Error] スプレッドシートの読み込みに失敗しました: " + e.getMessage());
        }
        return customers;
    }

    private String cleanString(String str) {
        if (str == null) return "";
        return str.replace("\"", "").trim();
    }
}