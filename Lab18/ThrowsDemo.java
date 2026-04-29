package Lab18;

public class ThrowsDemo {
    public String getInfoAboutKey(String key){
        if(key == null || key.trim().isEmpty()){
            throw new NullPointerException("null key");
        }
        return "Key not null";
    }
}
