package config

case class SparkConfig(master: String, appName: String)
case class DatabaseConfig(name: String, table: String)
case class AppConfig(spark: SparkConfig, database: DatabaseConfig)
