package problema1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DictionaryImpl implements Dictionary{

    private HashMap<String, List<String>> dictionary;

    public DictionaryImpl(){
        dictionary = new HashMap<>();
    }

    @Override
    public void defineWord(String word, String definition){
        if(!dictionary.containsKey(word)){
            dictionary.put(word, new ArrayList<>());
        }
        dictionary.get(word).add(definition);
    }

    @Override
    public List<String> getDefinitions(String word) throws NotDefinedException{
        if(!dictionary.containsKey(word)){
            throw new NotDefinedException("No incluida en diccionario");
        }
        return dictionary.get(word);
    }
}
