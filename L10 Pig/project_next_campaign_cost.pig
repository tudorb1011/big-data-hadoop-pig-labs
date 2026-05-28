data = LOAD '/dualcore/ad_data*' USING PigStorage('\t') AS (campaign_id:chararray, date:chararray, time:chararray, keyword:chararray, display_site:chararray, placement:chararray, was_clicked:int, cpc:int);

grouped_data = GROUP data ALL;

max_cpc = FOREACH grouped_data GENERATE MAX(data.cpc) AS max_cost;

projected_cost = FOREACH max_cpc GENERATE max_cost * 50000 AS expected_budget;

DUMP projected_cost;