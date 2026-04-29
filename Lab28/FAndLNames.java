package Lab28;
import java.util.HashMap;
import java.util.Map;


public class FAndLNames {

    protected Map<String, String> hm = new HashMap<>();

    public Map<String, String> createMap(){
        {
            hm.put("Dolgopolov", "Mikhail");
            hm.put("Morozov", "Artyom");
            hm.put("Berezin", "Andrew");
            hm.put("Hudyakov", "Matwey");
            hm.put("Preobrajenskaya", "Elizabeth");
            hm.put("Lebedeva", "Sofia");
            hm.put("Puchkov", "Artyom");
            hm.put("Vetrov", "Mikhail");
            hm.put("Ustyantcev", "Andrew");
        }
        return hm;
    }

    public int sameFName(){
        Map<String, Integer> sfn = new HashMap<>();
        int amount = 0;

        for(var i: hm.values()){
            sfn.put(i, sfn.getOrDefault(i, 0) + 1);
        }

        for(int i: sfn.values()){
            if(i > 1){
                amount += i;
            }
        }

        return amount;
    }

    public int sameLName(){
        Map<String, Integer> sln = new HashMap<>();
        int amount = 0;

        for(var i: hm.keySet()){
            sln.put(i, sln.getOrDefault(i, 0) + 1);
        }

        for(int i: sln.values()){
            if(i > 1){
                amount += i;
            }
        }

        return amount;
    }
}
