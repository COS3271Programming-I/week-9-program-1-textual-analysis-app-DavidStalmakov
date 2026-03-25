package projectdavid;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

///// File reader program
public class MyClass {

    public static void main(String[] args) throws FileNotFoundException {
    	String fileName = "C:\\Users\\david\\OneDrive\\Documents\\sample.txt";
    	File file = new File(fileName);
    	Scanner input = new Scanner(file);
    	
    	int letterCount = 0;
    	int wordCount = 0;
    	int sentenceCount = 0; 
    	
    	while (input.hasNextLine()) {
    		String line = input.nextLine();
    		
    		for (int i = 0; i < line.length(); i++) {
    			char c = line.charAt(i);
    			if (Character.isLetter(c)) {
    				letterCount++;
    			}
    			if (c == '.' || c == '!' || c == '?') {
    				sentenceCount++;
    			}
    		}
    		line = line.trim();
    		if (!line.isEmpty()) {
    			int spaces = 0;
    			for (int i = 0; i < line.length(); i++) {
    				if (line.charAt(i) == ' ') {
    					spaces++;
    				}
    			}
    			wordCount += spaces + 1;
    		}
    	}
    	input.close();
    	
    	double avgLettersPerWord = (wordCount == 0) ? 0.0 : (double) letterCount / wordCount;
    	double avgWordsPerSentence = (sentenceCount == 0) ? 0.0 : (double) wordCount / sentenceCount;
    	avgLettersPerWord = Math.round(avgLettersPerWord * 10.0) /10.0;
    	avgWordsPerSentence = Math.round(avgWordsPerSentence * 10.0) / 10.0;
    	
    	System.out.println("Number of Letters: " + letterCount);
    	System.out.println("Number of wrods: " + wordCount);
    	System.out.println("Number of sentences: " + sentenceCount);
    	System.out.println("Average letters per word: " + avgLettersPerWord);
    	System.out.println("Average words per sentence: " + avgWordsPerSentence);
    	
    }
}
