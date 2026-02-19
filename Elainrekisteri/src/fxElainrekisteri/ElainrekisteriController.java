package fxElainrekisteri;

import elainrekisteri.*;
import fi.jyu.mit.fxgui.Dialogs;
import fi.jyu.mit.fxgui.ListChooser;
import fi.jyu.mit.fxgui.ModalController;
import fi.jyu.mit.fxgui.ModalControllerInterface;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import static fi.jyu.mit.ohj2.Syotto.alusta;


/**
 * @author venlav
 * @version 22.1.2024
 */
public class ElainrekisteriController implements ModalControllerInterface<Elainrekisteri>, Initializable {
    @FXML private TextArea textTerveys;
    @FXML private TextArea textHarrastus;
    @FXML private ListChooser<LisattyElain> elainLista;
    @FXML private Label elaimenNimi;
    @FXML private Label elaimenSyntymaAika;
    @FXML private Label elaimenLaji;
    @FXML private Label elaimenRotu;
    private String rekisterinNimi = null;
    private Elainrekisteri elainrekisteri;

    /**
     * Alustaa ohjelman
     */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        alusta();
    }

    /**
     * Nappi, joka tallentaa kaikki eläimen tiedot.
     */
    @FXML private void nappiTallenna() {
        Dialogs.showMessageDialog("Tiedot tallennettu.");
        tallenna();
    }

    /**
     * Avaa ikkunan harrastuksen lisäämiseksi ja käynnistää aliohjelmat harrastusten näyttämiseksi ja tallentamiseksi.
     * Jos eläintä ei ole valittu, ohjeistaa käyttäjää.
     */
    @FXML
    private void lisaaHarrastus() {
        if (elainrekisteri.getNykyinenElain() == null) {
            Dialogs.showMessageDialog("Ei eläintä, jolle voi lisätä tietoja.");
        }
        else {
            ModalController.showModal(HarrastuksetController.class.getResource("Harrastukset.fxml"), "Lisää harrastus", null, elainrekisteri);
            naytaHarrastus();
            tallenna();
        }
    }

    /**
     * Näyttää eläimelle asetetut harrastukset näytöllä.
     */
    private void naytaHarrastus(){
        textHarrastus.clear();
        List<Harrastus> harrastusList =  elainrekisteri.annaHarrastukset(elainrekisteri.getNykyinenElain());
        StringBuilder uusi = new StringBuilder();
        if (harrastusList == null) {
            textTerveys.setText(uusi.toString());
        }
        else {
            for (Harrastus har : harrastusList) {
                uusi.append(har.getHarrastus()).append("\n");
            }
            textHarrastus.setText(uusi.toString());
        }
    }

    /**
     * Avaa ikkunan terveystietojen lisäämiseksi ja käynnistää aliohjelmat terveystietojen näyttämiseksi ja tallentamiseksi.
     * Jos eläintä ei ole valittu, ohjeistaa käyttäjää.
     */
    @FXML
    private void lisaaTerveystieto() {
        if (elainrekisteri.getNykyinenElain() == null) {
            Dialogs.showMessageDialog("Ei eläintä, jolle voi lisätä tietoja.");
        }
        else {
            ModalController.showModal(TerveystiedotController.class.getResource("Terveystiedot.fxml"), "Lisää terveystieto", null, elainrekisteri);
            naytaTerveys();
            tallenna();
        }
    }

    /**
     * Näyttää eläimelle asetetut terveystiedot näytöllä.
     */
    private void naytaTerveys(){
        textTerveys.clear();
        List<Terveystieto> terveysLista =  elainrekisteri.annaTerveystiedot(elainrekisteri.getNykyinenElain());
        StringBuilder uusi = new StringBuilder();
        if (terveysLista == null) {
            textTerveys.setText(uusi.toString());
        }
        else {
            for (Terveystieto tervys : terveysLista) {
                uusi.append(tervys.getTerveys()).append("\n");
            }
            textTerveys.setText(uusi.toString());
        }
    }

    /**
     * Avaa ikkunan uuden eläimen lisäämiseksi.
     */
    @FXML
    private void uusiElainLisays() {
        ModalController.showModal(LisaaElainController.class.getResource("LisaaElain.fxml"), "Lisää eläin", null,  elainrekisteri);
        lisaaUusiTabi();
    }

    /**
     * Hakee 0-paikan eläin-olion.
     */
    protected void hae(int nro) {
        elainLista.clear();

        int index = 0;
        for (int i = 0; i < elainrekisteri.getElaimia(); i++) {
        LisattyElain elain = elainrekisteri.annaLisattyElain(i);
        if (elain.getTunnusNro() == nro) index = i;
        elainLista.add(elain.getNimi(), elain);
        }
        elainLista.setSelectedIndex(index); // tästä tulee muutosviesti joka näyttää jäsenen
        }

    /**
     * Nappi, joka kutsuu aliohjelmaa valitun eläimen poistamiseen. Jos ei ole valittua eläintä,
     * ilmoittaa siitä käyttäjälle.
     */
    @FXML private void nappiPoistaElain() {
        poistaElain();
        asetaElain();
        if (elainrekisteri.getNykyinenElain() == null) {
            Dialogs.showMessageDialog("Ei eläimiä, joita voi poistaa.");
            asetaElain();
        }
    }

    /**
     * Poistetaan valittu eläin listalta.
     */
    private void poistaElain() {
        LisattyElain elain = elainrekisteri.getNykyinenElain();
        if (elain == null){
            Dialogs.showMessageDialog("Ei eläintä, jonka voi poistaa.");
        }
        else {
            if (!Dialogs.showQuestionDialog("Poisto", "Poistetaanko eläin: " + elain.getNimi(), "Kyllä", "Ei"))
                return;
            elainrekisteri.poista(elain);
            int index = elainLista.getSelectedIndex();
            hae(0);
            elainLista.setSelectedIndex(index);
            tallenna();
        }
    }

    /**
     * Asettaa näytetylle eläimelle sille annetut tiedot.
     */
    public void lisaaUusiTabi(){
        elainLista.clear();

        for (int i = 0; i < elainrekisteri.getElaimia(); i++){
            LisattyElain xd = elainrekisteri.annaLisattyElain(i);
            elainLista.add(xd.getNimi(), xd);
            elainLista.setSelectedIndex(i);
        }
        LisattyElain jeejee = elainLista.getSelectedObject();
        elainrekisteri.setNykyinenElain(jeejee);

        elaimenNimi.setText(jeejee.getNimi());
        elaimenRotu.setText(jeejee.getElaimenRotu());
        elaimenSyntymaAika.setText(jeejee.getElaimenSyntymaAika());
        elaimenLaji.setText(jeejee.getElaimenLaji());
        naytaTerveys();
        naytaHarrastus();
        tallenna();
    }

    /**
     * Asettaa eläimelle annetut tiedot.
     */
    @FXML
    void asetaElain() {
        LisattyElain jeejee = elainLista.getSelectedObject();
        if (jeejee == null) {
            elaimenNimi.setText("");
            elaimenRotu.setText("");
            elaimenSyntymaAika.setText("");
            elaimenLaji.setText("");
        }
        else {
            elainrekisteri.setNykyinenElain(jeejee);
            naytaTerveys();
            naytaHarrastus();
            elaimenNimi.setText(jeejee.getNimi());
            elaimenRotu.setText(jeejee.getElaimenRotu());
            elaimenSyntymaAika.setText(jeejee.getElaimenSyntymaAika());
            elaimenLaji.setText(jeejee.getElaimenLaji());
        }
    }

    /**
     *Getteri joka palauttaa eläinrekisterin.
     */
    @Override
    public Elainrekisteri getResult() {
        return null;
    }

    /**
     *Asettaa eläinrekisterin oletukseksi.
     * @param s mikä eläinrekisteri asetetaan.
     */
    @Override
    public void setDefault(Elainrekisteri s) {
        this.elainrekisteri = s;
    }

    @Override
    public void handleShown() {

    }

    /**
     * Asettaa eläinrekisterin, jota ohjelmassa käytetään.
     * @param elainrekisteri mikä eläinrekisteri asetetaan.
     */
    public void setElainrekisteri(Elainrekisteri elainrekisteri){
        this.elainrekisteri = elainrekisteri;
    }

    /**
     * Lukee eläinrekisterin nimen tiedostosta.
     */
    protected void lueTiedosto(String nimi) {
        rekisterinNimi = nimi;
        try {
            elainrekisteri.lueTiedostosta(nimi);
            hae(0);
        } catch (IOException e) {
            Dialogs.showMessageDialog(e.getMessage());
        }
    }

    /**
     * Tallentaa tiedot.
     */
    private void tallenna() {
        try {
            elainrekisteri.tallenna();
        } catch (IOException e) {
            Dialogs.showMessageDialog(e.getMessage());
        }
    }

    /**
     * Kysytään tiedoston nimi ja luetaan se.
     * @return true jos onnistui, false jos ei
     */
    public boolean avaa() {
        String uusinimi = RekisterinNimiController.kysyNimi(null, rekisterinNimi);
        if (uusinimi == null) return false;
        lueTiedosto(uusinimi);
        if (elainLista == null){
            return true;
        }
        else {
            asetaElain(); //Näyttää eläimen näytöllä ohjelman avautuessa.
        }
        return true;
    }
}