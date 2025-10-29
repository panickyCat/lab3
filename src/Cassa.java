import java.util.ArrayList;
import java.util.List;

public class Cassa {
    private List<Tarif> tarifList;

    public Cassa() {
        tarifList = new ArrayList<>();
    }
    public void addTarif(Tarif tarif){
        tarifList.add(tarif);
    }

    public List<Tarif> getTarifList() {
        return tarifList;
    }
}
