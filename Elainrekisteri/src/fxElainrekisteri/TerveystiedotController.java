package fxElainrekisteri;

import elainrekisteri.Elainrekisteri;
import elainrekisteri.LisattyElain;
import elainrekisteri.Terveystieto;
import fi.jyu.mit.fxgui.Dialogs;
import fi.jyu.mit.fxgui.ModalController;
import fi.jyu.mit.fxgui.ModalControllerInterface;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class TerveystiedotController implements ModalControllerInterface<Elainrekisteri> {
    @FXML public TextField terveysOtsikko;
    @FXML public TextField textTerveys;
    private Elainrekisteri elainrekisteri;

    /**
     *Luo uuden terveystieto-olion ja liittää sen valittuun eläimeen.
     *Lisää terveystieto-olioon annetut tiedot tekstikentistä.
     */
    public void lisaaTerveystieto() {
        String tieto = terveysOtsikko.getText() + " --- " + textTerveys.getText();
        LisattyElain elain = elainrekisteri.getNykyinenElain();

        Terveystieto moi = new Terveystieto(elain.getTunnusNro());
        moi.setTerveystieto(tieto);
        elainrekisteri.lisaaTerveystieto(moi);

        ModalController.closeStage(terveysOtsikko);
    }

    /**
     * Hakee eläinrekisterin.
     */
    @Override
    public Elainrekisteri getResult() {
        return null;
    }

    /**
     * Asettaa eläinrekisterin.
     * @param elainrekisteri mikä eläinrekisteri asetetaan.
     */
    @Override
    public void setDefault(Elainrekisteri elainrekisteri) {
        this.elainrekisteri = elainrekisteri;
    }

    @Override
    public void handleShown() {

    }

    /**
     *  Kutsuu aliohjelmaa terveystiedon lisäämiseksi, kun lisää-nappia painetaan.
     *  Tarkistaa syötteen oikeellisuuden: jos vaaditut kentät ovat tyhjiä, ohjeistaa se käyttäjää täyttämään tiedot.
     */
    @FXML public void keyTerveysLisaa() {
        if (terveysOtsikko.getText().isEmpty() || textTerveys.getText().isEmpty()) {
            Dialogs.showMessageDialog("Täytä kaikki tarvittavat tiedot");
        } else {
            lisaaTerveystieto();
        }
    }
}
