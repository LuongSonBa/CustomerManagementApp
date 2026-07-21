package com.app.main;

import com.app.dao.CustomerDAO;
import com.app.dao.DatabaseInitializer;
import com.app.model.Customer;
import com.app.service.CustomerService;
import com.app.service.ReportGenerator;
import com.app.service.SpreadsheetReader;

import java.util.List;

/**
 * メイン実行クラス (Main Execution Class)
 * プログラムのエントリーポイントであり、全体の処理フローを制御します。
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=================== プログラム開始 ===================");

        // 1. データベースの初期化 (Init DB & Table)
        DatabaseInitializer.initDatabase();

        // 2. GoogleスプレッドシートのCSVエクスポートURLを指定
        String spreadsheetUrl = "https://docs.google.com/spreadsheets/d/1kKsgZpSxecwdmH4CDg_Y0ixC8zUrBYkZl60TiCCkQ9I/export?format=csv";

        // 3. Web(Googleスプレッドシート)から直接データを読み込み (Read Spreadsheet)
        SpreadsheetReader reader = new SpreadsheetReader();
        List<Customer> importedCustomers = reader.readFromUrl(spreadsheetUrl);

        // 4. DBへの保存とデータ活用プログラムの実行 (Save to DB & Process Data)
        if (!importedCustomers.isEmpty()) {
            CustomerDAO customerDAO = new CustomerDAO();
            
            // 読み取った顧客データをDBへ一括保存
            customerDAO.saveAll(importedCustomers);

            // DBから保存された最新の顧客データを取得
            List<Customer> dbCustomers = customerDAO.getAll();
            CustomerService service = new CustomerService();

            // 統計データの表示 (年齢の平均や全体の件数)
            System.out.println("\n📊 --- 顧客データ分析結果 (Data Analysis) ---");
            System.out.println("・総顧客数: " + dbCustomers.size() + " 名");
            System.out.printf("・平均年齢: %.1f 歳\n", service.calculateAverageAge(dbCustomers));

            // 特定の顧客条件でフィルタリング (例: Gold会員のみ抽出)
            System.out.println("\n🎯 --- 優良顧客(Gold会員)リストの抽出 ---");
            List<Customer> goldCustomers = service.filterByMembership(dbCustomers, "Gold");
            for (Customer c : goldCustomers) {
                System.out.println(c);
            }

            // =======================================================
            // ✨ 【クリエイティブ追加機能】(Sáng tạo & Thực tế)
            // 抽出したGold会員のデータを元に、マーケティング用の配信テキストレポートを自動生成する
            // =======================================================
            System.out.println("\n✨ --- 【追加機能】マーケティング用レポート自動生成 ---");
            ReportGenerator reportGenerator = new ReportGenerator();
            reportGenerator.exportMarketingReport(goldCustomers, "Marketing_Campaign_Report.txt");

        } else {
            System.err.println("⚠️ データを取得できませんでした。スプレッドシートの共有設定を確認してください。");
        }

        System.out.println("\n=================== プログラム終了 ===================");
    }
}