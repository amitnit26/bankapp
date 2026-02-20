object Main extends App {
  val config = ConfigLoader.loadConfig()
  println(s"App Name: ${config.appName}")
  println(s"Master: ${config.master}")
  println(s"Input Path: ${config.inputPath}")
  println(s"Output Path: ${config.outputPath}")
}
