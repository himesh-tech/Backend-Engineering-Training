-- SELECT
--     c.first_name,
--     c.last_name,
--     a.account_number,
--     a.account_type
-- FROM customers c
-- INNER JOIN accounts a
--     ON c.customer_id = a.customer_id;

-- SELECT
--     c.first_name,
--     a.account_number,
--     t.transaction_type,
--     t.amount
-- FROM customers c
-- JOIN accounts a
--     ON c.customer_id = a.customer_id
-- JOIN account_transactions t
--     ON a.account_id = t.account_id;


SELECT
    a.account_number,
    a.account_type,
    SUM(
        CASE
            WHEN t.transaction_type = 'CREDIT'
                THEN t.amount
            WHEN t.transaction_type = 'DEBIT'
                THEN -t.amount
            ELSE 0
        END
    ) AS balance
FROM accounts a
JOIN account_transactions t
    ON a.account_id = t.account_id
GROUP BY
    a.account_id,
    a.account_number,
    a.account_type
ORDER BY a.account_id;