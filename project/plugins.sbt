// the typesafe repository
resolvers ++= Seq(
    "Typesafe repository" at "https://repo.typesafe.com/typesafe/releases/",
    "Typesafe-Maven repository" at "https://repo.typesafe.com/typesafe/maven-releases/",
    // querydsl plugin, served by GitHub Pages
    "pedrozc90" at "https://pedrozc90.github.io/play-querydsl/"
)

// the play plugin
addSbtPlugin("com.typesafe.play" % "sbt-plugin" % "2.3.9")

// querydsl
addSbtPlugin("com.pedrozc90.play" % "play-querydsl" % "1.0.0")

// dependency graph plugin
addSbtPlugin("net.virtual-void" % "sbt-dependency-graph" % "0.10.0-RC1")
