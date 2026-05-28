package stubs;

import java.io.IOException;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class LogMonthMapper extends Mapper<LongWritable, Text, Text, Text> {
    @Override
    public void map (LongWritable key, Text value, Context context) throws IOException, InterruptedException {
        String line = value.toString();
        String IP = line.substring(0, line.indexOf(" ")).trim();
        String dateHour = line.substring(line.indexOf("["), line.indexOf("]")).trim();
        String[] params = dateHour.split("/");
        if (params.length > 1){
            String month = params[1];
            context.write(new Text(IP), new Text(month));
        }
    }
}