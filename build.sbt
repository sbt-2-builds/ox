lazy val commonSettings = Seq(
  organization := "com.softwaremill.ox",
  scalaVersion := "3.3.7",
  Test / scalacOptions += "-Wconf:msg=unused value of type org.scalatest.Assertion:s",
  Test / scalacOptions += "-Wconf:msg=unused value of type org.scalatest.compatible.Assertion:s",
)


val scalaTest = "org.scalatest" %% "scalatest" % "3.2.19" % Test
val slf4j = "org.slf4j" % "slf4j-api" % "2.0.17"
val logback = "ch.qos.logback" % "logback-classic" % "1.5.20"

lazy val core: Project = (project in file("core"))
  .settings(commonSettings)
  .settings(
    name := "core",
    exportJars := false,
    libraryDependencies ++= Seq(
      "com.softwaremill.jox" % "channels" % "1.0.1",
      scalaTest,
      "org.apache.pekko" %% "pekko-stream" % "1.2.0" % Test,
      "org.reactivestreams" % "reactive-streams-tck-flow" % "1.0.4" % Test
    ),
    Test / fork := true
  )
