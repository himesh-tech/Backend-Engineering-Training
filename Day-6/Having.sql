-- SELECT account_id,SUM(amount) AS total_amount
-- FROM account_transactions
-- GROUP BY account_id
-- HAVING SUM(amount) > 10000;

-- SELECT account_id,SUM(amount) AS total_credit
-- FROM account_transactions
-- WHERE transaction_type = 'CREDIT'
-- GROUP BY account_id
-- HAVING SUM(amount) > 10000;

SELECT customer_id,COUNT(*) AS total_accounts
FROM accounts
GROUP BY customer_id
HAVING COUNT(*) > 1;