-- SDET QA Backend Data-Validation Queries
-- Practice all 15 graded challenges offline: https://sdetdojo.in/sql-sandbox.html

-- 1. Detect duplicate emails (missing unique constraint)
SELECT email, COUNT(*) AS cnt
FROM users
WHERE email IS NOT NULL
GROUP BY email
HAVING COUNT(*) > 1;

-- 2. Detect orphan orders missing a payment row (safe anti-join)
SELECT o.id, o.amount
FROM orders o
LEFT JOIN payments p ON o.id = p.order_id
WHERE p.id IS NULL;

-- 3. Double-charge QA audit (payments > 1 per order)
SELECT order_id, COUNT(*) AS charge_count
FROM payments
GROUP BY order_id
HAVING COUNT(*) > 1;

-- 4. Top earner(s) per department including ties (DENSE_RANK)
WITH ranked AS (
  SELECT dept, name, salary,
         DENSE_RANK() OVER (PARTITION BY dept ORDER BY salary DESC) AS rnk
  FROM employees
)
SELECT dept, name, salary FROM ranked WHERE rnk = 1;

-- 5. Suite pass-rate percentage per test suite
SELECT suite,
       ROUND(SUM(CASE WHEN status = 'pass' THEN 1.0 ELSE 0 END) * 100.0 / COUNT(*), 1) AS pass_pct
FROM test_runs
GROUP BY suite
ORDER BY suite ASC;
