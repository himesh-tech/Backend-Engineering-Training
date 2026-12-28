-- INSERT INTO customers (first_name, last_name, email, phone)
-- VALUES
-- ('Himesh', 'Reddy', 'himesh@example.com', '9876543210'),
-- ('Rahul', 'Sharma', 'rahul@example.com', '9876543211'),
-- ('Arjun', 'Kumar', 'arjun@example.com', '9876543212'),
-- ('Priya', 'Verma', 'priya@example.com', '9876543213');

-- INSERT INTO accounts
-- (customer_id, account_number, account_type)
-- VALUES
-- (1, 'ACC1001', 'SAVINGS'),
-- (1, 'ACC1002', 'CURRENT'),
-- (2, 'ACC1003', 'SAVINGS'),
-- (3, 'ACC1004', 'CURRENT');

-- INSERT INTO account_transactions
-- (account_id, transaction_type, amount)
-- VALUES
-- (1, 'CREDIT', 10000),
-- (1, 'DEBIT', 2000),
-- (1, 'CREDIT', 5000),
-- (2, 'CREDIT', 15000),
-- (3, 'CREDIT', 8000),
-- (3, 'DEBIT', 1000),
-- (4, 'CREDIT', 20000);


-- SELECT * FROM accounts;
-- SELECT * FROM account_transactions;

-- SELECT COUNT(*) AS total_customers
-- FROM customers;

-- SELECT COUNT(*) AS total_accounts
-- FROM accounts;

-- SELECT COUNT(*) AS total_transactions
-- FROM account_transactions;

-- SELECT COUNT(*) AS total_customers FROM customers;

-- SELECT COUNT(*) AS total_accounts FROM accounts;

-- SELECT COUNT(*) AS total_transactions FROM account_transactions;

SELECT SUM(amount) AS total_transaction_amount
FROM account_transactions;