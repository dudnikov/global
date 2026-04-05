import ru.bitec.app.gtk.sbt.CommonSetting

lazy val demo = (project in file(".")).
  dependsOnGsfModules(
	"gtkjpa", "gtk", "btk" , "bs", "bts",
	"bwf", "cur", "msr", "rgn",
	"rpt", "tax"  
  ).
  settings(CommonSetting.setting: _*)
