orders = LOAD '/dualcore/orders' USING PigStorage('\t') AS (order_id:int, cust_id:int, order_dtm:chararray);
order_details = LOAD '/dualcore/order_details' USING PigStorage('\t') AS (order_id:int, prod_id:int);

may_orders = FILTER orders BY order_dtm MATCHES '^2013-05.*';
tablet_details = FILTER order_details BY prod_id == 1274348;

tablet_orders = JOIN may_orders BY order_id, tablet_details BY order_id;
tablet_order_ids = FOREACH tablet_orders GENERATE may_orders::order_id AS order_id;

all_items_in_tablet_orders = JOIN tablet_order_ids BY order_id, order_details BY order_id;

grouped_by_order = GROUP all_items_in_tablet_orders BY tablet_order_ids::order_id;
products_per_order = FOREACH grouped_by_order GENERATE COUNT(all_items_in_tablet_orders) AS num_products;

group_all = GROUP products_per_order ALL;
avg_order_size = FOREACH group_all GENERATE AVG(products_per_order.num_products);

DUMP avg_order_size;