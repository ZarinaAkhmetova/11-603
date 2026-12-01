package dz2811;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LogAnalyzer {
    private final String log;

    public LogAnalyzer(String log) {
        this.log = log;
    }

    public String[] getAllDates() {
        Matcher matcher = Pattern.compile("\\d{4}-\\d{2}-\\d{2}").matcher(log);
        ArrayList<String> list = new ArrayList<>();
        while (matcher.find()) {
            String date = matcher.group(0);
            if (!list.contains(date)) {
                list.add(date);
            }
        }
        String[] arr = new String[list.size()];
        list.toArray(arr);
        return arr;
    }

    public String[] getAllTimes() {
        Matcher matcher = Pattern.compile("\\d{2}:\\d{2}:\\d{2}").matcher(log);
        ArrayList<String> list = new ArrayList<>();
        while (matcher.find()) {
            String time = matcher.group(0);
            if (!list.contains(time)) {
                list.add(time);
            }
        }
        String[] arr = new String[list.size()];
        list.toArray(arr);
        return arr;
    }

    public String[] getAllIpAddresses() {
        Matcher matcher = Pattern.compile("\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}").matcher(log);
        ArrayList<String> list = new ArrayList<>();
        while (matcher.find()) {
            String ip = matcher.group(0);
            if (!list.contains(ip)) {
                list.add(ip);
            }
        }
        String[] arr = new String[list.size()];
        list.toArray(arr);
        return arr;
    }

    public String[] getAllUsernames() {
        Matcher matcher = Pattern.compile("(User|user)( )(\\w+)").matcher(log);
        ArrayList<String> list = new ArrayList<>();
        while (matcher.find()) {
            String login = matcher.group(3);
            if (!list.contains(login)) {
                list.add(login);
            }
        }
        String[] arr = new String[list.size()];
        list.toArray(arr);
        return arr;
    }

    public String[] getErrorMessages() {
        ArrayList<String> list = new ArrayList<>();
        String[] parts = log.split("\n");
        for (String s : parts) {
            String content = s.substring(s.indexOf("]") + 1).trim();
            if (content.startsWith("ERROR")) {
                list.add(s);
            }
        }
        String[] result = new String[list.size()];
        list.toArray(result);
        return result;
    }

    public int countWarnings() {
        int count = 0;
        String[] parts = log.split("\n");
        for(String s : parts) {
            String content = s.substring(s.indexOf("]") + 1).trim();
            if (content.startsWith("WARN")) {
                ++count;
            }
        }
        return count;
    }

    public int countErrors() {
        int count = 0;
        String[] parts = log.split("\n");
        for(String s : parts) {
            String content = s.substring(s.indexOf("]") + 1).trim();
            if (content.startsWith("ERROR")) {
                ++count;
            }
        }
        return count;
    }

    public int countLoginsByUser(String username) {
        String[] parts = log.split("User " + username + " | user " + username);
        return parts.length - 1;
    }

    // ***********************

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o == null || !o.getClass().equals(this.getClass())) {
            return false;
        }
        LogAnalyzer other = (LogAnalyzer)o;
        return log.equals(other.log);
    }

    @Override
    public int hashCode() {
        return log.hashCode();
    }

    @Override
    public String toString() {
        return new String("logAnalyser. String: " + log);
    }
}
