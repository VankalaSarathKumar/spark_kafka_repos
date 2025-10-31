package Assessment2_exercise.sparkcore;
import java.util.List;

import org.apache.spark.SparkConf;
import org.apache.spark.api.java.JavaRDD;
import org.apache.spark.api.java.JavaSparkContext;

public class RDDCreationTest2 {
	public static void main(String[] args) {
		 SparkConf conf=new SparkConf();
         
         conf.setMaster("local[*]");
         conf.setAppName("rdd-creation-app");
         
         JavaSparkContext sc=new JavaSparkContext(conf);
         sc.setLogLevel("WARN");
         JavaRDD<String> rdd1=sc.textFile("c:/test_directory/*.txt");
         
         List<String> list= rdd1.collect();
         list.forEach(s->System.out.println(s));
		
		
	}

}
