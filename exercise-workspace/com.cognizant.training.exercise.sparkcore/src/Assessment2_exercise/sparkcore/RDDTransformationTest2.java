package Assessment2_exercise.sparkcore;
import java.util.List;

import org.apache.spark.SparkConf;
import org.apache.spark.api.java.JavaRDD;
import org.apache.spark.api.java.JavaSparkContext;

public class RDDTransformationTest2 {
	public static void main(String[] args) {
		SparkConf conf=new SparkConf();
	    
	    conf.setMaster("local[*]");
	    conf.setAppName("rdd-transformation-app");
	    JavaSparkContext sc=new JavaSparkContext(conf);
	    sc.setLogLevel("WARN");
	    JavaRDD<String> rdd1=sc.textFile("c:/test_directory/*.txt");
	    
	   // List<String> list= rdd1.filter(x->x.endsWith("test"))
	    JavaRDD<String> rdd2=rdd1.filter(line->line.trim().toLowerCase().endsWith("test"));
	    JavaRDD<String> rdd3=rdd2.map(line -> { 
	    	String trimLine=line.trim();
	    	if(trimLine.isEmpty()) {
	    		return "";
	    	}
	    	return trimLine.split("\\s+")[0];
	    });
	    JavaRDD<String> rdd4=rdd3.map(word->word.toUpperCase());
	    rdd4.coalesce(2).saveAsTextFile("c:/test_directory/test-out-3");
	    
	    		
	    		//.map(x->x.toUpperCase()).collect();
        //list.forEach(s->System.out.println(s));
        
        
	    
	}
	
    
   

}
