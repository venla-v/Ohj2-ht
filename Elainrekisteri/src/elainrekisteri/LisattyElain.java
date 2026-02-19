package elainrekisteri;

import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

import java.io.OutputStream;
import java.io.PrintStream;
import fi.jyu.mit.ohj2.Mjonot;

/**
 * Lisätty eläin joka osaa mm. itse huolehtia tunnusNro:staan.
 */
public class LisattyElain {

    private int tunnusNro;
    private String elaimenNimi;
    private String elaimenLaji;
    private String elaimenRotu;
    private String elaimenSyntymaAika;
    private static int seuraavaNro = 1;

    /**
     * Rekisteröi eläimen.
     */
    public LisattyElain(){
        rekisteroi();
    }

    /**
     * Palauttaa eläimen nimen
     * @return eläimen nimi
     * @example <pre name="test">
     *   LisattyElain pupsi = new Elain();
     *   pupsi.vastaaPupsi();
     *   pupsi.getNimi() =R= "Pupsi.*";
     * </pre>
     */
    public String getNimi() {
        return elaimenNimi;
    }

    /**
     * Palauttaa eläimen lajin
     * @return eläimen laji
     */
    public String getElaimenLaji() {
        return elaimenLaji;
    }

    /**
     * Palauttaa eläimen rodun
     * @return eläimen rotu
     */
    public String getElaimenRotu() {
        return elaimenRotu;
    }

    /**
     * Palauttaa eläimen syntymäajan
     * @return eläimen syntymäaika
     */
    public String getElaimenSyntymaAika() {
        return elaimenSyntymaAika;
    }

    /**
     * Asettaa eläimen nimen
     */
    public void setNimi(String elaimenNimi){
        this.elaimenNimi = elaimenNimi;
    }

    /**
     * Asettaa eläimen lajin
     */
    public void setLaji(String elaimenLaji){
        this.elaimenLaji = elaimenLaji;
    }

    /**
     * Asettaa eläimen rodun
     */
    public void setRotu(String elaimenRotu){
        this.elaimenRotu = elaimenRotu;
    }

    /**
     * Asettaa eläimen syntymäajan
     */
    public void setElaimenSyntymaAika(String elaimenSyntymaAika){
        this.elaimenSyntymaAika = elaimenSyntymaAika;
    }

    /**
     * Apumetodi, jolla saadaan täytettyä testiarvot eläimelle.
     */
    public void vastaaPupsi() {
        elaimenNimi = "Pupsi" + rand(1000, 9999);
        elaimenLaji = "Pupu";
        elaimenRotu = "Kääpiöluppa";
        elaimenSyntymaAika = "1.1.2011";
    }

    /**
     * Tulostetaan eläimen tiedot
     * @param out tietovirta johon tulostetaan
     */
    public void tulosta(PrintStream out) {
        out.println(elaimenNimi + " " + elaimenLaji + " " + elaimenRotu + " " + elaimenSyntymaAika + " " +  tunnusNro);
    }

    /**
     * Antaa eläimelle seuraavan rekisterinumeron.
     */
    public int rekisteroi() {
        tunnusNro = seuraavaNro;
        seuraavaNro++;
        return tunnusNro;
    }

    /**
     * Palauttaa eläimen tunnusnumeron.
     * @return eläimen tunnusnumero
     */
    public int getTunnusNro() {
        return tunnusNro;
    }

    /**
     * Ohjelma random numeron luomiseksi, jotta voidaan testata,
     * palauttaako vastaaPupsi uuden olion.
     * @param ala Alaraja random numerolle.
     * @param yla Yläraja random numerolle.
     * @return
     */
    public static int rand(int ala, int yla) {
        double n = (yla-ala)*Math.random() + ala;
        return (int)Math.round(n);
    }

    /**
     * Asettaa tunnusnumeron ja samalla varmistaa että
     * seuraava numero on aina suurempi kuin tähän mennessä suurin.
     * @param nr asetettava tunnusnumero
     */
    private void setTunnusNro(int nr) {
        tunnusNro = nr;
        seuraavaNro = nr;
        while (tunnusNro >= seuraavaNro){
            seuraavaNro += 1;
        }
    }

    /**
     * Palauttaa eläimen tiedot merkkijonona jonka voi tallentaa tiedostoon.
     * @return eläin tolppaeroteltuna merkkijonona
     * @example
     * <pre name="test">
     *   LisattyElain elain = new LisattyElain();
     *   elain.parse("   3  |  Pupsi   | kääpiöluppa | kani ");
     *   elain.toString().startsWith("3|Pupsi|kääpiöluppa|kani") === true;
     * </pre>
     */
    @Override
    public String toString() {
        return "" +
                getTunnusNro() + "|" +
                elaimenNimi + "|" +
                elaimenRotu + "|" +
                elaimenLaji + "|" +
                elaimenSyntymaAika;
    }

    /**
     * Selvitää eläimen tiedot | erotellusta merkkijonosta
     * Pitää huolen että seuraavaNro on suurempi kuin tuleva tunnusNro.
     * @param rivi josta eläimen tiedot otetaan
     *
     * @example
     * <pre name="test">
     *   LisattyElain elain = new LisattyElain();
     *   elain.parse("   3  |  Pupsi   | kääpiöluppa | kani");
     *   elain.getTunnusNro() === 3;
     *   elain.toString().startsWith("3|Pupsi|kääpiöluppa|kani|") === true;
     *
     *   elain.rekisteroi();
     *   int n = elain.getTunnusNro();
     *   elain.parse(""+(n+20));       // Otetaan merkkijonosta vain tunnusnumero
     *   elain.rekisteroi();           // ja tarkistetaan että seuraavalla kertaa tulee yhtä isompi
     *   elain.getTunnusNro() === n+20+1;
     *
     * </pre>
     */
    public void parse(String rivi) {
        StringBuffer sb = new StringBuffer(rivi);
        setTunnusNro(Mjonot.erota(sb, '|', getTunnusNro()));
        elaimenNimi = Mjonot.erota(sb, '|', elaimenNimi);
        elaimenRotu = Mjonot.erota(sb, '|', elaimenRotu);
        elaimenLaji = Mjonot.erota(sb, '|', elaimenLaji);
        elaimenSyntymaAika = Mjonot.erota(sb, '|', elaimenSyntymaAika);
    }

    /**
     * Tutkii onko annettu objekti sama kuin se johon verrataan.
     * @param elain annettu objekti
     * @return Palauttaa annetun objektin stringinä.
     */
    @Override
    public boolean equals(Object elain) {
        if ( elain == null ) return false;
        return this.toString().equals(elain.toString());
    }

    /**
     * Testiohjelma eläimelle.
     * @param args ei käytössä
     */
    public static void main(String args[]) {
        LisattyElain pupsi = new LisattyElain(), musti = new LisattyElain();
        pupsi.rekisteroi();
        musti.rekisteroi();
        pupsi.tulosta(System.out);
        pupsi.vastaaPupsi();
        pupsi.tulosta(System.out);

        musti.vastaaPupsi();
        musti.tulosta(System.out);

        musti.vastaaPupsi();
        musti.tulosta(System.out);
    }

}

