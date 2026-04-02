package com.example.LLM;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LLMInteraction {

    // Percorso del file
    private static final String FILE_PATH = "C:\\Users\\cicci\\OneDrive\\Documenti\\PROGETTO INGEGNERIA\\MOTORI.txt";

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Benvenuto! Inserisci un comando (o 'exit' per uscire):");

            while (true) {
                System.out.print("> ");
                String comando = scanner.nextLine().trim();

                if (comando.equalsIgnoreCase("exit")) {
                    System.out.println("Uscita dal programma.");
                    break;
                }

                String risposta = processCommandWithLLM(comando);
                System.out.println("Risposta: " + risposta);
            }
        } catch (Exception e) {
            System.err.println("Errore imprevisto: " + e.getMessage());
        }
    }

    public static String processCommandWithLLM(String comando) {
        if (comando.toLowerCase().startsWith("leggi la domanda")) {
            return handleReadQuestionCommand(comando);
        } else if (comando.toLowerCase().startsWith("aggiungi")) {
            return handleAddQuestionCommand(comando);
        } else if (comando.toLowerCase().startsWith("modifica")) {
            return handleModifyQuestionCommand(comando);
        } else if (comando.toLowerCase().startsWith("rimuovi")) {
            return handleRemoveQuestionCommand(comando);
        }
        return "Comando non riconosciuto";
    }

    private static String handleReadQuestionCommand(String comando) {
        try {
            int indice = extractIndex(comando);
            List<String> lines = readAllLines();
            
            if (indice < 1 || indice > lines.size()) {
                return "Indice non valido!";
            }
            
            return lines.get(indice - 1);
        } catch (Exception e) {
            return "Errore: " + e.getMessage();
        }
    }

    private static String handleAddQuestionCommand(String comando) {
        try {
            String domanda = comando.substring("aggiungi".length()).trim();
            if (domanda.isEmpty()) throw new Exception("Domanda vuota");
            
            List<String> lines = readAllLines();
            int nextIndex = lines.size() + 1;
            String formattedQuestion = nextIndex + ") \"" + domanda + "\"";
            
            lines.add(formattedQuestion);
            writeAllLines(lines);
            
            return "Domanda aggiunta con successo!";
        } catch (Exception e) {
            return "Errore: " + e.getMessage();
        }
    }

    private static String handleModifyQuestionCommand(String comando) {
        try {
            int indice = extractIndex(comando);
            String nuovaDomanda = comando.replaceFirst("(?i)modifica\\s*\\d+\\s*", "").trim();
            
            if (nuovaDomanda.isEmpty()) throw new Exception("Domanda vuota");
            
            List<String> lines = readAllLines();
            if (indice < 1 || indice > lines.size()) throw new Exception("Indice non valido");
            
            lines.set(indice - 1, indice + ") \"" + nuovaDomanda + "\"");
            writeAllLines(lines);
            
            return "Domanda modificata con successo!";
        } catch (Exception e) {
            return "Errore: " + e.getMessage();
        }
    }

    private static String handleRemoveQuestionCommand(String comando) {
        try {
            int indice = extractIndex(comando);
            List<String> lines = readAllLines();
            
            if (indice < 1 || indice > lines.size()) throw new Exception("Indice non valido");
            
            lines.remove(indice - 1);
            // Riordina gli indici dopo la rimozione
            List<String> reindexedLines = new ArrayList<>();
            for (int i = 0; i < lines.size(); i++) {
                String content = lines.get(i).substring(lines.get(i).indexOf(")") + 1).trim();
                reindexedLines.add((i + 1) + ") " + content);
            }
            
            writeAllLines(reindexedLines);
            return "Domanda rimossa con successo!";
        } catch (Exception e) {
            return "Errore: " + e.getMessage();
        }
    }

    private static int extractIndex(String comando) throws Exception {
        String numeroString = comando.replaceAll("[^0-9]", "");
        if (numeroString.isEmpty()) throw new Exception("Numero non valido");
        return Integer.parseInt(numeroString);
    }

    private static List<String> readAllLines() throws IOException {
        Path path = Paths.get(FILE_PATH);
        if (!Files.exists(path)) return new ArrayList<>();
        return Files.readAllLines(path, StandardCharsets.UTF_8);
    }

    private static void writeAllLines(List<String> lines) throws IOException {
        Path path = Paths.get(FILE_PATH);
        Files.createDirectories(path.getParent());
        Files.write(path, lines, StandardCharsets.UTF_8);
    }
}