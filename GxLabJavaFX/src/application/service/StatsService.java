package application.service;

import java.time.LocalDate;
import java.util.HashMap;

import application.model.Patient;
import javafx.collections.ObservableList;

public class StatsService {

    public static DashboardStats buildDashboard(
            ObservableList<Patient> data
    ) {

        DashboardStats s = new DashboardStats();
	
	

        HashMap<String, Integer> etabPositifs = new HashMap<>();
        HashMap<String, Integer> etabTotal = new HashMap<>();

        HashMap<String, Integer> adressePositifs = new HashMap<>();

        HashMap<String, Integer> bacilloTravail = new HashMap<>();
        HashMap<String, Integer> bacilloPositifs = new HashMap<>();

        int jour = 0;
        int semaine = 0;
        int mois = 0;
        int annee = 0;
        int testsJour = 0;
        int posJour = 0;
        int rrJour = 0;
        int cartouchesJour = 0;
        int cartouchesAnnee = 0;
        int testsMois = 0;
        int posMois = 0;

        int testsAnnee = 0;
        int posAnnee = 0;

        LocalDate today = LocalDate.now();

        for (Patient p : data) {

            String etab = p.getEtablissement();
            String adr = p.getAdresse();

            String bacillo1 = p.getNomBacillo1();
            String bacillo2 = p.getNomBacillo2();

            boolean positif = StatsService.isPositive(p.getResultat1()) || StatsService.isPositive(p.getResultat2());

            if (etab != null && !etab.isEmpty()) {
                etabTotal.put(etab, etabTotal.getOrDefault(etab, 0) + 1);

                if (positif) {
                    etabPositifs.put(etab, etabPositifs.getOrDefault(etab, 0) + 1);
                }
            }

            if (adr != null && !adr.isEmpty() && positif) {
                adressePositifs.put(adr, adressePositifs.getOrDefault(adr, 0) + 1);
            }

            if (bacillo1 != null && !bacillo1.isEmpty()) {
                bacilloTravail.put(bacillo1, bacilloTravail.getOrDefault(bacillo1, 0) + 1);
                String bac1 = p.getNomBacillo1();
                String bac2 = p.getNomBacillo2();

                if (StatsService.isRealPositive(p.getResultat1())) {

                    bacilloPositifs.put(
                            bac1,
                            bacilloPositifs.getOrDefault(bac1, 0) + 1
                    );
                }

                if (StatsService.isRealPositive(p.getResultat2())) {

                    bacilloPositifs.put(
                            bac2,
                            bacilloPositifs.getOrDefault(bac2, 0) + 1
                    );
                }
                if (StatsService.isPositive(p.getResultat1())) {
                    bacilloPositifs.put(bacillo1, bacilloPositifs.getOrDefault(bacillo1, 0) + 1);
                }
            }

            if (bacillo2 != null && !bacillo2.isEmpty()) {
                bacilloTravail.put(bacillo2, bacilloTravail.getOrDefault(bacillo2, 0) + 1);
                if (StatsService.isPositive(p.getResultat2())) {
                    bacilloPositifs.put(bacillo2, bacilloPositifs.getOrDefault(bacillo2, 0) + 1);
                }
            }

            try {
                String d = p.getDate();

                if (d != null && d.length() >= 10) {
                    LocalDate patientDate = LocalDate.of(
                            Integer.parseInt(d.substring(6, 10)),
                            Integer.parseInt(d.substring(3, 5)),
                            Integer.parseInt(d.substring(0, 2))
                    );

                    if (patientDate.equals(today)) {

                        jour++;

                        boolean r1 = p.getResultat1() != null
                                && !p.getResultat1().isEmpty()
                                && !p.getResultat1().equals("--------------");

                        boolean r2 = p.getResultat2() != null
                                && !p.getResultat2().isEmpty()
                                && !p.getResultat2().equals("--------------");

                        if (r1) {

                            testsJour++;

                            if (StatsService.isPositive(p.getResultat1())
                                    || StatsService.isRR(p.getResultat1())
                                    || StatsService.isNegative(p.getResultat1())
                                    || StatsService.isError(p.getResultat1())
                                    || StatsService.isInvalid(p.getResultat1())) {

                                cartouchesJour++;
                            }

                            if (StatsService.isPositive(p.getResultat1()))
                                posJour++;

                            if (StatsService.isRR(p.getResultat1()))
                                rrJour++;
                        }

                        if (r2) {

                            testsJour++;

                            if (StatsService.isPositive(p.getResultat2())
                                    || StatsService.isRR(p.getResultat2())
                                    || StatsService.isNegative(p.getResultat2())
                                    || StatsService.isError(p.getResultat2())
                                    || StatsService.isInvalid(p.getResultat2())) {

                                cartouchesJour++;
                            }

                            if (StatsService.isPositive(p.getResultat2()))
                                posJour++;

                            if (StatsService.isRR(p.getResultat2()))
                                rrJour++;
                        }
                    }
                    if (!patientDate.isBefore(today.minusDays(7))) semaine++;
                    if (patientDate.getMonthValue() == today.getMonthValue()
                            && patientDate.getYear() == today.getYear()) {

                        mois++;

                        if (p.getResultat1() != null
                                && !p.getResultat1().equals("--------------")
                                && !p.getResultat1().isEmpty()) {

                            testsMois++;

                            if (StatsService.isPositive(p.getResultat1()))
                                posMois++;
                        }

                        if (p.getResultat2() != null
                                && !p.getResultat2().equals("--------------")
                                && !p.getResultat2().isEmpty()) {

                            testsMois++;

                            if (StatsService.isPositive(p.getResultat2()))
                                posMois++;
                        }
                    }
                    if (patientDate.getYear() == today.getYear()) {

                        annee++;
                        
                        if (isUsableCartridge(p.getResultat1())) cartouchesAnnee++;
                        if (isUsableCartridge(p.getResultat2())) cartouchesAnnee++;

                        if (p.getResultat1() != null
                                && !p.getResultat1().equals("--------------")
                                && !p.getResultat1().isEmpty()) {

                            testsAnnee++;

                            if (StatsService.isPositive(p.getResultat1()))
                                posAnnee++;
                        }

                        if (p.getResultat2() != null
                                && !p.getResultat2().equals("--------------")
                                && !p.getResultat2().isEmpty()) {

                            testsAnnee++;

                            if (StatsService.isPositive(p.getResultat2()))
                                posAnnee++;
                        }
                    }
                }

            } catch (Exception ex) {
            }
        }

        String bestEtab = "-";
        double bestRate = 0;

        for (String etab : etabTotal.keySet()) {
            int total = etabTotal.get(etab);
            int pos = etabPositifs.getOrDefault(etab, 0);

            if (total >= 5) {
                double rate = pos * 100.0 / total;

                if (rate > bestRate) {
                    bestRate = rate;
                    bestEtab = etab;
                }
            }
        }

       
        
        
        double txJour = 0;
        double txMois = 0;
        double txAnnee = 0;

        if (testsJour > 0)
            txJour = posJour * 100.0 / testsJour;

        if (testsMois > 0)
            txMois = posMois * 100.0 / testsMois;

        if (testsAnnee > 0)
            txAnnee = posAnnee * 100.0 / testsAnnee;

     
    
    
    s.topEtabPositivite =
            bestEtab + " (" + String.format("%.1f", bestRate) + " %)";

    s.topEtabCas = getTopKey(etabPositifs);
    s.topAdresse = getTopKey(adressePositifs);

    s.jour = String.valueOf(jour);
    s.semaine = String.valueOf(semaine);
    s.mois = String.valueOf(mois);
    s.annee = String.valueOf(annee);

    s.testsJour = String.valueOf(testsJour);
    s.posJour = String.valueOf(posJour);
    s.rrJour = String.valueOf(rrJour);
    s.cartouchesJour = String.valueOf(cartouchesJour);
    s.cartouchesAnnee = String.valueOf(cartouchesAnnee);

    s.topBacilloTravail = getTopKey(bacilloTravail);
    s.topBacilloPositif = getTopKey(bacilloPositifs);

    s.txJour = String.format("%.1f %%", txJour);
    s.txMois = String.format("%.1f %%", txMois);
    s.txAnnee = String.format("%.1f %%", txAnnee);

    return s;
    }


	private static String getTopKey(HashMap<String, Integer> map) {
	
	    String best = "-";
	    int max = 0;
	
	    for (String key : map.keySet()) {
	
	        int val = map.get(key);
	
	        if (val > max) {
	            max = val;
	            best = key + " (" + val + ")";
	        }
	    }
	
	    return best;
	}
    
    

    public static boolean isPositive(String r) {

        if (r == null) return false;

        r = r.toLowerCase();

        return r.contains("t(trace)")
                || r.contains("t(tres bas)")
                || r.contains("t(bas)")
                || r.contains("t(moyen)")
                || r.contains("t(eleve)")
                || r.contains("mtb dét")
                || r.contains("mtb detect")
                ;
    }

    public static boolean isRealPositive(String r) {

        if (r == null) return false;

        return isPositive(r) || isRR(r);
    }

    public static boolean isNegative(String r) {

        if (r == null) return false;

        r = r.toLowerCase().trim();

        return r.startsWith("n ")
                || r.startsWith("n:")
                || r.startsWith("n :")
                || r.contains("mtb non détect")
                || r.contains("mtb non detect");
    }

    public static boolean isRR(String r) {

        if (r == null) return false;

        r = r.toLowerCase().trim();

        return r.startsWith("rr")
                || r.contains(" rif détect")
                || r.contains(" rif detect")
                || r.contains("rés. à la rif détectée")
                || r.contains("res. a la rif detectee");
    }

    public static boolean isError(String r) {

        if (r == null) return false;

        r = r.toLowerCase().trim();

        return r.startsWith("e ")
                || r.startsWith("e:")
                || r.startsWith("e :")
                || r.contains("erreur")
                || r.contains("error");
    }
    public static boolean isNonRecu(String r) {

        if (r == null) return false;

        r = r.toLowerCase().trim();

        return r.contains("non reçu")
                || r.contains("non recu");
    }
    
    public static boolean isEnAttente(String dateRec, String resultat) {

        boolean hasReception =
                dateRec != null &&
                !dateRec.trim().isEmpty();

        boolean noResult =
                resultat == null
                || resultat.trim().isEmpty()
                || resultat.equals("--------------")
                || resultat.equals("Aucun résultat");

        return hasReception && noResult;
    }

    public static boolean isInvalid(String r) {

        if (r == null) return false;

        r = r.toLowerCase().trim();

        return r.startsWith("i ")
                || r.startsWith("i:")
                || r.startsWith("i :")
                || r.contains("invalide");
    }
    
    
    public static boolean isUsableCartridge(String r) {
        return isPositive(r)
                || isRR(r)
                || isNegative(r)
                || isError(r)
                || isInvalid(r);
    }

    public static int[] countResult(String r) {

        int[] c = new int[7];

        if (r == null || r.trim().isEmpty() || r.equals("--------------")) {
            return c;
        }

        c[0]++;

        if (isRR(r)) {
            c[1]++;
            c[2]++;
        } else if (isPositive(r)) {
            c[1]++;
        } else if (isNegative(r)) {
            c[3]++;
        } else if (isError(r)) {
            c[4]++;
        } else if (isInvalid(r)) {
            c[5]++;
        } else if (r.contains("Non Reçu") || r.contains("Non Recu")) {
            c[6]++;
        }

        return c;
    }
    

    
    
}

