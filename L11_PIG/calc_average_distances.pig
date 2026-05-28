DEFINE DIST datafu.pig.geo.HaversineDistInMiles();

customers = LOAD '/dualcore/distribution/cust_locations.tsv' USING PigStorage('\t') AS (zip:chararray, lat:double, lon:double);
warehouses = LOAD '/dualcore/distribution/warehouses.tsv' USING PigStorage('\t') AS (zip:chararray, lat:double, lon:double);

crossed_data = CROSS customers, warehouses;

distances = FOREACH crossed_data GENERATE customers::zip AS cust_zip, warehouses::zip AS wh_zip, DIST(customers::lat, customers::lon, warehouses::lat, warehouses::lon) AS miles;

grouped_by_wh = GROUP distances BY wh_zip;

avg_distances = FOREACH grouped_by_wh GENERATE group AS wh_zip, AVG(distances.miles) AS avg_miles;

sorted_avg = ORDER avg_distances BY avg_miles ASC;

DUMP sorted_avg;