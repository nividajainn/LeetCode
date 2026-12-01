# Write your MySQL query statement below
Select product_name, year, price from Sales s left join Product p
on s.product_id = p.product_id;


# Take every row from Sales, and find the matching row in Product where the product_id is the same.
# SELECT product_name, year, price, So we don't display product_id, sale_id, or quantity.