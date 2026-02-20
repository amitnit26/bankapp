package processor

import org.apache.spark.sql.{SparkSession, DataFrame}
import config.AppConfig
import org.apache.spark.sql.functions._
import org.apache.spark.sql.types._

class Processor(spark: SparkSession, config: AppConfig) {

  def run(): Unit = {
    println(s"\n--- Starting Spark Processing Job: ${config.spark.appName} ---")

    // 1. Read Input Data
    val inputPath = config.paths.input
    println(s"Reading data from: $inputPath")

    // Create a dummy DataFrame since a file won't exist in the temp path
    val data = Seq(
      ("A", 100, 5),
      ("B", 200, 10),
      ("A", 150, 8),
      ("C", 300, 1)
    )
    val inputDf = spark.createDataFrame(data).toDF("category", "revenue", "count")

    // 2. Transformation Logic (Example: Group by category and sum revenue)
    val processedDf = inputDf
      .withColumn("cost", col("revenue") * 0.5) // Simple transformation
      .groupBy("category")
      .agg(
        sum("revenue").alias("total_revenue"),
        sum("count").alias("total_count"),
        sum("cost").alias("total_cost")
      )
      .orderBy(desc("total_revenue"))

    println("\n--- Processed Data Schema ---")
    processedDf.printSchema()

    println("\n--- Processed Data Sample ---")
    processedDf.show(5, truncate = false)

    // 3. Write Output Data
    val outputPath = config.paths.outputPath
    println(s"\nWriting data to: $outputPath")

    // Note: Writing to /tmp/spark_output, which requires cleaning up between runs
    processedDf.write
      .mode("overwrite")
      .format("csv")
      .option("header", "true")
      .save(outputPath)

    println("--- Job Finished Successfully ---")
  }
}