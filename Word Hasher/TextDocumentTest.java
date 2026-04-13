import org.junit.*;
import static org.junit.Assert.*;

public class TextDocumentTest {

    @Test
    public void testEmptyDoc() {
        TextDocument runner = new TextDocument();
        runner.addWord("Hello");
        runner.addWord("Hello");
        runner.addWord("World");

        int n = runner.numUniqueWordsInTable();
        assertEquals("Empty: numUniqueWordsInTable() is wrong", 2, n);

        n = runner.totalNumOfWords();
        assertEquals("Empty: totalNumOfWords() is wrong", 3, n);
    }

    @Test
    public void loadFromFile(){
        TextDocument runner = new TextDocument("kennedy.txt");
        int n = runner.numUniqueWordsInTable();
        assertEquals(514,n);
        assertEquals("kennedy.txt", runner.getFilename());
    }

    @Test
    public void stringFreq(){
        TextDocument runner = new TextDocument();
        runner.loadFromString("test TEst tEST tESt Test");

        assertEquals(5,runner.frequency("test"));
        assertEquals(false, runner.contains("no"));
        assertEquals(true,runner.contains("test"));
        assertEquals(0, runner.frequency(null));
    }

    @Test
    public void fakeFile(){
        TextDocument runner = new TextDocument("fake.txt");
        assertEquals(0,runner.totalNumOfWords());
    }

    @Test
    public void nullWord(){
        TextDocument runner = new TextDocument();
        runner.addWord(null);
        runner.addWord("ew");
        assertEquals(0,runner.totalNumOfWords());
    }
}
