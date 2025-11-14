package no.hvl.dat100.matriser;

public class Matriser {

    // a) Skriver ut matrisen til konsollen
    public static void skrivUt(int[][] matrise) {

        // Går gjennom radene
        for (int i = 0; i < matrise.length; i++) {
            // Går gjennom kolonnene i den gjeldende raden
            for (int j = 0; j < matrise[i].length; j++) {
                // Skriver ut elementet med fire tegn bredde for penere justering
                System.out.printf("%4d", matrise[i][j]);
            }
            System.out.println(); // Ny linje etter hver rad
        }
    }

    // b) Returnerer matrisen som en formelert streng
    public static String tilStreng(int[][] matrise) {

        StringBuilder sb = new StringBuilder();
        sb.append("{\n");

        // Ytre løkke for radene
        for (int i = 0; i < matrise.length; i++) {
            sb.append("  {");

            // Indre løkke for kolonnene
            for (int j = 0; j < matrise[i].length; j++) {
                sb.append(matrise[i][j]);

                // Legger til komma hvis det IKKE er siste element i raden
                if (j < matrise[i].length - 1) {
                    sb.append(", ");
                }
            }

            sb.append("}");

            // Legger til komma og linjeskift hvis det IKKE er siste rad
            if (i < matrise.length - 1) {
                sb.append(",\n");
            } else {
                sb.append("\n"); // Bare linjeskift på siste rad
            }
        }

        sb.append("}"); // Avsluttende klamme

        return sb.toString();
    }

    // c) Multipliserer alle elementer i matrisen med et gitt tall (skalering)
    public static int[][] skaler(int tall, int[][] matrise) {

        // Sjekk for tom matrise
        if (matrise.length == 0 || matrise[0].length == 0) {
            return new int[0][0];
        }

        // Oppretter en ny matrise for resultatet med samme dimensjoner
        int antallRader = matrise.length;
        int antallKolonner = matrise[0].length;
        int[][] resultat = new int[antallRader][antallKolonner];

        for (int i = 0; i < antallRader; i++) {
            for (int j = 0; j < antallKolonner; j++) {
                // Skalering
                resultat[i][j] = matrise[i][j] * tall;
            }
        }

        return resultat;
    }

    // d) Sjekker om to matriser er identiske
    public static boolean erLik(int[][] a, int[][] b) {

        // 1. Sjekk om de har samme antall rader
        if (a.length != b.length) {
            return false;
        }

        // Går gjennom radene
        for (int i = 0; i < a.length; i++) {

            // 2. Sjekk om radene har samme antall kolonner
            if (a[i].length != b[i].length) {
                return false;
            }

            // 3. Sjekk om elementene er like
            for (int j = 0; j < a[i].length; j++) {
                if (a[i][j] != b[i][j]) {
                    return false;
                }
            }
        }

        // Hvis ingen forskjeller ble funnet, er de like
        return true;
    }

    // e) Speiler matrisen langs diagonalen (transponerer)
    public static int[][] speile(int[][] matrise) {

        // Krever minst én rad og kolonne
        if (matrise.length == 0 || matrise[0].length == 0) {
            return new int[0][0];
        }

        // Bytter rader og kolonner i dimensjonene
        int antallRader = matrise.length;
        int antallKolonner = matrise[0].length;

        int[][] resultat = new int[antallKolonner][antallRader];

        for (int i = 0; i < antallRader; i++) {
            for (int j = 0; j < antallKolonner; j++) {
                // Speiling: (i, j) i originalen blir (j, i) i resultatet
                resultat[j][i] = matrise[i][j];
            }
        }

        return resultat;
    }

    // f) Multipliserer to matriser (A * B)
    public static int[][] multipliser(int[][] a, int[][] b) {

        // Kontroll av dimensjoner for multiplikasjon
        // Kolonner i A (a[0].length) må være lik rader i B (b.length)
        if (a.length == 0 || a[0].length == 0 || b.length == 0 || b[0].length == 0) {
            return new int[0][0];
        }

        if (a[0].length != b.length) {
            throw new IllegalArgumentException("Antall kolonner i A må være lik antall rader i B for multiplikasjon.");
        }

        int raderA = a.length;
        int kolonnerA = a[0].length; // Lik raderB
        int kolonnerB = b[0].length;

        // Resultatmatrisen får dimensjonen [rader i A][kolonner i B]
        int[][] resultat = new int[raderA][kolonnerB];

        // i: Radindeks for resultatmatrisen (og A)
        for (int i = 0; i < raderA; i++) {
            // j: Kolonneindeks for resultatmatrisen (og B)
            for (int j = 0; j < kolonnerB; j++) {

                int sum = 0;
                // k: Indeks for elementene som multipliseres og summeres
                for (int k = 0; k < kolonnerA; k++) {
                    // Matrisemultiplikasjonsformelen: C[i][j] = Sum(A[i][k] * B[k][j])
                    sum += a[i][k] * b[k][j];
                }

                resultat[i][j] = sum;
            }
        }

        return resultat;
    }
}
