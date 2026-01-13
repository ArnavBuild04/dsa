package basics;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexPractice {

    public static void main(String[] args){
        RegexPractice regexPractice = new RegexPractice();
        regexPractice.parseLog("User:Arnav ##Err:404## Email:arnav@gmail.com $$ User:JohnDoe ##Err:500## Email:john.doe@tech.net&& ");
    }


    private void parseLog(String log){

        String regex = "User:([a-zA-Z0-9]+).*?Email:([\\w.@&]+)";

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(log);

        while(matcher.find()){
            String user = matcher.group(1);
            String email = matcher.group(2);
            Map<Integer,Integer> mpp = new HashMap<>();
            System.out.println("Username from the log : " + user + " and email from the log : " + email);
        }
    }


}
