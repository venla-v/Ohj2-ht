package fxElainrekisteri;

import elainrekisteri.*;
import fi.jyu.mit.fxgui.Dialogs;
import fi.jyu.mit.fxgui.ModalController;
import fi.jyu.mit.fxgui.ModalControllerInterface;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class HarrastuksetController implements ModalControllerInterface<Elainrekisteri> {
    @FXML public TextField harrastusOtsikko;
    @FXML public TextField textHarrastus;
    private Elainrekisteri elainrekisteri;

    /**
     *Luo uuden harrastus-olion ja liittää sen valittuun eläimeen.
     *Lisää harrastus-olioon annetut tiedot tekstikentistä.
     */
    public void lisaaHarrastus() {
        String harr = harrastusOtsikko.getText() + " --- " + textHarrastus.getText();
        LisattyElain elain = elainrekisteri.getNykyinenElain();

        Harrastus moi = new Harrastus(elain.getTunnusNro());
        moi.setHarrastus(harr);
        elainrekisteri.lisaaHarrastus(moi);

        ModalController.closeStage(harrastusOtsikko);
        ModalController.closeStage(harrastusOtsikko);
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
     *  Kutsuu aliohjelmaa harrastuksen lisäämiseksi, kun lisää-nappia painetaan.
     *  Tarkistaa syötteen oikeellisuuden: jos vaaditut kentät ovat tyhjiä, ohjeistaa se käyttäjää täyttämään tiedot.
     */
    @FXML public void keyHarrastusLisaa() {
        if (harrastusOtsikko.getText().isEmpty() || textHarrastus.getText().isEmpty()) {
            Dialogs.showMessageDialog("Täytä kaikki tarvittavat tiedot");
        } else {
            lisaaHarrastus();
        }
    }
}
