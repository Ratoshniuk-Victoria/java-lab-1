import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Task4Var1 {

    public static boolean hasDoubledLetter(String word) {
        for (int i = 0; i < word.length() - 1; i++) {
            char c1 = Character.toLowerCase(word.charAt(i));
            char c2 = Character.toLowerCase(word.charAt(i + 1));
            if (Character.isLetter(c1) && c1 == c2) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);

        System.out.println("=== Завдання 4 (Варіант 1) ===");
        System.out.println("Введіть текст:");
        String text = scanner.nextLine();

        StringBuilder removedWords = new StringBuilder();
        StringBuilder remainingText = new StringBuilder();

        Pattern pattern = Pattern.compile("[\\p{L}\\p{N}_'-]+|[^\\p{L}\\p{N}_'-]+");
        Matcher matcher = pattern.matcher(text);

        while (matcher.find()) {
            String token = matcher.group();
            boolean containsLetter = false;
            for (int i = 0; i < token.length(); i++) {
                if (Character.isLetter(token.charAt(i))) {
                    containsLetter = true;
                    break;
                }
            }

            if (containsLetter) {
                if (hasDoubledLetter(token)) {
                    if (removedWords.length() > 0) {
                        removedWords.append(" ");
                    }
                    removedWords.append(token);
                } else {
                    remainingText.append(token);
                }
            } else {
                remainingText.append(token);
            }
        }

        String cleanedRemaining = remainingText.toString()
                .replaceAll("[ \\t]{2,}", " ")
                .replaceAll("\\s+([,.:;!?])", "$1")
                .trim();

        System.out.println("\nВилучені слова (з подвоєнням літер):");
        System.out.println(removedWords.length() > 0 ? removedWords.toString() : "(немає)");

        System.out.println("\nТекст, що залишився після вилучення:");
        System.out.println(cleanedRemaining);

        scanner.close();
    }
}