-- SELECT table_name
-- FROM information_schema.tables
-- WHERE table_schema = 'public'
-- ORDER BY table_name;

-- SELECT * FROM customers;
-- SELECT * FROM accounts;
-- SELECT * FROM account_transactions;

-- SELECT
--     table_name,
--     column_name,
--     data_type,
--     is_nullable
-- FROM information_schema.columns
-- WHERE table_schema = 'public'
--   AND table_name IN ('customers', 'accounts', 'account_transactions')
-- ORDER BY table_name, ordinal_position;