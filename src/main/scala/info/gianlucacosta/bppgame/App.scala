package info.gianlucacosta.bppgame

import info.gianlucacosta.helios.fx.app.{AppBase, AppInfo, AppMain, SplashStage}
import javafx.stage.Stage
import scalafx.Includes._
import scalafx.application.Platform

object App extends AppMain[App](classOf[App])

/**
  * Application's entry point
  */
class App extends AppBase(AppInfo) {
  override def startup(appInfo: AppInfo, splashStage: SplashStage, primaryStage: Stage): Unit = {
    Platform.runLater {
      primaryStage.scene =
        new MainScene(appInfo, primaryStage)
    }


    Platform.runLater {
      primaryStage.sizeToScene()

      primaryStage.title =
        appInfo.name
    }


    Platform.runLater {
      primaryStage.setResizable(false)
      primaryStage.show()

      primaryStage.centerOnScreen()
    }
  }
}