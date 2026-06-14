package Senai_LLP_Email.src;
import java.util.HashSet;
import java.util.Set;

public class Main {

    public static int numUniqueEmails(String[] emails) {

        Set<String> emailsUnicos = new HashSet<>();

        for (String email : emails) {

            String[] partes = email.split("@");

            String local = partes[0];
            String dominio = partes[1];

            int indiceMais = local.indexOf('+');

            if (indiceMais != -1) {
                local = local.substring(0, indiceMais);
            }

            local = local.replace(".", "");

            emailsUnicos.add(local + "@" + dominio);
        }

        return emailsUnicos.size();
    }

    public static void main(String[] args) {

        String[] emails1 = {
                "test.email+alex@leetcode.com",
                "test.e.mail+bob.cathy@leetcode.com",
                "testemail+david@lee.tcode.com"
        };

        System.out.println(numUniqueEmails(emails1)); // 2

        String[] emails2 = {
                "a@leetcode.com",
                "b@leetcode.com",
                "c@leetcode.com"
        };

        System.out.println(numUniqueEmails(emails2)); // 3
    }
}