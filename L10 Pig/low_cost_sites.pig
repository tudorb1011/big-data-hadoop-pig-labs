data = LOAD '/dualcore/ad_data*' USING PigStorage('\t') AS (campaign_id:chararray, date:chararray, time:chararray, keyword:chararray, display_site:chararray, placement:chararray, was_clicked:int, cpc:int);

clicked_data = FILTER data BY was_clicked == 1;

grouped_by_site = GROUP clicked_data BY display_site;

site_costs = FOREACH grouped_by_site GENERATE group AS display_site, SUM(clicked_data.cpc) AS total_cost;

sorted_costs = ORDER site_costs BY total_cost ASC;

top_three = LIMIT sorted_costs 3;

DUMP top_three;