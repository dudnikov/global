//logLevel := Level.Warn
{
  import java.nio.file.Paths
  var sbt_plugin_location = Seq(
    "build/sbt-plugin/sbt-plugin-link-SNAPSHOT.jar",
	"build/sbt-plugin/sbt-plugin-SNAPSHOT.jar"
  ).map(
    Paths.get("").resolve(_)
  ).find(_.toFile.exists()).map(
    _.toUri.toString
  ).getOrElse{
    throw new RuntimeException("Can not find sbt-plugin")
  }

  addSbtPlugin(
	"sbt-plugin" % "sbt-plugin" % "SNAPSHOT" from sbt_plugin_location
  )
}

libraryDependencies ++= Seq(
  "com.fasterxml.jackson.module" %% "jackson-module-scala" % "2.12.7",
  "com.fasterxml.jackson.dataformat" % "jackson-dataformat-yaml" % "2.12.7"
)