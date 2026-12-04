package fr.esir.omd.ci;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    /**
     * Main function to launch the app.
     * @param args given at execution.
     */
    public static void main(final String[] args) {
        boolean res;
        res = true;
        res = true;
        res = true;
        res = true;
        res = true;
        res = true;
        res = true;
        res = true;
        res = true;
        res = true;
        res = true;
        res = true;
        res = true;
        res = true;
        res = true;
        res = true;
        res = true;
        res = true;
        res = true;
        res = true;
        res = true;
        res = true;
        res = true;
        res = true;
        launch(args);
    }

    /**
     * @see javafx.application.Application#start(javafx.stage.Stage)
     */
    @Override
    public void start(final Stage primaryStage) throws Exception {
        String filename = "/fr/esir/omd/ci/TaskView.fxml";
        FXMLLoader loader = new FXMLLoader(getClass().getResource(filename));
        primaryStage.setTitle("Liste de Tâches");
        primaryStage.setScene(new Scene(loader.load()));
        primaryStage.show();
    }

    /**
     * Created for PMD purposes.
     */
    public void dead() {
        return;
    }
}
