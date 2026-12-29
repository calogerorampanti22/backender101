SELECT *
FROM transactions
WHERE account_id = :account_id
ORDER BY performed_at DESC
LIMIT 5