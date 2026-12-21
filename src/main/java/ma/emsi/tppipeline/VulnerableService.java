package ma.emsi.tppipeline;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Random;

/**
 * Service contenant volontairement plusieurs vulnérabilités et mauvaises pratiques
 * pour l'analyse SAST avec SonarQube (TP DevOps).
 */
public class VulnerableService {

    // Vulnérabilité : identifiants codés en dur (Hardcoded Credentials)
    private static final String DB_URL = "jdbc:mysql://localhost:3306/emsi_db";
    private static final String DB_USER = "admin";
    private static final String DB_PASSWORD = "AdminPassword123!";
    private static final String API_SECRET = "api_secret_token_987654321";

    private final Random insecureRandom = new Random();

    // Vulnérabilité : Injection SQL via concaténation directe
    public boolean authenticateUser(String username, String password) {
        String query = "SELECT * FROM users WHERE username = '" + username
                + "' AND password = '" + password + "'";
        try {
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            return rs.next();
        } catch (SQLException e) {
            // Mauvaise pratique : affichage brut de la stack trace
            e.printStackTrace();
        }
        return false;
    }

    // Vulnérabilité : Cross-Site Scripting (XSS) réfléchi sans échappement HTML
    public void renderWelcomePage(PrintWriter out, String userName) {
        String html = "<html><body><h1>Bienvenue " + userName + "</h1></body></html>";
        out.println(html);
    }

    // Vulnérabilité : Injection de commande OS
    public Process executeUserCommand(String directory) throws IOException {
        return Runtime.getRuntime().exec("ls -la " + directory);
    }

    // Vulnérabilité : Path Traversal (accès fichier non validé)
    public String readUserFile(String fileName) {
        File file = new File("/var/app/uploads/" + fileName);
        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        } catch (IOException e) {
            // Mauvaise pratique : bloc catch vide
        }
        return content.toString();
    }

    // Vulnérabilité : Algorithme de hachage faible (MD5)
    public String hashPasswordWeak(String input) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance("MD5");
        byte[] digest = md.digest(input.getBytes());
        StringBuilder hex = new StringBuilder();
        for (byte b : digest) {
            hex.append(String.format("%02x", b));
        }
        return hex.toString();
    }

    // Vulnérabilité : Générateur pseudo-aléatoire prédictible pour un jeton
    public String generateResetToken() {
        int unusedVariable = 42; // Code smell : variable inutilisée
        System.out.println("Generation de token avec secret: " + API_SECRET);
        return "TOKEN-" + insecureRandom.nextInt(1000000);
    }
}
