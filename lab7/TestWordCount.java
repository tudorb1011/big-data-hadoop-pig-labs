package stubs;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mrunit.mapreduce.MapDriver;
import org.apache.hadoop.mrunit.mapreduce.MapReduceDriver;
import org.apache.hadoop.mrunit.mapreduce.ReduceDriver;
import org.junit.Before;
import org.junit.Test;

public class TestWordCount {

    MapDriver<LongWritable, Text, Text, IntWritable>                         mapDriver;
    ReduceDriver<Text, IntWritable, Text, IntWritable>                       reduceDriver;
    MapReduceDriver<LongWritable, Text, Text, IntWritable, Text, IntWritable> mapReduceDriver;

    @Before
    public void setUp() {
        WordMapper  mapper  = new WordMapper();
        SumReducer  reducer = new SumReducer();

        mapDriver       = MapDriver.newMapDriver(mapper);
        reduceDriver    = ReduceDriver.newReduceDriver(reducer);
        mapReduceDriver = MapReduceDriver.newMapReduceDriver(mapper, reducer);
    }

    @Test
    public void testMapper() throws IOException {
        mapDriver
            .withInput(new LongWritable(0), new Text("the cat sat on the mat"))
            .withOutput(new Text("the"), new IntWritable(1))
            .withOutput(new Text("cat"), new IntWritable(1))
            .withOutput(new Text("sat"), new IntWritable(1))
            .withOutput(new Text("on"),  new IntWritable(1))
            .withOutput(new Text("the"), new IntWritable(1))
            .withOutput(new Text("mat"), new IntWritable(1))
            .runTest();
    }

    @Test
    public void testReducer() throws IOException {
        List<IntWritable> values = Arrays.asList(
                new IntWritable(1),
                new IntWritable(1)
        );

        reduceDriver
            .withInput(new Text("the"), values)
            .withOutput(new Text("the"), new IntWritable(2))
            .runTest();
    }

    @Test
    public void testMapReduce() throws IOException {
        mapReduceDriver
            .withInput(new LongWritable(0), new Text("the cat sat on the mat"))
            .withOutput(new Text("cat"), new IntWritable(1))
            .withOutput(new Text("mat"), new IntWritable(1))
            .withOutput(new Text("on"),  new IntWritable(1))
            .withOutput(new Text("sat"), new IntWritable(1))
            .withOutput(new Text("the"), new IntWritable(2))
            .runTest();
    }
}
