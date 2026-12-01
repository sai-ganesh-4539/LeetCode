# Write your MySQL query statement below
select a.product_id, round(
    case 
        when sum(b.units) = 0 or sum(b.units) is null then 0
        else sum(a.price * b.units) / sum(b.units)
    end,
    2
) as average_price
from prices a left join unitssold b on a.product_id = b.product_id and b.purchase_date between a.start_date and a.end_date group by a.product_id;