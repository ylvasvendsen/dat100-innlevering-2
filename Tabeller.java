package no.hvl.dat100.tabeller;

public class Tabeller {

    // a) Skriver ut en tabell med heltall til konsollen
    public static void skrivUt (int[] tabell) {

        // Starter med en åpningsklamme for bedre lesbarhet
        System.out.print("[");

        // Går gjennom alle elementene i tabellen
        for (int i = 0; i < tabell.length; i++) {
            System.out.print(tabell[i]);

            // Legger til komma og mellomrom, bortsett fra etter siste element
            if (i < tabell.length - 1) {
                System.out.print(", ");
            }
        }

        // Avslutter med en lukkeklamme og linjeskift
        System.out.println("]");
    }

    // b) Returnerer en tekststreng (String) med innholdet av en tabell i formatet "[x,y,z]"
    public static String tilStreng (int[] tabell) {

        StringBuilder sb = new StringBuilder();

        sb.append("[");

        // Går gjennom tabellen
        for (int i = 0; i < tabell.length; i++) {
            sb.append(tabell[i]);

            // Legger til komma hvis det ikke er siste element
            if (i < tabell.length - 1) {
                sb.append(",");
            }
        }

        sb.append("]");

        return sb.toString();
    }

    // c) Beregner summen av tallene som er lagret i tabellen
    public static int summer (int[] tabell) {

        int sum = 0;

        // Går gjennom tabellen og legger til hvert element i sum
        for (int tall : tabell) {
            sum += tall;
        }

        return sum;
    }

    // d) Returnerer true om tabellen inneholder tallet, false ellers
    public static boolean finnesTall (int[] tabell, int tall) {

        // Går gjennom tabellen
        for (int element : tabell) {
            // Sjekker om gjeldende element er lik søketallet
            if (element == tall) {
                return true; // Tallet funnet
            }
        }

        return false; // Hele tabellen sjekket uten å finne tallet
    }

    // e) Returnerer det første index (posisjon) i tabell som inneholder tallet, og -1 ellers
    public static int posisjonTall (int[] tabell, int tall) {

        // Går gjennom tabellen med indeks i
        for (int i = 0; i < tabell.length; i++) {
            // Sjekker om tallet på indeks i er lik søketallet
            if (tabell[i] == tall) {
                return i; // Første posisjon funnet
            }
        }

        return -1; // Tallet ble ikke funnet
    }

    // f) Returnerer en ny tabell som har de samme elementene som tabell, men i motsatt rekkefølge
    public static int[] reverser(int[] tabell) {

        int n = tabell.length;
        // Oppretter en ny tabell med samme størrelse
        int[] reversertTabell = new int[n];

        // Går gjennom originaltabellen (i) og fyller den nye tabellen (j) baklengs
        for (int i = 0; i < n; i++) {
            // Elementet fra posisjon i i originalen plasseres på posisjon n - 1 - i i den nye tabellen
            reversertTabell[i] = tabell[n - 1 - i];
        }

        return reversertTabell;
    }

    // g) Avgjør om en tabell av heiltal er sortert stigende
    public static boolean erSortert (int[] tabell) {

        // En tom eller énelementstabell regnes som sortert
        if (tabell.length <= 1) {
            return true;
        }

        // Vi trenger bare å sjekke opp til nest siste element
        for (int i = 0; i < tabell.length - 1; i++) {
            // Sjekker om det nåværende elementet er STØRRE enn det neste elementet
            if (tabell[i] > tabell[i + 1]) {
                return false; // Ikke sortert stigende
            }
        }

        return true; // Alle elementer er i stigende rekkefølge
    }

    // h) Returnerer en ny tabell som er sammensetning av de to tabellene
    public static int[] settSammen(int[] tabell1, int[] tabell2) {

        int lengde1 = tabell1.length;
        int lengde2 = tabell2.length;

        // Den nye tabellen får total lengde av de to tabellene
        int[] resultatTabell = new int[lengde1 + lengde2];

        // 1. Kopierer tabell1 inn i resultatTabell
        for (int i = 0; i < lengde1; i++) {
            resultatTabell[i] = tabell1[i];
        }

        // 2. Kopierer tabell2 inn i resultatTabell, starter der tabell1 sluttet
        for (int i = 0; i < lengde2; i++) {
            // Element i fra tabell2 plasseres på indeks lengde1 + i i resultatTabell
            resultatTabell[lengde1 + i] = tabell2[i];
        }

        return resultatTabell;
    }
}