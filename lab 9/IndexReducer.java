package stubs;

import java.io.IOException;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

public class IndexReducer extends Reducer<Text, Text, Text, Text> {

    @Override
    public void reduce(Text key, Iterable<Text> values, Context context) throws IOException, InterruptedException {
        StringBuffer buff = new StringBuffer();
        for(Text val : values) {
            buff.append(val);
            buff.append(";");
        }
        context.write(key, new Text(buff.toString()));
    }
}