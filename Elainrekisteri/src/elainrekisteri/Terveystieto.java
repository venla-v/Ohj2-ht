package elainrekisteri;

import fi.jyu.mit.ohj2.Mjonot;

import java.io.OutputStream;
import java.io.PrintStream;

public class Terveystieto {
    private int tunnusNro;
    private int elaimenNro;
    private String terveystieto;
    private static int seuraavaNro = 1;


    /**
     * Alustetaan terveystieto.
     */
    public Terveystieto() {

    }

    /**
     * Asetetaan terveystieto-olio.
     * @param terveystieto olio, joka asetetaan.
     */
    public void setTerveystieto(String terveystieto){
        this.terveystieto = terveystieto;
    }

    /**
     * Alustetaan tietyn eläimen terveystiedot.
     * @param elaimenNro eläimen viitenumero
     */
    public Terveystieto(int elaimenNro) {
        this.elaimenNro = elaimenNro;
    }

    /**
     * Apumetodi, jolla saadaan täytettyä testiarvot Terveystiedoille.
     */
    public void vastaaRokotus() {
        terveystieto = "Rokotus puputautia vastaan" + rand(1000, 9999);
    }

    /**
     * Palauttaa pyydetyn terveystiedon.
     * @return Pyydetty terveystieto.
     */
    public String getTerveys(){
        return terveystieto;
    }

    /**
     * Ohjelma random numeron luomiseksi, jotta voidaan testata,
     * palauttaako vastaaRokotus uuden olion.
     * @param ala Alaraja random numerolle.
     * @param yla Yläraja random numerolle.
     * @return
     */
    public static int rand(int ala, int yla) {
        double n = (yla-ala)*Math.random() + ala;
        return (int)Math.round(n);
    }
    /**
     * Tulostetaan terveystiedot
     * @param out tietovirta johon tulostetaan
     */
    public void tulosta(PrintStream out) {
        out.println(terveystieto);
    }

    /**
     * Antaa terveystiedolle seuraavan tunnusnron.
     * @return terveystiedon uusi tunnusnro
     */
    public int rekisteroi() {
        tunnusNro = seuraavaNro;
        seuraavaNro++;
        return tunnusNro;
    }

    /**
     * Palautetaan terveystiedon oma id
     * @return terveystiedon id
     */
    public int getTunnusNro() {
        return tunnusNro;
    }

    /**
     * Palautetaan mille eläimelle terveystieto kuuluu
     * @return eläimen id
     */
    public int getElaimenNro() {
        return elaimenNro;
    }

    /**
     * Muuttaa terveystiedon haluttuun muotoon tallentamista varten.
     * @param rivi Rivi, johon tiedot lisätääb.
     */
    public void parse(String rivi) {
        StringBuffer sb = new StringBuffer(rivi);
        tunnusNro = Mjonot.erota(sb, '|', tunnusNro);
        elaimenNro = Mjonot.erota(sb, '|', elaimenNro);
        terveystieto = Mjonot.erota(sb, '|', terveystieto);
    }

    //ONKO TURHA?
    /**
     * Muuttaa terveystiedon haluttuun muotoon tallentamista varten.
     * @return
     */
    public String toString() {
        return ""  +  tunnusNro + "|" + elaimenNro + "|" + terveystieto ;
    }

    /**
     * Testiohjelma Terveystiedoille.
     * @param args ei käytössä
     */
    public static void main(String[] args) {
        Terveystieto ter = new Terveystieto();
        ter.vastaaRokotus();
        ter.tulosta(System.out);
    }
}
