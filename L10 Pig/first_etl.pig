data = LOAD '/dualcore/ad_data1.txt' AS (keyword:chararray, campaign_id:chararray, date:chararray, time:chararray, display_site:chararray, was_clicked:int, cpc:int, country:chararray, placement:chararray);

filtered_data = FILTER data BY country == 'USA';

reordered_data = FOREACH filtered_data GENERATE campaign_id, date, time, TRIM(UPPER(keyword)) AS keyword, display_site, placement, was_clicked, cpc;

STORE reordered_data INTO '/dualcore/ad_data1' USING PigStorage('\t');