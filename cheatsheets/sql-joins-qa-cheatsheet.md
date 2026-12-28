# SQL Joins & QA Validation Cheat Sheet

```sql
-- 1. Orphan parent rows (orders missing payments!)
SELECT o.order_id, o.customer
FROM orders o
LEFT JOIN payments p ON o.order_id = p.order_id
WHERE p.order_id IS NULL;

-- 2. Duplicate rows check
SELECT email, COUNT(*) AS cnt
FROM users
GROUP BY email
HAVING COUNT(*) > 1;

-- 3. Nth highest value (ties handled cleanly)
SELECT * FROM (
  SELECT id, amount, DENSE_RANK() OVER (ORDER BY amount DESC) AS rnk
  FROM orders
) t WHERE rnk = 2;

-- 4. Compare expected vs actual (anti-mismatch)
SELECT * FROM expected_rows
EXCEPT
SELECT * FROM actual_rows;
```

Practice live (zero signup, 100% browser SQLite WASM): [sdetdojo.in/sql-sandbox.html](https://sdetdojo.in/sql-sandbox.html)
