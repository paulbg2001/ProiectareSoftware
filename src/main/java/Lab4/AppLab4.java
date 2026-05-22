package Lab4;
import java.util.HashMap;
import java.util.Map;

public class AppLab4 {
    static void main() {
        HashMap<String, Integer> varste = new HashMap<>();
        varste.put("Ioan", 21);
        varste.put("Maria", 22);
        varste.put("Victor", 20);
        varste.put("Simina", 20);
        varste.put("Marius", 21);
        varste.put("Mihai", 21);
        varste.put("Daniela", 23);
        Map<String, String> adrese = Map.of("Ioan", "Sibiu", "Maria", "Bucuresti", "Victor", "Cluj","Simina", "Alba-Iulia","Marius", "Medias", "Mihai", "Cisnadie","Daniela", "Sibiu");
        System.out.println("Continut initial varste: " + varste);
        varste.put("Vlad", 19);
        varste.put("Iulia", 19);
        System.out.println("Continut varste dupa adaugare: " + varste);
        HashMap<String, Tineri> tineri = new HashMap<>();
        for (Map.Entry<String, Integer> entry : varste.entrySet()) {
            String nume = entry.getKey();
            int varsta = entry.getValue();
            String adresa = adrese.get(nume);
            Tineri tanarNou = new Tineri(nume, varsta, adresa);
            tineri.put(nume, tanarNou);
        }
        System.out.println("Continutul instantei tineri: ");
        System.out.println(tineri);
    }
}
