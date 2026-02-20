package config

import pureconfig._


case class AppConfig(
                      master: String,
                      appName: String,
                      inputPath: String,
                      outputPath: String
                    )
