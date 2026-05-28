package stubs;

import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class ProcessLogs {
    public static void main(String[] args) throws Exception {
        if (args.length != 2) {
            System.exit(-1);
        }
        Job job = new Job();
        job.setJarByClass(ProcessLogs.class);
        job.setJobName("Process Logs");

        FileInputFormat.setInputPaths(job, new Path(args[0]));
        FileOutputFormat.setOutputPath(job, new Path(args[1]));

        job.setMapperClass(LogMonthMapper.class);
        job.setReducerClass(CountReducer.class);
        job.setPartitionerClass(MonthPartitioner.class);
        job.setNumReduceTasks(12);

        job.setMapOutputKeyClass(Text.class);
        job.setMapOutputValueClass(Text.class);
        job.setOutputKeyClass(Text.class);
        job.setOutputValueClass(IntWritable.class);

        System.exit(job.waitForCompletion(true) ? 0 : 1);
    }
}