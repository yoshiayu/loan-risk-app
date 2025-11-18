INSERT INTO customers (name, segment, risk_score) VALUES
('山田 太郎', 'リテール', 65),
('佐藤 花子', 'リテール', 80),
('ABC 株式会社', '法人', 55),
('XYZ 商事', '法人', 40);

INSERT INTO loans (customer_id, product, amount, status, risk_level, risk_comment) VALUES
(1, '住宅ローン', 30000000.00, 'ACTIVE', 'MEDIUM', '返済は順調だが、年収比率はやや高め'),
(1, 'カードローン', 800000.00, 'DELINQUENT', 'HIGH', '延滞 2 ヶ月目。要フォロー'),
(2, '自動車ローン', 2500000.00, 'ACTIVE', 'LOW', '勤務先安定。問題なし'),
(3, '運転資金ローン', 12000000.00, 'ACTIVE', 'MEDIUM', '売上推移を継続ウォッチ'),
(3, '設備投資ローン', 50000000.00, 'ACTIVE', 'HIGH', '大型投資。返済原資の確認が必要'),
(4, '輸入信用状', 8000000.00, 'CLOSED', 'LOW', '完済済み'),
(4, '短期融資', 6000000.00, 'DELINQUENT', 'HIGH', '延滞 1 ヶ月目。与信限度見直し検討');
