orders = LOAD '/dualcore/orders' USING PigStorage('\t') AS (order_id:int, cust_id:int, order_dtm:chararray);

filtered_orders = FILTER orders BY order_dtm MATCHES '^2013-0[2345].*';

orders_by_month = FOREACH filtered_orders GENERATE SUBSTRING(order_dtm, 0, 7) AS month;

grouped_orders = GROUP orders_by_month BY month;

order_counts = FOREACH grouped_orders GENERATE group AS month, COUNT(orders_by_month) AS total_orders;

DUMP order_counts;