orders = LOAD '/dualcore/orders' USING PigStorage('\t') AS (order_id:int, cust_id:int, order_dtm:chararray);
order_details = LOAD '/dualcore/order_details' USING PigStorage('\t') AS (order_id:int, prod_id:int);
products = LOAD '/dualcore/products' USING PigStorage('\t') AS (prod_id:int, brand:chararray, name:chararray, price:int, cost:int, shipping_wt:int);

orders_2012 = FILTER orders BY order_dtm MATCHES '^2012.*';

grouped_by_cust = GROUP orders_2012 BY cust_id;
cust_order_counts = FOREACH grouped_by_cust GENERATE group AS cust_id, COUNT(orders_2012) AS total_orders;
eligible_custs = FILTER cust_order_counts BY total_orders >= 5;

eligible_orders = JOIN eligible_custs BY cust_id, orders_2012 BY cust_id;
eligible_order_details = JOIN eligible_orders BY orders_2012::order_id, order_details BY order_id;
eligible_sales = JOIN eligible_order_details BY order_details::prod_id, products BY prod_id;

grouped_sales = GROUP eligible_sales BY eligible_custs::cust_id;
cust_total_sales = FOREACH grouped_sales GENERATE group AS cust_id, SUM(eligible_sales.products::price) AS total_sales;

SPLIT cust_total_sales INTO 
    platinum IF total_sales >= 10000,
    gold IF total_sales >= 5000 AND total_sales < 10000,
    silver IF total_sales >= 2500 AND total_sales < 5000;

STORE platinum INTO '/dualcore/loyalty/platinum' USING PigStorage('\t');
STORE gold INTO '/dualcore/loyalty/gold' USING PigStorage('\t');
STORE silver INTO '/dualcore/loyalty/silver' USING PigStorage('\t');