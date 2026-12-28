SELECT transaction_type,COUNT(*) AS transaction_count,SUM(amount) AS total_amount
FROM account_transactions
GROUP BY transaction_type
ORDER BY transaction_type;