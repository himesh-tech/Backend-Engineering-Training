-- SELECT *FROM account_transactions
-- WHERE amount > (SELECT AVG(amount)FROM account_transactions);

-- SELECT *FROM account_transactions
-- WHERE amount = (SELECT MAX(amount)FROM account_transactions);

-- SELECT *FROM customers
-- WHERE customer_id IN (SELECT customer_id FROM accounts);

-- SELECT *FROM customers
-- WHERE customer_id NOT IN (SELECT customer_id FROM accounts);

SELECT*FROM account_transactions
WHERE amount > (SELECT AVG(amount)FROM account_transactions WHERE transaction_type = 'CREDIT');