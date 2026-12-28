-- SELECT COUNT(*) AS total_customers
-- FROM customers;

-- SELECT SUM(amount) AS total_transaction_amount
-- FROM account_transactions;

-- SELECT AVG(amount) AS average_transaction
-- FROM account_transactions;

-- SELECT MAX(amount) AS highest_transaction,MIN(amount) AS lowest_transaction
-- FROM account_transactions;

-- SELECT account_id,COUNT(*) AS total_transactions,SUM(amount) AS total_amount
-- FROM account_transactions
-- GROUP BY account_id
-- ORDER BY account_id;

-- SELECT transaction_type,COUNT(*) AS transaction_count,SUM(amount) AS total_amount
-- FROM account_transactions
-- GROUP BY transaction_type;

-- SELECT COUNT(*) AS total_transactions
-- FROM account_transactions;

-- SELECT *FROM account_transactions
-- ORDER BY transaction_id;

-- SELECT
--     account_id,
--     transaction_type,
--     amount,
--     COUNT(*) AS occurrences
-- FROM account_transactions
-- GROUP BY account_id, transaction_type, amount
-- HAVING COUNT(*) > 1;


-- SELECT
--     account_id,
--     transaction_type,
--     amount,
--     COUNT(*) AS occurrences
-- FROM account_transactions
-- GROUP BY account_id, transaction_type, amount
-- ORDER BY account_id;

-- DELETE FROM account_transactions;