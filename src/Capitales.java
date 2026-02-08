import java.util.HashMap;
import java.util.Map;

public class Capitales {
    private Map<String, String> capitales;

    public Capitales(){
        capitales = new HashMap<>();
        capitales.put("españa", "Madrid");
        capitales.put("portugal", "Lisboa");
        capitales.put("francia", "París");
    }

    public boolean conocePais(String pais){
        return capitales.containsKey(pais.toLowerCase());
    }

    public String getCapital(String pais){
        return capitales.get(pais.toLowerCase());
    }

    public void aprendeCapital(String pais, String capital){
        capitales.put(pais.toLowerCase(), capital);
    }

    public static String capitalizar(String texto){
        if (texto.isEmpty()) {
            return texto;
        }
        return texto.substring(0,1).toUpperCase() + texto.substring(1);
    }
}
