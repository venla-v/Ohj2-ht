package elainrekisteri;


import java.io.*;
import java.util.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;


/**
 * Eläinrekisterin eläimet joka osaa mm. lisätä uuden eläimen
 */
    public class LisatytElaimet implements Iterable<LisattyElain> {
        private static final int maksimiElainmaara = 5;
        private boolean muutettu = false;
        private int montakoElainta = 0;
        private LisattyElain alkiot[] = new LisattyElain[maksimiElainmaara];

    public LisatytElaimet() {
        // Attribuuttien oma alustus riittää
    }

    /**
     * Etsii eläimen id:n perusteella.
     * @param id annettu id
     * @return -1 jos eläintä ei löydy annetulla indeksillä.
     * <pre name="test">
     * #THROWS IOException
     * LisatytElaimet elaimet = new LisatytElaimet();
     * LisattyElain pupsi1 = new LisattyElain(), pupsi2 = new LisattyElain(), pupsi3 = new LisattyElain();
     * pupsi1.rekisteroi(); pupsi2.rekisteroi(); pupsi3.rekisteroi();
     * int id1 = pupsi1.getTunnusNro();
     * elaimet.lisaa(pupsi1); elaimet.lisaa(pupsi2); elaimet.lisaa(pupsi3);
     * elaimet.etsiId(id1+1) === 1;
     * elaimet.etsiId(id1+2) === 2;
     * </pre>
     */
    public int etsiId(int id) {
        for (int i = 0; i < montakoElainta; i++)
            if (id == alkiot[i].getTunnusNro()) return i;
        return -1;
        }

    /**
     * Poistaa eläimen id:n perusteella.
     * @param id annettu id
     * @return 1 kun poisto on tehty, -1 jos poisto ei onnistu.
     * <pre name="test">
     * #THROWS IOException
     * LisatytElaimet elaimet = new LisatytElaimet();
     * LisattyElain pupsi1 = new LisattyElain(), pupsi2 = new LisattyElain(), pupsi3 = new LisattyElain();
     * pupsi1.rekisteroi(); pupsi2.rekisteroi(); pupsi3.rekisteroi();
     * int id1 = pupsi1.getTunnusNro();
     * elaimet.lisaa(pupsi1); elaimet.lisaa(pupsi2); elaimet.lisaa(pupsi3);
     * elaimet.poista(id1+1) === 1;
     * elaimet.etsiId(id1+1) === -1; elaimet.getMontakoElainta() === 2;
     * elaimet.poista(id1) === 1; elaimet.getMontakoElainta() === 1;
     * elaimet.poista(id1+3) === 0; elaimet.getMontakoElainta() === 1;
     * </pre>
     *
     */
    public int poista(int id) {
        int ind = etsiId(id);
        if (ind < 0) return 0;
        montakoElainta--;
        for (int i = ind; i < montakoElainta; i++) alkiot[i] = alkiot[i + 1];
        alkiot[montakoElainta] = null;
        muutettu = true;
        return 1;
        }

    /**
     * Lisää uuden eläimen taulukkoon. Jos taulukko on täynnä, kasvatetaan taulukkoa.
     * @param elain eläin-olio, joka lisätään
     * @throws IOException
     */
    public void lisaa(LisattyElain elain) throws IOException {
        if (montakoElainta >= alkiot.length) alkiot = Arrays.copyOf(alkiot, montakoElainta+20);
        alkiot[montakoElainta] = elain;
        montakoElainta++;
        muutettu = true;
    }

    /**
     * Palauttaa listasta halutun eläimen.
     * @param i mikä eläin halutaan palauttaa
     * @return eläin paikassa i
     * @throws IndexOutOfBoundsException jos pyydetty indeksi ei ole taulukossa
     * </pre>
     */

    public LisattyElain anna(int i) throws IndexOutOfBoundsException {
        if (i < 0 || montakoElainta <= i)
            throw new IndexOutOfBoundsException("Laiton indeksi: " + i);
        return alkiot[i];
    }

    /**
     * Palauttaa listassa olevien eläinten lukumäärän.
     * @return
     */
    public int getMontakoElainta() {
        return montakoElainta;
    }

    /**
     * Lukee jäsenistön tiedostosta.
     * @param hakemisto tiedoston perusnimi
     * @throws IOException jos lukeminen epäonnistuu
     *
     * @example
     * <pre name="test">
     * #THROWS IOException
     * #import java.io.File;
     *
     *  LisatytElaimet elaimet = new LisatytElaimet();
     *  LisattyElain pupsi1 = new LisattyElain(), pupsi2 = new LisattyElain();
     *  pupsi1.vastaaPupsi();
     *  pupsi2.vastaaPupsi();
     *  String hakemisto = "testielaimet";
     *  String tiedNimi = hakemisto+"/nimet";
     *  File ftied = new File(tiedNimi+".dat");
     *  File dir = new File(hakemisto);
     *  dir.mkdir();
     *  ftied.delete();
     *  elaimet.lueTiedostosta(tiedNimi); #THROWS IOException
     *  elaimet.lisaa(pupsi1);
     *  elaimet.lisaa(pupsi2);
     *  elaimet.tallenna(hakemisto);
     * </pre>
     */
    public void lueTiedostosta(String hakemisto) throws IOException {
        String nimi = hakemisto + "/nimet.dat";
        File ftied = new File(nimi);

        try (Scanner fi = new Scanner(new FileInputStream(ftied))) { // Jotta UTF8/ISO-8859 toimii'
            while ( fi.hasNext() ) {
                String s = "";
                s = fi.nextLine();
                LisattyElain elain = new LisattyElain();
                elain.parse(s);
                lisaa(elain);
            }
        } catch ( FileNotFoundException e ) {
            throw new IOException("Uusi eläinrekisteri lisätty");
        }


    }

    /**
     /**
     * Tallentaa eläimet tiedostoon.
     * Tiedoston muoto:
     * <prename="test">
     *       #THROWS IOException
     *       #import fi.jyu.mit.ohj2.Suuntaaja;
     *       #import fi.jyu.mit.ohj2.VertaaTiedosto;
     *       #import java.io.IOException;
     *
     *       Suuntaaja.StringInput si = new Suuntaaja.StringInput("montatesti.txt\nEn enää ikinä kirjoita\n5\n");
     *       Suuntaaja.StringOutput so = new Suuntaaja.StringOutput();
     *
     *       main(null);
     *       String tulos =   "000 En enää ikinä kirjoita\n"+
     *                        "001 En enää ikinä kirjoita\n"+
     *                        "002 En enää ikinä kirjoita\n"+
     *                        "003 En enää ikinä kirjoita\n"+
     *                        "004 En enää ikinä kirjoita\n";
     *       VertaaTiedosto.vertaaFileString("montatesti.txt",tulos) === null;
     *       si.palauta(); so.palauta();
     *       VertaaTiedosto.tuhoaTiedosto("montatesti.txt");
     * </pre>
     * @throws IOException jos talletus epäonnistuu
     */
    public void tallenna(String tiednimi) throws IOException {
        File ftied = new File(tiednimi + "/nimet.dat");
        try (PrintStream fo = new PrintStream(new FileOutputStream(ftied, false))) {
            for (int i=0; i<montakoElainta; i++) {
                LisattyElain elain = anna(i);
                fo.println(elain.toString());
            }
        } catch (FileNotFoundException ex) {
            throw new IOException("Tiedosto " + ftied.getAbsolutePath() + " ei aukea");
        }
    }

    /**
     * Luokka eläinten iteroimiseksi.
     * @example
     * <pre name="test">
     * #THROWS IOException
     * #PACKAGEIMPORT
     * #import java.util.*;
     *
     * LisatytElaimet elaimet = new LisatytElaimet();
     * LisattyElain pupsi1 = new LisattyElain(), pupsi2 = new LisattyElain();
     * pupsi1.rekisteroi(); pupsi2.rekisteroi();
     *
     * elaimet.lisaa(pupsi1);
     * elaimet.lisaa(pupsi2);
     * elaimet.lisaa(pupsi1);
     *
     * StringBuffer ids = new StringBuffer(30);
     * for (LisattyElain elain:elaimet)   // Kokeillaan for-silmukan toimintaa
     *   ids.append(" "+elain.getTunnusNro());
     *
     * String tulos = " " + pupsi1.getTunnusNro() + " " + pupsi2.getTunnusNro() + " " + pupsi1.getTunnusNro();
     *
     * ids.toString() === tulos;
     *
     * ids = new StringBuffer(30);
     * for (Iterator<LisattyElain>  i=elaimet.iterator(); i.hasNext(); ) { // ja iteraattorin toimintaa
     *   LisattyElain elain = i.next();
     *   ids.append(" "+elain.getTunnusNro());
     * }
     *
     * ids.toString() === tulos;
     *
     * Iterator<LisattyElain>  i=elaimet.iterator();
     * i.next() == pupsi1  === true;
     * i.next() == pupsi2  === true;
     * i.next() == pupsi1  === true;
     *
     * i.next();  #THROWS NoSuchElementException
     *
     * </pre>
     */
    public class LisatytElaimetIterator implements Iterator<LisattyElain> {
        private int kohdalla = 0;

        /**
         * Onko olemassa vielä seuraavaa eläintä
         * @see java.util.Iterator#hasNext()
         * @return true jos on vielä eläimiä
         */
        @Override
        public boolean hasNext() {
            return kohdalla < getMontakoElainta();
        }


        /**
         * Annetaan seuraava eläin
         * @return seuraava eläin
         * @throws NoSuchElementException jos seuraava alkiota ei enää ole
         * @see java.util.Iterator#next()
         */
        @Override
        public LisattyElain next() throws NoSuchElementException {
            if ( !hasNext() ) throw new NoSuchElementException("Ei oo");
            return anna(kohdalla++);
        }

        /**
         * Tuhoamista ei ole toteutettu
         * @throws UnsupportedOperationException aina
         * @see java.util.Iterator#remove()
         */
        @Override
        public void remove() throws UnsupportedOperationException {
            throw new UnsupportedOperationException("Me ei poisteta");
        }
    }

    /**
     * Palautetaan iteraattori eläimistä.
     * @return eläin iteraattori
     */
    @Override
    public Iterator<LisattyElain> iterator() {
        return new LisatytElaimetIterator();
    }

    /**
     * Palauttaa "taulukossa" hakuehtoon vastaavien eläinten viitteet
     * @param k etsittävän kentän indeksi
     * @return tietorakenteen löytyneistä eläimistä
     * @example
     * <pre name="test">
     * #THROWS IOException
     * #import java.io.IOException;
     *   LisatytElaimet elaimet = new LisatytElaimet();
     *   LisattyElain elain1 = new LisattyElain(); elain1.parse("1|Pupsi|kääpiöluppa|kani|");
     *   LisattyElain elain2 = new LisattyElain(); elain2.parse("2|Musti|spanieli|koira|");
     *   LisattyElain elain3 = new LisattyElain(); elain3.parse("3|Papu|värikäs|papukaija|");
     *   LisattyElain elain4 = new LisattyElain(); elain4.parse("4|Pötkö|makkara|koira|");
     *   elaimet.lisaa(elain1); elaimet.lisaa(elain2); elaimet.lisaa(elain3); elaimet.lisaa(elain4);
     * </pre>
     */
    @SuppressWarnings("unused")
    public Collection<LisattyElain> etsi(int k) {
        Collection<LisattyElain> loytyneet = new ArrayList<LisattyElain>();
        for (LisattyElain elain : this) {
            loytyneet.add(elain);
        }
        return loytyneet;
    }

    /**
     * Päätestiohjelma lisätyille eläimille.
     * @param args
     */
    public static void main(String args[]) {
        LisatytElaimet elaimet = new LisatytElaimet();

        LisattyElain pupsi = new LisattyElain(), musti = new LisattyElain();
        pupsi.rekisteroi();
        pupsi.vastaaPupsi();
        musti.rekisteroi();
        musti.vastaaPupsi();

        try {
            elaimet.lisaa(pupsi);
            elaimet.lisaa(musti);

            System.out.println("============= Eläimet testi =================");

            for (int i = 0; i < elaimet.getMontakoElainta(); i++) {
                LisattyElain elain = elaimet.anna(i);
                System.out.println("Eläin nro: " + i);
                elain.tulosta(System.out);
            }

        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
    }
}