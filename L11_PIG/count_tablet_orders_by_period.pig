orders = LOAD '/dualcore/orders' USING PigStorage('\t') AS (order_id:int, cust_id:int, order_dtm:chararray);
order_details = LOAD '/dualcore/order_details' USING PigStorage('\t') AS (order_id:int, prod_id:int);

filtered_orders = FILTER orders BY order_dtm MATCHES '^2013-0[2345].*';
tablet_details = FILTER order_details BY prod_id == 1274348;

joined_data = JOIN filtered_orders BY order_id, tablet_details BY order_id;

tablet_orders_by_month = FOREACH joined_data GENERATE SUBSTRING(filtered_orders::order_dtm, 0, 7) AS month;

grouped_tablet_orders = GROUP tablet_orders_by_month BY month;

tablet_counts = FOREACH grouped_tablet_orders GENERATE group AS month, COUNT(tablet_orders_by_month) AS total_tablet_orders;

DUMP tablet_counts;