package stubs;

import java.io.IOException;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class IndexMapper extends Mapper<LongWritable, Text, Text, Text> {

    @Override
    public void map(LongWritable key, Text value, Context context) throws IOException, InterruptedException {
        org.apache.hadoop.mapreduce.lib.input.FileSplit fileSplit = (org.apache.hadoop.mapreduce.lib.input.FileSplit) context.getInputSplit();
        String fileName = fileSplit.getPath().getName();

        String line = value.toString();
        String location = fileName + "@" + key.toString();
        Text val = new Text(location);

        for(String word : line.split("\\W+")) {
            if (word.length() > 0) {
                context.write(new Text(word), val);
            }
        }
    }
}