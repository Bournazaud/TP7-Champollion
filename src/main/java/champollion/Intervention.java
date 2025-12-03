package champollion;

public class Intervention {
    private UE ue;
    private TypeIntervention type;
    private int duree; // Durée en heures
    private String date;

    // Constructeur
    public Intervention(UE ue, TypeIntervention type, int duree, String date) {
        this.ue = ue;
        this.type = type;
        this.duree = duree;
        this.date = date;
    }

    // Getters
    public UE getUe() {
        return ue;
    }

    public TypeIntervention getType() {
        return type;
    }

    public int getDuree() {
        return duree;
    }

    public String getDate() {
        return date;
    }
}
