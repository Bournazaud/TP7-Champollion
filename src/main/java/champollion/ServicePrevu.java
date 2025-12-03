package champollion;



public class ServicePrevu {
    private UE Ue;
    private int volumeCM;
    private int volumeTD;
    private int volumeTP;

    public ServicePrevu(UE ue, int volumeCM, int volumeTD, int volumeTP) {
        this.Ue = ue;
        this.volumeCM = volumeCM;
        this.volumeTD = volumeTD;
        this.volumeTP = volumeTP;
    }

    public int getvolumeCM(){
        return volumeCM;
    }

    public int getVolumeTP(){
        return volumeTP;
    }

    public int getVolumeTD(){
        return volumeTD;
    }

    public UE getUe(){
        return Ue;
    }

    public void ajouterHeures(int CM, int TD, int TP){
        volumeCM += CM;
        volumeTD += TD;
        volumeTP += TP;
    }


}
