# 環境セットアップ
## DB
- Mysql 8をダウンロードして、ローカルで起動
- DBとテーブルを作成して、DDLは[こちら](./database.sql)

## Appセットアップ
### Frontendセットアップ

1. 最新の安定版のNodejsをダウンロード

2. Navigate to frontend directory:
```bash
cd frontend
```

3. Install dependencies:
```bash
npm install
```

4. Start the development server:
```bash
npm run dev
```

### Backendセットアップ
1. Java17をダウンロード
2. Backendを起動

# 基本設計書（金融システム）
## 1. ER図

```mermaid
erDiagram
    customers {
        BIGINT id PK "顧客ID"
        VARCHAR name "氏名"
        VARCHAR email "メールアドレス"
        VARCHAR phone "電話番号"
        TIMESTAMP created_at "登録日時"
    }

    customer_details {
        BIGINT id PK "顧客詳細ID"
        BIGINT customer_id UK,FK "顧客ID"
        VARCHAR address "住所"
        VARCHAR my_number "マイナンバー"
        DATE birthday "生年月日"
    }

    bank_accounts {
        BIGINT id PK "口座ID"
        BIGINT customer_id FK "顧客ID"
        VARCHAR account_number "口座番号"
        DECIMAL balance "残高"
        ENUM account_type "口座種別"
        TIMESTAMP created_at "開設日時"
    }

    transactions {
        BIGINT id PK "取引ID"
        BIGINT account_id FK "口座ID"
        ENUM transaction_type "取引種別"
        DECIMAL amount "取引金額"
        TIMESTAMP transaction_date "取引日時"
        VARCHAR description "備考"
    }

    financial_products {
        BIGINT id PK "金融商品ID"
        VARCHAR name "商品名"
        ENUM product_type "商品種別"
        ENUM risk_level "リスクレベル"
        TIMESTAMP created_at "登録日時"
    }

    customer_products {
        BIGINT id PK "契約ID"
        BIGINT customer_id FK "顧客ID"
        BIGINT product_id FK "商品ID"
        DATE contract_date "契約日"
        ENUM status "契約状態"
    }

    customers ||--o{ customer_details : "1対1"
    customers ||--o{ bank_accounts : "1対多"
    bank_accounts ||--o{ transactions : "1対多"
    customers ||--o{ customer_products : "多対多"
    financial_products ||--o{ customer_products : "多対多"
```

## 2. 画面一覧表

| 画面ID | 画面名           | 概要 | 主な機能 |
|--------|------------------|------|----------|
| SCR001 | 顧客一覧画面     | 顧客情報を一覧表示し、検索・詳細画面へ遷移可能 | 顧客検索、一覧表示、詳細リンク、登録ボタン |
| SCR002 | 顧客詳細画面     | 顧客の基本情報・口座・契約商品を表示 | 詳細表示、編集、口座リンク、商品リンク |
| SCR003 | 口座一覧画面     | 顧客ごとの口座情報を表示 | 一覧表示、取引履歴リンク、口座登録 |
| SCR004 | 取引履歴画面     | 口座ごとの取引履歴を表示 | 検索、一覧表示、CSV出力、取引登録 |
| SCR005 | 金融商品一覧画面 | 提供されている金融商品を一覧表示 | 一覧表示、検索、商品登録 |
| SCR006 | 商品契約画面     | 顧客と金融商品の契約情報を表示・登録 | 契約登録、契約状態変更 |

## 3. 機能一覧表

| 機能ID | 機能名         | 対象画面       | 概要 |
|--------|---------------|----------------|------|
| FUNC001 | 顧客検索       | 顧客一覧画面   | 氏名・メール・電話番号・登録日で検索可能 |
| FUNC002 | 顧客登録/編集  | 顧客詳細画面   | 新規登録や顧客情報の編集 |
| FUNC003 | 口座登録       | 口座一覧画面   | 顧客に新しい口座を追加 |
| FUNC004 | 取引登録       | 取引履歴画面   | 入金、出金、振込の取引を登録 |
| FUNC005 | CSV出力        | 取引履歴画面   | 取引履歴をCSVでダウンロード |
| FUNC006 | 金融商品登録   | 金融商品一覧画面 | 新しい商品を追加登録 |
| FUNC007 | 商品契約       | 商品契約画面   | 顧客と金融商品の契約を登録 |

## 4. 画面遷移図

```mermaid
flowchart TD
    A[SCR001 顧客一覧] --> B[SCR002 顧客詳細]
    B --> C[SCR003 口座一覧]
    C --> D[SCR004 取引履歴]
    A --> E[SCR005 金融商品一覧]
    E --> F[SCR006 商品契約]
    B --> F
```

## 5. 入力項目一覧

| 画面ID | 画面名       | 項目名 | 種別   | 必須 | 備考 |
|--------|--------------|--------|--------|------|------|
| SCR002 | 顧客詳細画面 | 氏名 | テキスト | ○ | 最大100文字 |
| SCR002 | 顧客詳細画面 | メールアドレス | テキスト | ○ | ユニーク制約、形式チェック |
| SCR002 | 顧客詳細画面 | 電話番号 | テキスト | - | ハイフンあり／なし対応 |
| SCR002 | 顧客詳細画面 | 住所 | テキスト | - | 255文字まで |
| SCR002 | 顧客詳細画面 | マイナンバー | テキスト | - | 12桁数字、マスク表示必須 |
| SCR002 | 顧客詳細画面 | 生年月日 | 日付 | - | yyyy-mm-dd 形式 |
| SCR006 | 商品契約画面 | 顧客ID | セレクト | ○ | 顧客一覧から選択 |
| SCR006 | 商品契約画面 | 商品ID | セレクト | ○ | 金融商品一覧から選択 |
| SCR006 | 商品契約画面 | 契約日 | 日付 | ○ | yyyy-mm-dd 形式 |
| SCR006 | 商品契約画面 | 契約状態 | セレクト | ○ | 契約中／解約済 |

## 6. 一覧カラム一覧

| 画面ID | 画面名 | カラム名 | ソート可否 | 備考 |
|--------|--------|----------|------------|------|
| SCR001 | 顧客一覧画面 | 顧客ID | ○ |  |
| SCR001 | 顧客一覧画面 | 氏名 | ○ |  |
| SCR001 | 顧客一覧画面 | メール | ○ |  |
| SCR001 | 顧客一覧画面 | 電話番号 | - |  |
| SCR001 | 顧客一覧画面 | 登録日時 | ○ | 新しい順に表示 |
| SCR003 | 口座一覧画面 | 口座ID | ○ |  |
| SCR003 | 口座一覧画面 | 口座番号 | ○ | ユニーク |
| SCR003 | 口座一覧画面 | 口座種別 | ○ | 普通／当座／定期 |
| SCR003 | 口座一覧画面 | 残高 | ○ | 小数点2桁 |
| SCR003 | 口座一覧画面 | 開設日時 | ○ | 新しい順 |
| SCR004 | 取引履歴画面 | 取引ID | - |  |
| SCR004 | 取引履歴画面 | 取引日 | ○ |  |
| SCR004 | 取引履歴画面 | 取引種別 | ○ |  |
| SCR004 | 取引履歴画面 | 金額 | ○ |  |
| SCR004 | 取引履歴画面 | 備考 | - |  |
| SCR006 | 商品契約画面 | 契約ID | - |  |
| SCR006 | 商品契約画面 | 顧客ID | - |  |
| SCR006 | 商品契約画面 | 商品ID | - |  |
| SCR006 | 商品契約画面 | 契約日 | ○ |  |
| SCR006 | 商品契約画面 | 契約状態 | ○ | 契約中は緑、解約済は灰色 |
