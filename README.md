# AEROPHILE

**Frutiger AeroをコンセプトとしたECサイト**

## プロジェクト概要 | Overview

AEROPHILEは、2000年代のデザインスタイルである「Frutiger Aero」をコンセプトに制作したECサイトです。

自然、水、透明感のあるデザインを取り入れ、独自の世界観を表現しました。

フロントエンドのデザインからバックエンドの処理、データベースとの連携まで、個人で開発を行いました。

## 開発概要 | Project Information

| 項目 | 内容 |
|---|---|
| プロジェクト名 | AEROPHILE |
| 開発形態 | 個人プロジェクト |
| 開発期間 | 約3週間 |
| 開発内容 | ECサイトの設計・実装 |
| 開発環境 | Eclipse |

## 使用技術 | Tech Stack

### Frontend

- HTML5
- CSS3
- JavaScript
- jQuery
- JSP

### Backend

- Java
- Servlet
- JDBC

### Database

- Oracle Database
- SQL

### Development Environment

- Eclipse
- Apache Tomcat
- Git / GitHub

## 主な機能 | Features

### 会員管理

- 会員登録・ログイン・ログアウト
- IDの重複確認
- 会員情報の確認・変更
- 会員退会
- メールによる仮パスワードの発行

### 商品管理

- 商品一覧・詳細表示
- 商品登録・編集・削除

### カート・注文管理

- カートへの商品追加
- 商品数量の変更・削除
- 注文情報の登録
- 注文履歴・注文詳細の確認
- 配送情報の管理

### カスタマーサポート

- お知らせ（Notice）
- よくある質問（FAQ）
- お問い合わせ（Q&A）
- 投稿の登録・編集・削除
- お問い合わせへの回答

### 管理者機能

- 会員一覧・詳細情報の確認
- 会員ステータスの変更
- 注文一覧・詳細情報の確認
- 注文ステータスの変更

## システム構成 | Architecture

MVCモデルをベースとした構成を採用し、画面表示、リクエスト処理、データベース操作を分離しました。

- JSP：画面表示
- Servlet：リクエストの受付・画面遷移
- Command：各機能の処理
- Dao：データベース操作
- Dto：データの受け渡し

## ディレクトリ構成 | Directory Structure

    AEROPHILE/
    └── src/
        └── main/
            ├── java/
            │   ├── command/
            │   ├── common/
            │   ├── controller/
            │   ├── dao/
            │   ├── dto/
            │   ├── mail/
            │   └── util/
            └── webapp/
                ├── common/
                ├── css/
                ├── images/
                ├── js/
                ├── videos/
                ├── WEB-INF/
                └── index.jsp

## デザインコンセプト | Design Concept

Frutiger Aeroの特徴である透明感、自然、光沢のある質感を取り入れ、2000年代のデジタルデザインを現代のECサイトに表現しました。

- 淡いブルーを基調とした配色
- ガラスのような透明感のあるUI
- 自然や水をモチーフとしたビジュアル
- レトロな雰囲気のポップアップウィンドウ
- ピクセルフォントを活用したデザイン

## 工夫した点 | Development Highlights

- Servlet、Command、Dao、Dtoを分離し、機能ごとにコードを管理しました。
- JDBCを使用し、Oracle Databaseと連携する機能を実装しました。
- 共通のヘッダーやフッター、ポップアップを活用し、サイト全体のデザインに統一感を持たせました。
- データベースやメールの接続情報を環境変数で管理する構成にしました。

## 実行環境 | Setup

本プロジェクトの実行には、Java、Apache Tomcat、Oracle Databaseが必要です。

データベースおよびメールの接続情報は、以下の環境変数を使用します。

    AEROPHILE_DB_URL
    AEROPHILE_DB_USER
    AEROPHILE_DB_PASSWORD
    AEROPHILE_MAIL_USER
    AEROPHILE_MAIL_PASSWORD

※ GitHub PagesではJSPおよびServletを実行できないため、別途サーバー環境が必要です。

## 今後の課題 | Future Improvements

- AWSを活用したWebサイトの公開
- セキュリティの強化
- レスポンシブデザインの改善
- ユーザビリティの向上

## 開発者 | Developer

**Park Sang-a（パク・サンア）**

GitHub: https://github.com/sangah101-lab
