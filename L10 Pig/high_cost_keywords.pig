data = LOAD '/dualcore/ad_data*' USING PigStorage('\t') AS (campaign_id:chararray, date:chararray, time:chararray, keyword:chararray, display_site:chararray, placement:chararray, was_clicked:int, cpc:int);

clicked_data = FILTER data BY was_clicked == 1;

grouped_by_keyword = GROUP clicked_data BY keyword;

keyword_costs = FOREACH grouped_by_keyword GENERATE group AS keyword, SUM(clicked_data.cpc) AS total_cost;

sorted_costs = ORDER keyword_costs BY total_cost DESC;

top_five = LIMIT sorted_costs 5;

DUMP top_five;