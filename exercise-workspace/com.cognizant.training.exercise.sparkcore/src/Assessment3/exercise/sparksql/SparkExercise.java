package Assessment3.exercise.sparksql;

import org.apache.spark.sql.*;
import org.apache.spark.sql.types.*;
import static org.apache.spark.sql.functions.*;
public class SparkExercise {
        public static void main(String[] args) {
        SparkSession spark=SparkSession.builder().appName("data-set-test-app")
                                                .master("local[*]").getOrCreate();
        spark.sparkContext().setLogLevel("WARN");
        Dataset<Row> empdataset=spark.read().option("header",true).option("inferSchema",true)
                        .csv("c:/test/emp.csv");
        
        Dataset<Row> deptdataset=spark.read().option("header",true).option("inferSchema",true)
                .json("c:/test/dept.json");
        Dataset<Row> inner=empdataset.join(deptdataset,empdataset.col("deptCode").equalTo(deptdataset.col("code")),"inner");
        inner.show();
        Dataset<Row> leftable=empdataset.join(deptdataset,empdataset.col("deptCode").
                        equalTo(deptdataset.col("code")),"leftouter");
        leftable.show();
        Dataset<Row> righttable=empdataset.join(deptdataset,empdataset.col("deptCode")
                        .equalTo(deptdataset.col("code")),"rightouter");
        righttable.show();
        Dataset<Row> cemp=inner.groupBy("deptName").count()
                        .orderBy(col("count").desc());
            cemp.show();
         Dataset<Row> adminDf = inner.filter(col("deptName").equalTo("Admin"));
         adminDf.show();
         adminDf.write().format("jdbc").
                 option("url","jdbc:mysql://localhost:3306/trainingdb").
                 option("dbtable","admin").option("user","root").
                 option("password","Password@1")
                 .mode(SaveMode.Overwrite).save();
         
         Dataset<Row>financeEmp=inner.filter(col("deptName").equalTo("Finance"));
         financeEmp.write().option("header","true").csv("c:/finance");
         Dataset<Row> systemsEmp=inner.filter(col("deptName").equalTo("Systems"));
         systemsEmp.write().parquet("c:/systems");
         
}
 
}
