package elainrekisteri;

import java.io.*;
import java.util.*;

public class Terveystiedot {

    /** Taulukko terveystiedoista */
    private final Collection<Terveystieto> alkiot = new ArrayList<Terveystieto>();

    public Terveystiedot() {

    }

    /**
     * Lisää uuden harrastuksen tietorakenteeseen.  Ottaa harrastuksen omistukseensa.
     * @param ter lisättävä harrastus.  Huom tietorakenne muuttuu omistajaksi
     */
    public void lisaa(Terveystieto ter) {
        alkiot.add(ter);
    }

    /**
     * Lukee terveystietojen tiedot annetusta tiedostosta.
     * @param tiednimi Käsiteltävän tiedoston nimi.
     * @throws IOException
     */
    public void lueTiedostosta(String tiednimi) throws IOException {
        String nimi = tiednimi + "/terveystiedot.dat";
        File ftied = new File(nimi);
        try (Scanner fi = new Scanner(new FileInputStream(ftied))) { // Jotta UTF8/ISO-8859 toimii'
            while ( fi.hasNext() ) {
                String s = fi.nextLine().trim();
                if ( "".equals(s) || s.charAt(0) == ';' ) continue;
                Terveystieto ter = new Terveystieto();
                ter.parse(s); // voisi olla virhekäsittely
                lisaa(ter);
            }
        } catch ( FileNotFoundException e ) {
            throw new IOException("Ei saa luettua tiedostoa " + nimi);
        }
    }

    /**
     * Tallentaa terveystiedot tiedostoon.
     * @param tiednimi Tiedosto, johon tallennetaan.
     * @throws IOException
     */
    public void tallenna(String tiednimi) throws IOException {
        File ftied = new File(tiednimi + "/terveystiedot.dat");
        try (PrintStream fo = new PrintStream(new FileOutputStream(ftied, false))) {
            for (var ter: alkiot) {
                fo.println(ter.toString());
            }
        } catch (FileNotFoundException ex) {
            throw new IOException("Tiedosto " + ftied.getAbsolutePath() + " ei aukea");
        }
    }

    /**
     * Iteraattori kaikkien harrastusten läpikäymiseen
     * @return harrastusiteraattori
     */
    public Iterator<Terveystieto> iterator() {
        return alkiot.iterator();
    }

    /**
     * Haetaan kaikki eläimen harrastukset
     * @param tunnusnro eläimen tunnusnumero jolle harrastuksia haetaan
     * @return tietorakenne jossa viiteet löydetteyihin harrastuksiin
     * </pre>
     */
    public List<Terveystieto> annaTerveystiedot(int tunnusnro) {
        List<Terveystieto> loydetyt = new ArrayList<Terveystieto>();
        for (Terveystieto ter : alkiot)
            if (ter.getElaimenNro() == tunnusnro) loydetyt.add(ter);
        return loydetyt;
    }

    /**
     * Testiohjelma harrastuksille
     * @param args ei käytössä
     */
    public static void main(String[] args) {
        Terveystiedot terveydet = new Terveystiedot();
        Terveystieto rokotus1 = new Terveystieto();
        rokotus1.vastaaRokotus();
        Terveystieto rokotus2 = new Terveystieto();
        rokotus2.vastaaRokotus();
        Terveystieto rokotus3 = new Terveystieto();
        rokotus3.vastaaRokotus();
        Terveystieto rokotus4 = new Terveystieto();
        rokotus4.vastaaRokotus();

        terveydet.lisaa(rokotus1);
        terveydet.lisaa(rokotus2);
        terveydet.lisaa(rokotus3);
        terveydet.lisaa(rokotus2);
        terveydet.lisaa(rokotus4);

        System.out.println("============= Harrastukset testi =================");

        List<Terveystieto> terveydet2 = terveydet.annaTerveystiedot(3);

        for (Terveystieto ter : terveydet2) {
            System.out.print(ter.getElaimenNro() + " ");
            ter.tulosta(System.out);
        }

    }
}

