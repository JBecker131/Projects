import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;

public class TextDocument {

    private String fileName;
    private HashMap<String, Integer> hashTable;
    private int numUniqueWords = 0;
    private int numTotalWords = 0;

    public TextDocument()
    {
        this.hashTable = new HashMap<>();
        loadFromString(" ");
    }

    public TextDocument(String fileName) 
    {
        this.fileName = fileName;
        this.hashTable = new HashMap<>();
        loadFromFile(fileName);
    }

    public String getFilename() {
        return fileName;
    }

    public boolean loadFromFile(String fileName)
    {
        try {
            this.fileName = fileName;
            java.util.List<String> lines = Files.readAllLines(Paths.get(fileName));
            StringBuilder k = new StringBuilder();
            for (String line : lines) {
                k.append(line).append(" ");
            }
            return loadFromString(k.toString().trim());
        } catch (IOException e) {
            return loadFromString("");
        }
    }

    public boolean loadFromString(String data)
    {
        String[] words = data.split("\\W+");
        for(String word: words){
            addWord(word);
        }
        return true;
    }

    public int frequency(String w) {
        if(w==null) return 0;
        String check = w.toLowerCase().trim();
        return hashTable.getOrDefault(check,0);
    }

    public void addWord(String w)
    {
        if(w != null){
            String word = (w.trim()).toLowerCase();
            if(word.length()>2){
                if(hashTable.containsKey(word)){
                    hashTable.put(word,hashTable.get(word) + 1);
                }
                else{
                    hashTable.put(word,1);
                    numUniqueWords++;
                }
                numTotalWords++;
            }
        }
    }

    public boolean contains(String w) {
        return hashTable.containsKey(w.toLowerCase().trim());
    }

    public int numUniqueWordsInTable() {
        return numUniqueWords;
    }

    public int totalNumOfWords() {
        return numTotalWords;
    }
}
