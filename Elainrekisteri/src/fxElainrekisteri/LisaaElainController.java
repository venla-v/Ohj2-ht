package fxElainrekisteri;


import elainrekisteri.Elainrekisteri;
import elainrekisteri.Harrastukset;
import elainrekisteri.Harrastus;
import elainrekisteri.LisattyElain;
import fi.jyu.mit.fxgui.Dialogs;
import fi.jyu.mit.fxgui.ModalController;
import fi.jyu.mit.fxgui.ModalControllerInterface;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.time.LocalDate;

public class LisaaElainController implements ModalControllerInterface<Elainrekisteri> {


    @FXML private TextField elaimenNimi;
    @FXML private TextField elaimenLaji;
    @FXML private TextField elaimenRotu;
    @FXML private DatePicker elaimenSyntymaAika;
    private Elainrekisteri elainrekisteri;

    /**
     * Määrittää, mitä tapahtuu, kun uuden eläimen tiedot lisätään rekisteriin.
     * Luo uuden eläin-olion ja asettaa sille ikkunassa annetut tiedot.
     * Lisää eläimen listaan.
     */
    @FXML
    public void lisaaElain() {
        try {
            //Luo uuden eläin-olion
            LisattyElain elain = new LisattyElain();
            elain.vastaaPupsi();
            LocalDate syntyma = elaimenSyntymaAika.getValue();
            String syntymaSyntyma = syntyma.toString();

            elain.setNimi(elaimenNimi.getText());
            elain.setLaji(elaimenLaji.getText());
            elain.setRotu(elaimenRotu.getText());
            elain.setElaimenSyntymaAika(syntymaSyntyma);

                if (elaimenNimi.getText() == "" || elaimenLaji.getText() == "" || elaimenRotu.getText() == "" || elaimenSyntymaAika.getValue().toString() == "") {
                    Dialogs.showMessageDialog("Lisää kaikki tarvittavat tiedot.");
                } else {
                    //Lisää eläimen listaan
                    elainrekisteri.lisaa(elain);
                    ModalController.closeStage(elaimenLaji);
                }

        }
        catch (Exception S){
            Dialogs.showMessageDialog("Lisää kaikki tarvittavat tiedot.");
        }
    }

    /**
     *  Kutsuu lisääElain-aliohjelmaa, kun klikataan hiirellä nappia.
     */
    @FXML
    private void onMouse () {
        lisaaElain();

    }

    /**
     * Getteri joka palauttaa eläinrekisterin.
     */
    @Override
    public Elainrekisteri getResult() {
        return this.elainrekisteri;
    }

    /**
     * Asettaa eläinrekisterin oletukseksi.
     */
    @Override
    public void setDefault(Elainrekisteri e) {
        setElainrekisteri(e);
    }

    /**
     * Asettaa eläinrekisterin, jota käytetään.
     */
    public void setElainrekisteri(Elainrekisteri elainrekisteri){
        this.elainrekisteri = elainrekisteri;
    }

    /**
     * Asettaa elaimenNimi-kentän niin, että käyttäjä voi heti aloittaa siihen kirjoittamisen.
     */
    @Override
    public void handleShown() {
        elaimenNimi.requestFocus();
    }
}
