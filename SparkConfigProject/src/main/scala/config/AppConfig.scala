import pureconfig.ConfigReader
//import pureconfig.generic.auto._

final case class AppConfig(
                            master: String,
                            appName: String,
                            inputPath: String,
                            outputPath: String
                          )
