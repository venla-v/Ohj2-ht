package fxElainrekisteri;

import elainrekisteri.Elainrekisteri;
import fi.jyu.mit.fxgui.Dialogs;
import fi.jyu.mit.fxgui.ModalController;
import fi.jyu.mit.fxgui.ModalControllerInterface;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * Kysytään rekisterin nimi ja luodaan tt varten dialogi.
 *
 * @author reelmann
 * @version 10.4.2024
 */
public class RekisterinNimiController implements ModalControllerInterface<String> {

    @FXML private TextField textVastaus;
    private String vastaus = null;

    /**
     *Asettaa annetun nimen vastauksen nimeksi. Avaa aliohjelman ikkunan sulkemiseksi.
     */
    @FXML private void handleOK() {
        vastaus = textVastaus.getText();
        if (vastaus == "" || vastaus == null) {
            Dialogs.showMessageDialog("Anna eläinrekisterille nimi.");
        }
        else {
            ModalController.closeStage(textVastaus);
        }
    }

    /**
     *Sulkee ikkunan.
     */
    @FXML private void handleCancel() {
        ModalController.closeStage(textVastaus);
    }

    /**
     * Palauttaa annetun eläinrekisterin nimen.
     * @return Annettu eläinrekisterin nimi.
     */
    @Override
    public String getResult() {
        return vastaus;
    }

    /**
     *
     */
    @Override
    public void setDefault(String oletus) {
        textVastaus.setText(oletus);
    }

    /**
     * Mitä tehdään kun dialogi on nytetty
     */
    @Override
    public void handleShown() {
        textVastaus.requestFocus();
    }

    /**
     * Luodaan nimenkysymisdialogi ja palautetaan siihen kirjoitettu nimi tai null
     * @param modalityStage mille ollaan modaalisia, null = sovellukselle
     * @param oletus mitkä nimet nytetään oletuksena
     * @return null jos painetaan Cancel, muuten kirjoitettu nimi
     */
    public static String kysyNimi(Stage modalityStage, String oletus) {
        return ModalController.showModal(
                RekisterinNimiController.class.getResource("RekisterinNimiView.fxml"),
                "Elainrekisteri",
                modalityStage, oletus);
    }
}


