package Task5;
public class TextFixer {

    public String capitalize(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }

    public String fixText(String text) {
        if (text == null) {
            return "";
        }
        String cleaned = text.trim()
                .replace("„", "«")
                .replace("“", "»")
                .replace("цевилизаций", "цивилизаций");
        return capitalize(cleaned);
    }
}