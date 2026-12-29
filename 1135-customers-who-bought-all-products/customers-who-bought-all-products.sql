# Write your MySQL query statement below

with tab as (
    select customer_id , count(distinct product_key) as cnt
    from Customer
    group by customer_id
)

select t.customer_id 
from tab t
where t.cnt = (
    select count(product_key)
    from Product
);