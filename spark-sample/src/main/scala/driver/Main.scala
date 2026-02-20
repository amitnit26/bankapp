package config

import org.yaml.snakeyaml.Yaml
import scala.collection.JavaConverters._

import java.io.InputStream

object ConfigLoader2 {

  def loadConfig(): AppConfig = {
    val inputStream: InputStream =
      getClass.getClassLoader.getResourceAsStream("application.yaml")

    if (inputStream == null)
      throw new RuntimeException("application.yaml not found in resources")

    val yaml = new Yaml()
    val data = yaml.loadAs(inputStream, classOf[java.util.Map[String, Object]])

    // Convert Java Map → Scala Map
    val m = data.asScala

  val sparkMap = m("spark").asInstanceOf[java.util.Map[String, Object]].asScala
    val dbMap = m("database").asInstanceOf[java.util.Map[String, Object]].asScala


    // Manually map YAML → case class
    val sparkConfig = SparkConfig(
      master = sparkMap("master").toString,
      appName = sparkMap("appName").toString
    )

    val dbConfig = DatabaseConfig(
      name = dbMap("name").toString,
      table = dbMap("table").toString
    )

    AppConfig(sparkConfig, dbConfig)
  }

  def main(args: Array[String]): Unit = {
    val conf = loadConfig()
    println(s"Spark Master: ${conf.spark.master}")
    println(s"App Name: ${conf.spark.appName}")
    println(s"DB Name: ${conf.database.name}")
    println(s"DB Table: ${conf.database.table}")
  }
}
