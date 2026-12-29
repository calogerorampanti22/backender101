SELECT EXISTS (
    SELECT 1
    FROM customers
    WHERE tax_id = :tax_id
)