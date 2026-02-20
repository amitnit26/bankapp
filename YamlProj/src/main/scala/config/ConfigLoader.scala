package config

import pureconfig._
import pureconfig.generic.auto._  // ✅ this will now resolve
import pureconfig.module.yaml._

object ConfigLoader {
  def loadConfig(): AppConfig = {
    ConfigSource.resources("application.yaml").loadOrThrow[AppConfig]
  }
}
