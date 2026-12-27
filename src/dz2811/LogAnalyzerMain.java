package dz2811;

public class LogAnalyzerMain {
    public static void main(String[] args) {
        String s = "[2026-11-21 09:15:32] INFO User ivan logged in from 192.168.1.10\n" +
                "[2026-11-21 09:18:04] WARN Login failed for user maria from 10.0.0.25\n" +
                "[2026-11-21 09:22:47] ERROR Database connection timeout after 5000 ms\n" +
                "[2026-11-21 10:01:11] INFO User pavel logged in from 172.16.0.4\n" +
                "[2026-11-21 10:03:59] WARN Login failed for user ivan from 192.168.1.10\n" +
                "[2026-11-21 10:07:22] INFO User maria logged in from 10.0.0.25";

        LogAnalyzer logAnalyzer = new LogAnalyzer(s);

        // выдать на экран все различные даты
        System.out.println("dates:");
        String[] dates = logAnalyzer.getAllDates();
        for(String date : dates) {
            System.out.println(date);
        }

        // выдать на экран все различные времена
        System.out.println("times:");
        String[] times = logAnalyzer.getAllTimes();
        for(String time : times) {
            System.out.println(time);
        }

        // выдать на экран все различные встречающиеся IP-адреса
        System.out.println("IP addresses:");
        String[] ipAddresses = logAnalyzer.getAllIpAddresses();
        for(String ip : ipAddresses) {
            System.out.println(ip);
        }

        // выдать на экран все различные встречающиеся логины
        System.out.println("Logins:");
        String[] logins = logAnalyzer.getAllUsernames();
        for(String login : logins) {
            System.out.println(login);
        }

        // выдать на экран все сообщения об ошибках (сообщения типа ERROR)
        System.out.println("ERROR messages:");
        String[] errorMessages = logAnalyzer.getErrorMessages();
        for(String errorMessage : errorMessages) {
            System.out.println(errorMessage);
        }

        // сколько сообщений типа WARN
        System.out.println("WARN: " + logAnalyzer.countWarnings());

        // сколько сообщений типа ERROR
        System.out.println("ERROR: " + logAnalyzer.countErrors());

        // сколько упоминаний логина конкретного пользователя
        String login = "ivan";
        System.out.println("count of login '" + login + "': " + logAnalyzer.countLoginsByUser(login));
    }
}
