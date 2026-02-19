package elainrekisteri;

import java.io.OutputStream;
import java.io.PrintStream;
import fi.jyu.mit.ohj2.Mjonot;

public class Harrastus {
    private int tunnusNro;
    private int elaimenNro;
    private String harrastus;
    private static int seuraavaNro = 1;


    /**
     * Alustetaan terveystieto.  Toistaiseksi ei tarvitse tehdä mitään
     */
    public Harrastus() {

    }

    /**
     * Asetetaan harrastus-olio.
     * @param harrastus olio, joka asetetaan.
     */
    public void setHarrastus(String harrastus){
        this.harrastus = harrastus;
    }

    /**
     * Asettaa tunnusnumeron ja samalla varmistaa että
     * seuraava numero on aina suurempi kuin tähän mennessä suurin.
     * @param nr asetettava tunnusnumero
     */
    private void setTunnusNro(int nr) {
        tunnusNro = nr;
        if ( tunnusNro >= seuraavaNro ) seuraavaNro = tunnusNro + 1;
    }

    /**
     * Alustetaan tietyn eläimen harrastukset.
     * @param elaimenNro eläimen viitenumero
     */
    public Harrastus(int elaimenNro) {
        this.elaimenNro = elaimenNro;
    }

    /**
     * Apumetodi, jolla saadaan täytettyä testiarvot harrastuksille.
     */
    public void vastaaJohto() {
        harrastus = "Johdon jyrsintä" + rand(1000, 9999);
    }

    public String getHarrastus(){
        return harrastus;
    }

    public static int rand(int ala, int yla) {
        double n = (yla-ala)*Math.random() + ala;
        return (int)Math.round(n);
    }

    /**
     * Palauttaa harrastuksen tiedot merkkijonona jonka voi tallentaa tiedostoon.
     * @return harrastus tolppaeroteltuna merkkijonona
     * @example
     * <pre name="test">
     *   Harrastus harrastus = new Harrastus();
     *   harrastus.parse("   0   |  10  |   Johdon Pureminen  ");
     *   harrastus.toString()    === "0|10|Johdon Pureminen";
     * </pre>
     */
    @Override
    public String toString() {
        return ""  +  tunnusNro + "|" + elaimenNro + "|" + harrastus ;
    }

    /**
     * Selvitää harrastuksen tiedot | erotellusta merkkijonosta.
     * Pitää huolen että seuraavaNro on suurempi kuin tuleva tunnusnro.
     * @param rivi josta harrastuksen tiedot otetaan
     * @example
     * <pre name="test">
     *   Harrastus harrastus = new Harrastus();
     *   harrastus.parse("   0   |  10  |   Johdon pureminen  ");
     *   harrastus.getElaimenNro() === 10;
     *   harrastus.toString()    === "0|10|Johdon pureminen";
     *
     * </pre>
     */
    public void parse(String rivi) {
        StringBuffer sb = new StringBuffer(rivi);
        setTunnusNro(Mjonot.erota(sb, '|', rekisteroi()));
        elaimenNro = Mjonot.erota(sb, '|', elaimenNro);
        harrastus = Mjonot.erota(sb, '|', harrastus);
    }

    /**
     * Tutkii onko annettu objekti sama kuin se johon verrataan.
     * @param obj annettu objekti
     * @return Palauttaa annetun objektin stringinä.
     */
    @Override
    public boolean equals(Object obj) {
        if ( obj == null ) return false;
        return this.toString().equals(obj.toString());
    }

    /**
     * Tulostetaan harrastukset
     * @param out tietovirta johon tulostetaan
     */
    public void tulosta(PrintStream out) {
        out.println(harrastus);
    }

    /**
     * Antaa harrastukselle seuraavan rekisterinumeron.
     * @return harrastuksen uusi tunnus_nro
     * @example
     * <pre name="test">
     *   Harrastus johto1 = new Harrastus();
     *   johto1.getTunnusNro() === 0;
     *   johto1.rekisteroi();
     *   Harrastus johto2 = new Harrastus();
     *   johto2.rekisteroi();
     *   int n1 = johto1.getTunnusNro();
     *   int n2 = johto2.getTunnusNro();
     *   n1 === n2-1;
     * </pre>
     */

    public int rekisteroi() {
        tunnusNro = seuraavaNro;
        seuraavaNro++;
        return tunnusNro;
    }

    /**
     * Palautetaan harrastuksen oma id
     * @return harrastuksen id
     */
    public int getTunnusNro() {
        return tunnusNro;
    }

    /**
     * Palautetaan mille eläimelle harrastus kuuluu
     * @return eläimen id
     */
    public int getElaimenNro() {
        return elaimenNro;
    }

    /**
     * Testiohjelma Harrastuksille.
     * @param args ei käytössä
     */
    public static void main(String[] args) {
        Harrastus har = new Harrastus();
        har.vastaaJohto();
        har.tulosta(System.out);
    }
}
