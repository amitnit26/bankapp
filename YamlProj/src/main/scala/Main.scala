import config.ConfigLoader
import processor.DataProcessor

object Main extends App {
  val config = ConfigLoader.loadConfig()
  DataProcessor.process(config)
}
