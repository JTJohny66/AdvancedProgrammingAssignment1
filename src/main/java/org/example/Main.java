package org.example;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class Main {

    //Maps for translating Morse to Enlgish and English to Morse
    static final Map<Character, String> ENGLISH_TO_MORSE = new HashMap<>();
    static final Map<String, Character> MORSE_TO_ENGLISH = new HashMap<>();

    //The Map
    static {
        put('A', ".-");    put('B', "-...");  put('C', "-.-.");
        put('D', "-..");   put('E', ".");     put('F', "..-.");
        put('G', "--.");   put('H', "....");  put('I', "..");
        put('J', ".---");  put('K', "-.-");   put('L', ".-..");
        put('M', "--");    put('N', "-.");    put('O', "---");
        put('P', ".--.");  put('Q', "--.-");  put('R', ".-.");
        put('S', "...");   put('T', "-");     put('U', "..-");
        put('V', "...-");  put('W', ".--");   put('X', "-..-");
        put('Y', "-.--");  put('Z', "--..");

        put('0', "-----"); put('1', ".----"); put('2', "..---");
        put('3', "...--"); put('4', "....-"); put('5', ".....");
        put('6', "-...."); put('7', "--..."); put('8', "---..");
        put('9', "----.");

        put('.', ".-.-.-"); put(',', "--..--"); put('?', "..--..");
        put('!', "-.-.--"); put(':', "---..."); put(';', "-.-.-.");
        put('\'', ".----."); put('"', ".-..-."); put('-', "-....-");
        put('/', "-..-.");  put('(', "-.--.");  put(')', "-.--.-");
        put('@', ".--.-."); put('=', "-...-");
    }

    //Copying the map from one to the other reversed.
    private static void put(char english, String morse) {
        ENGLISH_TO_MORSE.put(english, morse);
        MORSE_TO_ENGLISH.put(morse, english);
    }

    public static void main(String[] args) {

        //Question 1 Changing dates from number_month/day/year to name_month day, year
        System.out.println("\n________________\nDate Format\n________________");
        String date = "04/25/1955";
        String newDate = dateFormat(date);
        System.out.println(newDate);

        //Question 2 tokenizing and printing out only the words with b
        String tokenCheck = "Big brown bears wandered across ancient valleys while curious cats slept peacefully beside broken fences and blue birds watched silently from tall trees\n";
        tokenizingOutput(tokenCheck);


        //Question 3
        String testMorse = "hello i am Jonathan! how are you doing today?";
        System.out.println("\n________________\nEnglish to Morse\n________________");
        System.out.println(englishToMorse(testMorse));

        System.out.println("\n________________\nMorse to English\n________________");
        System.out.println(morseToEnglish(englishToMorse(testMorse)));

        //Question 4 tokenizing and breaking up the phone number
        String phoneNumberExample = "(917)338-4198";
        phoneNumberToken(phoneNumberExample);

        //Question 5 generating random sentences

        System.out.println("\n________________\n20 Random Sentences\n________________");
        for (int i = 0; i < 20; i++) {
            System.out.println(randomSentenceGenerator());
        }
    }


    public static String dateFormat(String date) {
        String[] arr =date.split("/");
        switch (Integer.parseInt(arr[0])) {
            case 1:
                arr[0] = "January";
                break;
            case 2:
                arr[0] = "February";
                break;
            case 3:
                arr[0] = "March";
                break;
            case 4:
                arr[0] = "April";
                break;
            case 5:
                arr[0] = "May";
                break;
            case 6:
                arr[0] = "June";
                break;
            case 7:
                arr[0] = "July";
                break;
            case 8:
                arr[0] = "August";
                break;
            case 9:
                arr[0] = "September";
                break;
            case 10:
                arr[0] = "October";
                break;
            case 11:
                arr[0] = "November";
                break;
            case 12:
                arr[0] = "December";
                break;
        }

        return arr[0]+" "+arr[1]+", "+arr[2];
    }

    public static String englishToMorse(String s){
        StringBuilder morseString = new StringBuilder();

        if(s==null) return "";
        for(int i = 0;i< s.length();i++){
            char ch = s.toUpperCase().charAt(i);
                if(Character.isWhitespace(ch)){
                    morseString.append(" / ");
                    continue;
                }
                morseString.append(ENGLISH_TO_MORSE.get(ch)+" ");
        }
        return morseString.toString();
    }

    public static String morseToEnglish(String s){
        StringBuilder englishString = new StringBuilder();
        StringBuilder tempString = new StringBuilder();

        if(s==null) return "";
        for(int i = 0;i< s.length();i++){
            if(Character.isWhitespace(s.charAt(i))){
                if(tempString.length()>=1) {
                    englishString.append(MORSE_TO_ENGLISH.get(tempString.toString()));
                }
                tempString.setLength(0);
                continue;
            }
            if(s.charAt(i) == '/'){
                englishString.append(" ");
                continue;
            }
            tempString.append(s.charAt(i));

        }
        return englishString.toString();
    }

    public static void tokenizingOutput(String s){
        String tokens[] = s.split("\\s+");

        System.out.println("\n________________\nRegular tokenized string\n________________");

        for(int i = 0;i<tokens.length;i++){
            System.out.println(tokens[i]);
        }

        System.out.println("\n________________\nOnly words beginning with B\n________________");

        for(int i = 0;i<tokens.length;i++){
            if(tokens[i].toLowerCase().startsWith("b")){
                System.out.println(tokens[i]);
            }
        }
    }

    public static void phoneNumberToken(String s){
        String tokens[] = s.split("\\)");
        String tokens2[] = tokens[1].split("-");
        System.out.println("\n________________\n Phone Number Tokenizing B\n________________");
        System.out.println("AreaCode: "+tokens[0].substring(1)+"\nPhone Number: "+tokens2[0]+""+tokens2[1]);

    }

    public static String randomSentenceGenerator(){

        String[] article = {
                "the", "a", "one", "some", "any",
                "this", "that", "each", "every", "another"
        };

        String[] noun = {
                "boy", "girl", "dog", "town", "car",
                "cat", "teacher", "student", "child", "bird",
                "river", "street", "house", "city", "park"
        };

        String[] verb = {
                "drove", "jumped", "ran", "walked", "skipped",
                "climbed", "crossed", "followed", "watched", "entered",
                "left", "passed", "reached", "found", "lost"
        };

        String[] preposition = {
                "to", "from", "over", "under", "on",
                "near", "behind", "beside", "through", "across",
                "around", "into", "toward", "within", "outside"
        };


        Random ran = new Random();

        String sentence = article[ran.nextInt(article.length)] + " " +
                noun[ran.nextInt(noun.length)] + " " +
                verb[ran.nextInt(verb.length)] + " " +
                preposition[ran.nextInt(preposition.length)] + " " +
                article[ran.nextInt(article.length)] + " " +
                noun[ran.nextInt(noun.length)];

        sentence = sentence.substring(0, 1).toUpperCase()
                + sentence.substring(1)
                + ".";

        return sentence;
    }


}