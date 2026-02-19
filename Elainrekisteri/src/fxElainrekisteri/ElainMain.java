package fxElainrekisteri;

import elainrekisteri.Elainrekisteri;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.fxml.FXMLLoader;


/**
 * @author venlav
 * @version 22.1.2024
 */
public class ElainMain extends Application {
    /**
     * Avaa ohjelman
     * @param primaryStage
     */
    @Override
    public void start(Stage primaryStage) {

        try {
            FXMLLoader ldr = new FXMLLoader(getClass().getResource("ElainrekisteriView.fxml"));
            final Pane root = ldr.load();
            Scene scene = new Scene(root);
            scene.getStylesheets().add(getClass().getResource("elainrekisteri.css").toExternalForm());
            primaryStage.setScene(scene);
            primaryStage.setTitle("Eläinrekisteri");

            Elainrekisteri elainrekisteri = new Elainrekisteri();
            ElainrekisteriController lisaaElainController = ldr.getController();
            lisaaElainController.setElainrekisteri(elainrekisteri);

            primaryStage.show();

            Application.Parameters params = getParameters();
            if ( params.getRaw().size() > 0 )
                lisaaElainController.lueTiedosto(params.getRaw().get(0));
            else
            if ( !lisaaElainController.avaa() ) Platform.exit();



        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * @param args Ei käytössä
     */
    public static void main(String[] args) {
        launch(args);
    }
}