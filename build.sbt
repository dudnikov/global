import ru.bitec.app.gtk.sbt.CommonSetting
import sbt.Keys._


name := "TrainingProject"
version := "1.0.0"

lazy val application = project.
  in(file(".")).aggregateGsfModules().
  settings(CommonSetting.setting: _*)
