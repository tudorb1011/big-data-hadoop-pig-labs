data = LOAD '/dualcore/ad_data*' USING PigStorage('\t') AS (campaign_id:chararray, date:chararray, time:chararray, keyword:chararray, display_site:chararray, placement:chararray, was_clicked:int, cpc:int);

grouped_by_site = GROUP data BY display_site;

ctr_by_site = FOREACH grouped_by_site {
    clicked = FILTER data BY was_clicked == 1;
    total_clicks = COUNT(clicked);
    total_ads = COUNT(data);
    GENERATE group AS display_site, (double)total_clicks / total_ads AS ctr;
};

sorted_ctr = ORDER ctr_by_site BY ctr ASC;

bottom_three = LIMIT sorted_ctr 3;

DUMP bottom_three;