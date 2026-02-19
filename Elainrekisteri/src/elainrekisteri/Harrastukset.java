package elainrekisteri;

import java.io.*;
import java.util.*;
import java.io.IOException;



public class Harrastukset implements Iterable<Harrastus> {
    private boolean muutettu = false;

    /** Taulukko harrastuksista */
    private Collection<Harrastus> alkiot = new ArrayList<Harrastus>();

    public Harrastukset() {

    }

    /**
     * Lisää uuden harrastuksen tietorakenteeseen.  Ottaa harrastuksen omistukseensa.
     * @param har lisättävä harrastus.  Huom tietorakenne muuttuu omistajaksi
     */
    public void lisaa(Harrastus har) {
        alkiot.add(har);
        muutettu = true;
    }

    /**
     * Lukee harrastuksen tiedot tiedostosta.
     * @param tiednimi tiedosto, josta luetaan
     */
    public void lueTiedostosta(String tiednimi) throws IOException {
        String nimi = tiednimi + "/harrastukset.dat";
        File ftied = new File(nimi);
        try (Scanner fi = new Scanner(new FileInputStream(ftied))) { // Jotta UTF8/ISO-8859 toimii'
            while ( fi.hasNext() ) {
                String s = fi.nextLine().trim();
                if ( "".equals(s) || s.charAt(0) == ';' ) continue;
                Harrastus har = new Harrastus();
                har.parse(s);
                lisaa(har);
            }
        } catch ( FileNotFoundException e ) {
            throw new IOException("Ei saa luettua tiedostoa " + nimi);
        }
    }

    /**
     * Tallentaa harrastukset tiedostoon.
     * @param tiednimi Tiedosto, johon tallennetaan.
     * @throws IOException
     */
    public void tallenna(String tiednimi) throws IOException {
        File ftied = new File(tiednimi + "/harrastukset.dat");
        try (PrintStream fo = new PrintStream(new FileOutputStream(ftied, false))) {
            for (var har: alkiot) {
                fo.println(har.toString());
            }
        } catch (FileNotFoundException ex) {
            throw new IOException("Tiedosto " + ftied.getAbsolutePath() + " ei aukea");
        }
    }

    /**
     * Iteraattori kaikkien harrastusten läpikäymiseen
     * @return harrastusiteraattori
     *
     * @example
     * <pre name="test">
     * #PACKAGEIMPORT
     * #import java.util.*;
     *
     *  Harrastukset harrasteet = new Harrastukset();
     *  Harrastus johto21 = new Harrastus(2); harrasteet.lisaa(johto21);
     *  Harrastus johto11 = new Harrastus(1); harrasteet.lisaa(johto11);
     *  Harrastus johto22 = new Harrastus(2); harrasteet.lisaa(johto22);
     *  Harrastus johto12 = new Harrastus(1); harrasteet.lisaa(johto12);
     *  Harrastus johto23 = new Harrastus(2); harrasteet.lisaa(johto23);
     *
     *  Iterator<Harrastus> i2=harrasteet.iterator();
     *  i2.next() === johto21;
     *  i2.next() === johto11;
     *  i2.next() === johto22;
     *  i2.next() === johto12;
     *  i2.next() === johto23;
     *  i2.next() === johto12;  #THROWS NoSuchElementException
     *
     *  int n = 0;
     *  int jnrot[] = {2,1,2,1,2};
     *
     *  for ( Harrastus har:harrasteet ) {
     *    har.getElaimenNro() === jnrot[n]; n++;
     *  }
     *
     *  n === 5;
     *
     * </pre>
     */
    public Iterator<Harrastus> iterator() {
        return alkiot.iterator();
    }

    /**
     * Haetaan kaikki eläimen harrastukset
     * @param tunnusnro eläimen tunnusnumero jolle harrastuksia haetaan
     * @return tietorakenne jossa viiteet löydetteyihin harrastuksiin
     * @example
     * <pre name="test">
     * #import java.util.*;
     *
     *  Harrastukset harrasteet = new Harrastukset();
     *  Harrastus johto21 = new Harrastus(2); harrasteet.lisaa(johto21);
     *  Harrastus johto11 = new Harrastus(1); harrasteet.lisaa(johto11);
     *  Harrastus johto22 = new Harrastus(2); harrasteet.lisaa(johto22);
     *  Harrastus johto12 = new Harrastus(1); harrasteet.lisaa(johto12);
     *  Harrastus johto23 = new Harrastus(2); harrasteet.lisaa(johto23);
     *  Harrastus johto51 = new Harrastus(5); harrasteet.lisaa(johto51);

     *
     *  List<Harrastus> loytyneet;
     *  loytyneet = harrasteet.annaHarrastukset(3);
     *  loytyneet.size() === 0;
     *  loytyneet = harrasteet.annaHarrastukset(1);
     *  loytyneet.size() === 2;
     *  loytyneet.get(0) == johto11 === true;
     *  loytyneet.get(1) == johto12 === true;
     *  loytyneet = harrasteet.annaHarrastukset(5);
     *  loytyneet.size() === 1;
     *  loytyneet.get(0) == johto51 === true;
     * </pre>
     */
    public List<Harrastus> annaHarrastukset(int tunnusnro) {
        List<Harrastus> loydetyt = new ArrayList<Harrastus>();
        for (Harrastus har : alkiot)
            if (har.getElaimenNro() == tunnusnro) loydetyt.add(har);
        return loydetyt;
    }

    /**
     * Testiohjelma harrastuksille
     * @param args ei käytössä
     */
    public static void main(String[] args) {
        Harrastukset harrasteet = new Harrastukset();
        Harrastus johto1 = new Harrastus();
        johto1.vastaaJohto();
        Harrastus johto2 = new Harrastus();
        johto2.vastaaJohto();
        Harrastus johto3 = new Harrastus();
        johto3.vastaaJohto();
        Harrastus johto4 = new Harrastus();
        johto4.vastaaJohto();

        harrasteet.lisaa(johto1);
        harrasteet.lisaa(johto2);
        harrasteet.lisaa(johto3);
        harrasteet.lisaa(johto2);
        harrasteet.lisaa(johto4);

        System.out.println("============= Harrastukset testi =================");

        List<Harrastus> harrastukset2 = harrasteet.annaHarrastukset(2);

        for (Harrastus har : harrastukset2) {
            System.out.print(har.getElaimenNro() + " ");
            har.tulosta(System.out);
        }

    }
}
