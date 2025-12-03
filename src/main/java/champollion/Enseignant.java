package champollion;

import java.util.List;
import java.util.ArrayList;


/**
 * Un enseignant est caractérisé par les informations suivantes : son nom, son adresse email, et son service prévu,
 * et son emploi du temps.
 */
public class Enseignant extends Personne {

    // TODO : rajouter les autres méthodes présentes dans le diagramme UML
    private final List<ServicePrevu> enseignements = new ArrayList<>();
    private final List<Intervention> interventions = new ArrayList<>();

    public Enseignant(String nom, String email) {
        super(nom, email);
    }

    /**
     * Calcule le nombre total d'heures prévues pour cet enseignant en "heures équivalent TD" Pour le calcul : 1 heure
     * de cours magistral vaut 1,5 h "équivalent TD" 1 heure de TD vaut 1h "équivalent TD" 1 heure de TP vaut 0,75h
     * "équivalent TD"
     *
     * @return le nombre total d'heures "équivalent TD" prévues pour cet enseignant, arrondi à l'entier le plus proche
     *
     */
    public int heuresPrevues() {
        // TODO: Implémenter cette méthode
        int total =0;
        for (ServicePrevu s : enseignements) {
            total+=calculerEquivalentTD(s);
        }
        return total;
    }

    /**
     * Calcule le nombre total d'heures prévues pour cet enseignant dans l'UE spécifiée en "heures équivalent TD" Pour
     * le calcul : 1 heure de cours magistral vaut 1,5 h "équivalent TD" 1 heure de TD vaut 1h "équivalent TD" 1 heure
     * de TP vaut 0,75h "équivalent TD"
     *
     * @param ue l'UE concernée
     * @return le nombre total d'heures "équivalent TD" prévues pour cet enseignant, arrondi à l'entier le plus proche
     *
     */
    public int heuresPrevuesPourUE(UE ue) {
        // TODO: Implémenter cette méthode
        int totalUe=0;
        for (ServicePrevu s : enseignements) {
            if (s.getUe().equals(ue)) {
                totalUe+=calculerEquivalentTD(s);
            }
        }
        return totalUe;
    }

    /**
     * Ajoute un enseignement au service prévu pour cet enseignant
     *
     * @param ue l'UE concernée
     * @param volumeCM le volume d'heures de cours magistral
     * @param volumeTD le volume d'heures de TD
     * @param volumeTP le volume d'heures de TP
     */
    public void ajouteEnseignement(UE ue, int volumeCM, int volumeTD, int volumeTP) {
        // TODO: Implémenter cette méthode
        ServicePrevu service = new ServicePrevu(ue, volumeCM, volumeTD, volumeTP);
        enseignements.add(service);
    }

    private int calculerEquivalentTD(ServicePrevu service) {
        double equivalent = (service.getvolumeCM() * 1.5)
            + service.getVolumeTD()
            + (service.getVolumeTP() * 0.75);

        return (int) Math.round(equivalent);
    }

    // On ajoute "throws Exception" pour prévenir qu'une erreur est possible
    public void ajouteIntervention(Intervention intervention) throws Exception {

        // 1. On vérifie s'il reste des heures à planifier pour cette UE et ce type
        int reste = this.resteaplanifier(intervention.getUe(), intervention.getType());

        // 2. Si on essaie d'ajouter plus que ce qu'il reste -> ERREUR
        if (intervention.getDuree() > reste) {
            throw new Exception("Volume horaire dépassé pour cette UE !");
        }

        // 3. Sinon, on ajoute l'intervention normalement
        interventions.add(intervention);
    }

    public int resteaplanifier(UE ue, TypeIntervention type){
        int total=0;
        for (ServicePrevu s : enseignements) {
            if (s.getUe().equals(ue)) {
                switch (type) {
                    case CM:
                        total += s.getvolumeCM();
                        break;
                    case TD:
                        total += s.getVolumeTD();
                        break;
                    case TP:
                        total += s.getVolumeTP();
                        break;
                }
            }
        }

        int heuresPlanifiees = 0;

        for (Intervention i : interventions) {
            if (i.getUe().equals(ue) && i.getType() == type) {
                heuresPlanifiees += i.getDuree();
            }
        }

        return total - heuresPlanifiees;
    }

    public boolean enSousService() {
        return this.heuresPrevues() < 192;
    }




}
