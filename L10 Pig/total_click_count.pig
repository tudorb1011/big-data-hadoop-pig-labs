data = LOAD '/dualcore/ad_data*' USING PigStorage('\t') AS (campaign_id:chararray, date:chararray, time:chararray, keyword:chararray, display_site:chararray, placement:chararray, was_clicked:int, cpc:int);

clicked_data = FILTER data BY was_clicked == 1;

grouped_data = GROUP clicked_data ALL;

total_clicks = FOREACH grouped_data GENERATE COUNT(clicked_data.was_clicked) AS clicks;

DUMP total_clicks;