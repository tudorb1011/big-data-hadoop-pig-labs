data = LOAD '/dualcore/ad_data2.txt' USING PigStorage(',') AS (campaign_id:chararray, date:chararray, time:chararray, display_site:chararray, placement:chararray, was_clicked:int, cpc:int, keyword:chararray);

distinct_data = DISTINCT data;

reordered_data = FOREACH distinct_data GENERATE campaign_id, REPLACE(date, '-', '/') AS date, time, TRIM(UPPER(keyword)) AS keyword, display_site, placement, was_clicked, cpc;

STORE reordered_data INTO '/dualcore/ad_data2' USING PigStorage('\t');