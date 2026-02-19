package elainrekisteri;

import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 * Eläinrekisteri-luokka, joka huolehtii lisätyistö eläimistä.  Pääosin kaikki metodit
 * ovat vain "välittäjämetodeja" eläimiin.
 */

public class Elainrekisteri  {
    private LisatytElaimet elaimet = new LisatytElaimet();
    private Harrastukset harrastukset = new Harrastukset();
    private Terveystiedot terveystiedot = new Terveystiedot();
    private String hakemisto = "elaimet";
    private LisattyElain nykyinenElain;

    /**
     * Asettaa eläimen, jota käsitellään
     * @param nykyinenElain asetettava eläin
     */
    public void setNykyinenElain(LisattyElain nykyinenElain){
        this.nykyinenElain = nykyinenElain;
    }

    /**
     * Palauttaa eläimen, jota halutaan käsitellä.
     * @return eläin, jota halutaan käsitellä.
     */
    public LisattyElain getNykyinenElain(){
        return nykyinenElain;
    }

    /**
     * Palautaa rekisterin eläinmäärän
     * @return eläinmäärä
     */
    public int getElaimia() {
        return elaimet.getMontakoElainta();
    }

    /**
     * Lisää rekisteriin uuden eläimen
     * @param elain lisättävä eläin
     * @throws IOException jos lisäystä ei voida tehdä
     * <pre name="test">
     * #THROWS IOException
     * #import java.io.IOException;
     *  Elainrekisteri elaimet = new Elainrekisteri();
     *  LisattyElain pupsi1 = new LisattyElain();
     *  LisattyElain pupsi2 = new LisattyElain();
     *  LisattyElain pupsi3 = new LisattyElain();
     *  elaimet.lisaa(pupsi1);
     *  elaimet.lisaa(pupsi2);
     *  elaimet.getElaimia() === 2;
     *  elaimet.lisaa(pupsi3);
     *  elaimet.getElaimia() === 3;
     */
    public void lisaa(LisattyElain elain) throws IOException {
        elaimet.lisaa(elain);
    }

    /**
     * Listään uusi harrastus eläimelle
     * @param har lisättävä harrastus
     */
    public void lisaaHarrastus(Harrastus har) {
        harrastukset.lisaa(har);
    }

    /**
     * Listään uusi terveystieto eläimelle
     * @param ter lisättävä terveystieto
     */
    public void lisaaTerveystieto(Terveystieto ter) {
        terveystiedot.lisaa(ter);
    }

    /**
     * Palauttaa i:n eläimen
     * @param i monesko eläin palautetaan
     * @return viite i:teen eläimeen
     * @throws IndexOutOfBoundsException jos i väärin
     */
    public LisattyElain annaLisattyElain(int i) throws IndexOutOfBoundsException {
        return elaimet.anna(i);
    }

    /**
     * Poistaa valitun eläimen
     * @param elukka eläin, joka poistetaan
     * @return poistetun eläimen tunnusnro
     * @example
     * </pre>
     */
    public int poista(LisattyElain elukka) {
        if ( elukka == null ) return 0;
        int ret = elaimet.poista(elukka.getTunnusNro());
        return ret;
    }

    /**
     * Haetaan kaikki eläimen harrastukset
     * @param elain eläin jolle harrastuksia haetaan
     * @return tietorakenne jossa viiteet löydetteyihin harrastuksiin
     * @example
     * <pre name="test">
     * #THROWS IOException
     * #import java.util.*;
     *
     *  Elainrekisteri elain = new Elainrekisteri();
     *  LisatytElaimet elaimet = new LisatytElaimet();
     *  LisattyElain pupsi1 = new LisattyElain();
     *  pupsi1.rekisteroi();
     *  elaimet.lisaa(pupsi1);
     *
     *  List<Harrastus> loytyneet;
     *  loytyneet = elain.annaHarrastukset(pupsi1);
     *  loytyneet.size() === 0;
     * </pre>
     */
    public List<Harrastus> annaHarrastukset(LisattyElain elain) {
        if (elain == null){
            return null;
        }
        return harrastukset.annaHarrastukset(elain.getTunnusNro());
    }

    /**
     * Haetaan kaikki eläimen terveystiedot
     * @param elain eläin jolle terveystietoja haetaan
     * @return tietorakenne jossa viiteet löydetteyihin terveystietoihin
     */
    public List<Terveystieto> annaTerveystiedot(LisattyElain elain) {
        if (elain == null){
            return null;
        };
        return terveystiedot.annaTerveystiedot(elain.getTunnusNro());
    }

    /**
     * Lukee tiedostoon tallennetut tiedot.
     * @param nimi tiedoston nimi, joka luetaan
     * @throws IOException
     */
    public void lueTiedostosta(String nimi) throws IOException {
        File dir = new File(nimi);
        dir.mkdir();
        elaimet = new LisatytElaimet(); // jos luetaan olemassa olevaan niin helpoin tyhjentää näin
        harrastukset = new Harrastukset();
        terveystiedot = new Terveystiedot();

        hakemisto = nimi;
        elaimet.lueTiedostosta(nimi);
        harrastukset.lueTiedostosta(nimi);
        terveystiedot.lueTiedostosta(nimi);
    }

    /**
     * Tallentaa tiedot tiedostoon.
     * @throws IOException
     */
    public void tallenna() throws IOException {
        String virhe = "";
        try {
            elaimet.tallenna(hakemisto);
            harrastukset.tallenna(hakemisto);
            terveystiedot.tallenna(hakemisto);
        } catch ( IOException ex ) {
            virhe = ex.getMessage();
        }

        try {
            harrastukset.tallenna(hakemisto);
        } catch ( IOException ex ) {
            virhe += ex.getMessage();
        }
        if ( !"".equals(virhe) ) throw new IOException(virhe);
    }

    /**
     * Pääohjlematestit eläinrekisteristö
     * @param args ei käytössä
     */
    public static void main(String args[]) {
        Elainrekisteri rekisteri = new Elainrekisteri();

        try {
            LisattyElain pupsi = new LisattyElain(), musti = new LisattyElain();
            pupsi.rekisteroi();
            pupsi.vastaaPupsi();
            musti.rekisteroi();
            musti.vastaaPupsi();
            rekisteri.lisaa(pupsi);
            rekisteri.lisaa(musti);
            int id1 = pupsi.getTunnusNro();
            int id2 = musti.getTunnusNro();

            System.out.println("============= Eläinrekisterin testi =================");

            /**Collection<LisattyElain> elaimet = rekisteri.etsi("", -1);
            int i = 0;
            for (LisattyElain elain: elaimet) {*/
            for (int i = 0; i < rekisteri.getElaimia(); i++) {
                LisattyElain elain = rekisteri.annaLisattyElain(i);
                System.out.println("Eläin paikassa: " + i);
                elain.tulosta(System.out);
                List<Harrastus> loytyneetHarrastukset = rekisteri.annaHarrastukset(elain);
                for (Harrastus harrastus : loytyneetHarrastukset)
                    harrastus.tulosta(System.out);
                List<Terveystieto> loytyneetTerveystiedot = rekisteri.annaTerveystiedot(elain);
                for (Terveystieto terveystieto : loytyneetTerveystiedot)
                    terveystieto.tulosta(System.out);
            }
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
    }
}
