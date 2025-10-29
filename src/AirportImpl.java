import java.util.List;

public class AirportImpl implements Airport {
    private final Cassa cassa;
    public AirportImpl(Cassa cassa){
        this.cassa = cassa;
    }
    @Override
    public void addTarif(Tarif tarif) {
        cassa.addTarif(tarif);
    }

    @Override
    public Tarif getMaxDestination(List<Tarif> tarifList) {
        double currentMax = 0;
        Tarif max = null;
        for (Tarif tarif : tarifList) {
            if(currentMax < tarif.getPrice() ) {
                currentMax = tarif.getPrice();
                max = tarif;
            }
        }
        return max;
    }
}
