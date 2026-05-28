package stubs;

import java.io.IOException;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

/**
 * LetterMapper — Lecture 3, Lab: Writing a MapReduce Java Program
 *
 * For every word in the input line, emits:
 *   key   = first character of the word  (Text)
 *   value = length of the word           (IntWritable)
 *
 * Example input line:
 *   "No now is definitely not the time"
 *
 * Emits:
 *   N  2
 *   n  3
 *   i  2
 *   d  10
 *   n  3
 *   t  3
 *   t  4
 */
public class LetterMapper extends Mapper<LongWritable, Text, Text, IntWritable> {

    @Override
    public void map(LongWritable key, Text value, Context context)
            throws IOException, InterruptedException {

        // Split the line on whitespace (handles multiple spaces/tabs)
        String[] words = value.toString().split("\\s+");

        for (String word : words) {
            // Skip empty tokens that can appear when a line starts with whitespace
            if (word.length() > 0) {
                String firstLetter = word.substring(0, 1);
                context.write(new Text(firstLetter), new IntWritable(word.length()));
            }
        }
    }
}
