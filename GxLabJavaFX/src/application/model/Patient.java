package application.model;

public class Patient {

    private int id;
    private String date, nom, prenom, age, sexe, telephone, adresse, etablissement;
    private String dejaTuberculeux, irv, diagnostic, numLat, moisTraitement;
    private String resultat1, date1, resultat2, date2, remarque;
    private String qualiteCrachat1, nature, dateReception1, dateTransmission1, nomBacillo1;
    private String qualiteCrachat2, nature2, dateReception2, dateTransmission2, nomBacillo2;

    public Patient(int id, String date, String nom, String prenom, String age, String sexe,
                   String telephone, String adresse, String etablissement,
                   String dejaTuberculeux, String irv, String diagnostic,
                   String numLat, String moisTraitement,
                   String resultat1, String date1, String resultat2, String date2, String remarque,
                   String qualiteCrachat1, String nature, String dateReception1,
                   String dateTransmission1, String nomBacillo1,
                   String qualiteCrachat2, String nature2, String dateReception2,
                   String dateTransmission2, String nomBacillo2) {

        this.id = id;
        this.date = date;
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
        this.sexe = sexe;
        this.telephone = telephone;
        this.adresse = adresse;
        this.etablissement = etablissement;
        this.dejaTuberculeux = dejaTuberculeux;
        this.irv = irv;
        this.diagnostic = diagnostic;
        this.numLat = numLat;
        this.moisTraitement = moisTraitement;
        this.resultat1 = resultat1;
        this.date1 = date1;
        this.resultat2 = resultat2;
        this.date2 = date2;
        this.remarque = remarque;
        this.qualiteCrachat1 = qualiteCrachat1;
        this.nature = nature;
        this.dateReception1 = dateReception1;
        this.dateTransmission1 = dateTransmission1;
        this.nomBacillo1 = nomBacillo1;
        this.qualiteCrachat2 = qualiteCrachat2;
        this.nature2 = nature2;
        this.dateReception2 = dateReception2;
        this.dateTransmission2 = dateTransmission2;
        this.nomBacillo2 = nomBacillo2;
    }

    public int getId() { return id; }
    public String getDate() { return date; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getAge() { return age; }
    public String getSexe() { return sexe; }
    public String getTelephone() { return telephone; }
    public String getAdresse() { return adresse; }
    public String getEtablissement() { return etablissement; }
    public String getDejaTuberculeux() { return dejaTuberculeux; }
    public String getIrv() { return irv; }
    public String getDiagnostic() { return diagnostic; }
    public String getNumLat() { return numLat; }
    public String getMoisTraitement() { return moisTraitement; }
    public String getResultat1() { return resultat1; }
    public String getDate1() { return date1; }
    public String getResultat2() { return resultat2; }
    public String getDate2() { return date2; }
    public String getRemarque() { return remarque; }
    public String getQualiteCrachat1() { return qualiteCrachat1; }
    public String getNature() { return nature; }
    public String getDateReception1() { return dateReception1; }
    public String getDateTransmission1() { return dateTransmission1; }
    public String getNomBacillo1() { return nomBacillo1; }
    public String getQualiteCrachat2() { return qualiteCrachat2; }
    public String getNature2() { return nature2; }
    public String getDateReception2() { return dateReception2; }
    public String getDateTransmission2() { return dateTransmission2; }
    public String getNomBacillo2() { return nomBacillo2; }
    
    private String sourceDb;

    public String getSourceDb() {
        return sourceDb;
    }

    public void setSourceDb(String sourceDb) {
        this.sourceDb = sourceDb;
    }
}