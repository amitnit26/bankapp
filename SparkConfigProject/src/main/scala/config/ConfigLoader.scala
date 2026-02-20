import pureconfig._
import pureconfig.module.yaml._


object ConfigLoader {
  def loadConfig(): AppConfig = {
    // Correct way to load YAML from resources in PureConfig 0.17.5+
    val config = YamlConfigSource.
}
