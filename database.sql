-- financial_db Management System DDL
-- Database: MySQL 8.0+

CREATE DATABASE IF NOT EXISTS financial_db;
USE financial_db;

-- =======================
-- 顧客テーブル（顧客の基本情報を管理）
-- =======================
CREATE TABLE customers (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '顧客ID',
    name VARCHAR(100) NOT NULL COMMENT '氏名',
    email VARCHAR(150) UNIQUE NOT NULL COMMENT 'メールアドレス',
    phone VARCHAR(20) COMMENT '電話番号',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '登録日時'
);

-- =======================
-- 顧客詳細テーブル（1対1：顧客ごとの詳細情報）
-- =======================
CREATE TABLE customer_details (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '顧客詳細ID',
    customer_id BIGINT UNIQUE NOT NULL COMMENT '顧客ID',
    address VARCHAR(255) COMMENT '住所',
    my_number VARCHAR(20) UNIQUE COMMENT 'マイナンバー',
    birthday DATE COMMENT '生年月日'
);

-- =======================
-- 銀行口座テーブル（1対多：顧客が複数の口座を持つ）
-- =======================
CREATE TABLE bank_accounts (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '口座ID',
    customer_id BIGINT NOT NULL COMMENT '顧客ID',
    account_number VARCHAR(20) UNIQUE NOT NULL COMMENT '口座番号',
    balance DECIMAL(15,2) DEFAULT 0 COMMENT '残高',
    account_type ENUM('普通預金', '当座預金', '定期預金') NOT NULL COMMENT '口座種別',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '開設日時'
);

-- =======================
-- 取引履歴テーブル（1対多：口座ごとの取引履歴）
-- =======================
CREATE TABLE transactions (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '取引ID',
    account_id BIGINT NOT NULL COMMENT '口座ID',
    transaction_type ENUM('入金', '出金', '振込') NOT NULL COMMENT '取引種別',
    amount DECIMAL(15,2) NOT NULL COMMENT '取引金額',
    transaction_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '取引日時',
    description VARCHAR(255) COMMENT '備考'
);

-- =======================
-- 金融商品テーブル（例：投資信託、ローンなど）
-- =======================
CREATE TABLE financial_products (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '金融商品ID',
    name VARCHAR(100) NOT NULL COMMENT '商品名',
    product_type ENUM('投資信託', 'ローン', '保険') NOT NULL COMMENT '商品種別',
    risk_level ENUM('低', '中', '高') COMMENT 'リスクレベル',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '登録日時'
);

-- =======================
-- 顧客と金融商品の中間テーブル（多対多）
-- =======================
CREATE TABLE customer_products (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '契約ID',
    customer_id BIGINT NOT NULL COMMENT '顧客ID',
    product_id BIGINT NOT NULL COMMENT '金融商品ID',
    contract_date DATE NOT NULL COMMENT '契約日',
    status ENUM('契約中', '解約済') DEFAULT '契約中' COMMENT '契約状態',
    UNIQUE (customer_id, product_id)
);

-- =======================
-- Dummy Data（テストデータ）
-- =======================

-- 顧客
INSERT INTO customers (name, email, phone) VALUES
('山田太郎', 'taro.yamada@example.com', '090-1111-2222'),
('佐藤花子', 'hanako.sato@example.com', '080-3333-4444'),
('鈴木一郎', 'ichiro.suzuki@example.com', '070-5555-6666');

-- 顧客詳細
INSERT INTO customer_details (customer_id, address, my_number, birthday) VALUES
(1, '東京都新宿区西新宿1-1-1', '123456789012', '1985-05-20'),
(2, '神奈川県横浜市中区山下町2-2-2', '987654321098', '1990-10-10'),
(3, '大阪府大阪市北区梅田3-3-3', '456789123456', '1978-03-15');

-- 銀行口座
INSERT INTO bank_accounts (customer_id, account_number, balance, account_type) VALUES
(1, '10001', 500000, '普通預金'),
(1, '10002', 200000, '定期預金'),
(2, '20001', 800000, '普通預金'),
(3, '30001', 300000, '普通預金');

-- 取引履歴
INSERT INTO transactions (account_id, transaction_type, amount, description) VALUES
(1, '入金', 100000, '給与振込'),
(1, '出金', 20000, 'コンビニ引出し'),
(2, '入金', 200000, '定期預金積立'),
(3, '出金', 50000, 'クレジットカード引落し'),
(4, '入金', 100000, '現金入金');

-- 金融商品
INSERT INTO financial_products (name, product_type, risk_level) VALUES
('日経225インデックスファンド', '投資信託', '中'),
('住宅ローン（固定金利）', 'ローン', '低'),
('医療保険プランA', '保険', '低'),
('外貨建て投資信託', '投資信託', '高');

-- 顧客と金融商品（契約）
INSERT INTO customer_products (customer_id, product_id, contract_date, status) VALUES
(1, 1, '2020-01-10', '契約中'),
(1, 2, '2021-06-15', '契約中'),
(2, 3, '2022-03-01', '契約中'),
(3, 4, '2019-11-20', '解約済');