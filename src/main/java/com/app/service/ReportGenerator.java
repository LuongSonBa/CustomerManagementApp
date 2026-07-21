package com.app.service;

import com.app.model.Customer;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

/**
 * レポート出力処理クラス (Report Generator Class)
 * 抽出した顧客データを綺麗に整列された表(テーブル形式)にしてテキストファイルに出力します。
 */
public class ReportGenerator {

    /**
     * Gold会員向けのマーケティングレポートを表形式のテキストファイル(.txt)として自動生成する
     */
    public void exportMarketingReport(List<Customer> customers, String filePath) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            
            // ヘッダータイトルの出力
            bw.write("=========================================================================================\n");
            bw.write("                      🎯 ターゲットマーケティング対象者リスト (Gold会員)\n");
            bw.write("                      作成日: " + LocalDate.now() + "\n");
            bw.write("=========================================================================================\n\n");

            // 表の天板（上枠）
            bw.write("┌────┬─────────────────┬────┬──────────┬──────────────────────┬──────────────┐\n");
            bw.write("│ ID │ 名前            │年齢│ 会員種別 │ Email                │ TEL          │\n");
            bw.write("├────┼─────────────────┼────┼──────────┼──────────────────────┼──────────────┤\n");

            // データ行を表形式で1行ずつ綺麗に整形して出力
            for (Customer c : customers) {
                String row = String.format("│ %-2d │ %-15s │ %-2d │ %-8s │ %-20s │ %-12s │\n",
                        c.getId(),
                        c.getName(),
                        c.getAge(),
                        c.getMembershipType(),
                        c.getEmail(),
                        c.getPhone()
                );
                bw.write(row);
            }

            // 表の底面（下枠）
            bw.write("└────┴─────────────────┴────┴──────────┴──────────────────────┴──────────────┘\n\n");

            // アクションプランメッセージ
            bw.write("【アクションプラン】\n");
            bw.write("上記 " + customers.size() + " 名の優良顧客に対して、今月の「Gold会員限定20%OFFクーポン」をメール配信します。\n");
            
            System.out.println("✅ [File I/O] 美しい表形式のマーケティングレポートを出力しました -> " + filePath);

        } catch (IOException e) {
            System.err.println("❌ [File I/O Error] レポート出力失敗: " + e.getMessage());
        }
    }
}