package processor

import config.AppConfig

object DataProcessor {
  def process(config: AppConfig): Unit = {
    println(s"Processing data with config: $config")
    println(s"Reading from: ${config.inputPath}")
    println(s"Writing to: ${config.outputPath}")
    // Add your processing logic here
  }
}
