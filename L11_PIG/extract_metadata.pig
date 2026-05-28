data = LOAD 'call_list.txt' AS (file_path:chararray);

streamed_data = STREAM data THROUGH `python readtags.py` AS (file_path:chararray, category:chararray, agent_id:chararray, cust_id:chararray, timestamp:chararray);

filtered_calls = FILTER streamed_data BY SUBSTRING(timestamp, 0, 7) == '$MONTH';

grouped_calls = GROUP filtered_calls BY category;

call_counts = FOREACH grouped_calls GENERATE group AS category, COUNT(filtered_calls) AS total_calls;

sorted_calls = ORDER call_counts BY total_calls DESC;
top_three = LIMIT sorted_calls 3;

DUMP top_three;