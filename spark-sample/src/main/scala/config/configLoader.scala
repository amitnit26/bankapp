package config

import pureconfig._
import pureconfig.generic.auto._
import pureconfig.module.yaml._
import org.yaml.snakeyaml.Yaml
import org.yaml.snakeyaml.constructor.Constructor
import java.io.InputStream



object ConfigLoader {
  def loadConfig(): AppConfig = {

    val inputStream: InputStream =
      getClass.getClassLoader.getResourceAsStream("application.yaml")

    if (inputStream == null)
      throw new RuntimeException("application.yaml not found in resources")

    val yaml = new Yaml(new Constructor(classOf[AppConfig]))
    val config = yaml.load(inputStream).asInstanceOf[AppConfig]

    config
  }
}
