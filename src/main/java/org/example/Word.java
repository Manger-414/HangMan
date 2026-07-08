package org.example;

import org.example.util.Dictionary;

public class Word {
    private final String word;
    private StringBuilder wordImage;

    public Word() {
        this.word = Dictionary.getWord();
        this.wordImage = new StringBuilder();
        buildWordImage();
    }

    public String getWord() {
        return word;
    }

    public void buildWordImage(){
        wordImage.append("_".repeat(word.length()));
    }

    public String getCurrentWordImage(){
        return wordImage.toString();
    }

    public boolean isWordDontFind() {
        return wordImage.toString().contains("_");
    }

    public boolean checkAndChange(String ans) {
        if (word.contains(ans.toLowerCase())){
            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == ans.charAt(0)){
                    wordImage.replace(i, i+1, ans);
                }
            }
            return true;
        } else {
            return false;
        }
    }
}
