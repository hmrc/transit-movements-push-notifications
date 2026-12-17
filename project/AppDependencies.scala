import sbt._

object AppDependencies {

  private val bootstrapPlayVersion = "10.10.0"
  private val catsVersion          = "2.13.0"
  private val mongoPlay            = "2.14.0"
  private val pekkoVersion         = "2.0.0"

  val compile = Seq(
    "uk.gov.hmrc"       %% "bootstrap-backend-play-30"    % bootstrapPlayVersion,
    "uk.gov.hmrc.mongo" %% "hmrc-mongo-play-30"           % mongoPlay,
    "io.lemonlabs"      %% "scala-uri"                    % "4.0.3",
    "org.typelevel"     %% "cats-core"                    % catsVersion,
    "uk.gov.hmrc"       %% "internal-auth-client-play-30" % "4.4.0"
  )

  val test = Seq(
    "org.apache.pekko"  %% "pekko-testkit"               % pekkoVersion,
    "org.apache.pekko"  %% "pekko-actor"                 % pekkoVersion,
    "org.apache.pekko"  %% "pekko-actor-typed"           % pekkoVersion,
    "org.apache.pekko"  %% "pekko-protobuf-v3"           % pekkoVersion,
    "org.apache.pekko"  %% "pekko-serialization-jackson" % pekkoVersion,
    "org.apache.pekko"  %% "pekko-slf4j"                 % pekkoVersion,
    "org.apache.pekko"  %% "pekko-stream"                % pekkoVersion,
    "uk.gov.hmrc"       %% "bootstrap-test-play-30"      % bootstrapPlayVersion,
    "uk.gov.hmrc.mongo" %% "hmrc-mongo-test-play-30"     % mongoPlay,
    "org.typelevel"     %% "cats-core"                   % catsVersion,
    "org.scalatestplus" %% "mockito-5-12"                % "3.2.19.0",
    "org.scalacheck"    %% "scalacheck"                  % "1.20.0",
    "org.typelevel"     %% "discipline-scalatest"        % "2.3.0"
  ).map(_ % Test)
}
