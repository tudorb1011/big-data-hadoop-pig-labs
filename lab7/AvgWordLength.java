package stubs;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.DoubleWritable;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class AvgWordLength {

    public static void main(String[] args) throws Exception {

        if (args.length != 2) {
            System.err.println("Usage: AvgWordLength <inputDir> <outputDir>");
            System.exit(-1);
        }

        Configuration conf = new Configuration();
        Job job = Job.getInstance(conf, "Average Word Length");

        // Tell Hadoop which JAR to ship to the cluster
        job.setJarByClass(AvgWordLength.class);

        // Set the Mapper and Reducer classes
        job.setMapperClass(LetterMapper.class);
        job.setReducerClass(AverageReducer.class);

        // Mapper output types (intermediate key/value)
        job.setMapOutputKeyClass(Text.class);
        job.setMapOutputValueClass(IntWritable.class);

        // Final output types
        job.setOutputKeyClass(Text.class);
        job.setOutputValueClass(DoubleWritable.class);

        // Input / output paths come from command-line arguments
        FileInputFormat.addInputPath(job, new Path(args[0]));
        FileOutputFormat.setOutputPath(job, new Path(args[1]));

        // Block until the job finishes; exit with the appropriate code
        System.exit(job.waitForCompletion(true) ? 0 : 1);
    }
}
