import Task1.CleanInput;
import Task2.TextEditor;
import Task3.FindRepeats;
import Task4.Capitalizator;
import Task5.TextFixer;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Задание 1: CleanInput ===");
        CleanInput clean = new CleanInput();
        System.out.println(clean.fixString("  привет  ")); // "привет"
        System.out.println(clean.fixString("   "));         // "Вы ничего не ввели!"
        System.out.println(clean.fixString(""));            // "Вы ничего не ввели!"

        System.out.println("\n=== Задание 2: TextEditor ===");
        TextEditor editor = new TextEditor();
        editor.print("hello");
        editor.capsLock();
        editor.print("world");
        editor.capsLock();
        editor.print("Java");

        System.out.println("\n=== Задание 3: FindRepeats ===");
        FindRepeats finder = new FindRepeats();
        System.out.println(finder.numberOfRepeats("раз, раз, раз", "раз")); // 3
        System.out.println(finder.numberOfRepeats("Hello, world!", "goodbye")); // 0

        System.out.println("\n=== Задание 4: Capitalizator ===");
        Capitalizator cap = new Capitalizator();
        System.out.println(cap.capitalize("я не волшебник, я только учусь!")); // "Я не волшебник, я только учусь!"

        System.out.println("\n=== Задание 5: TextFixer ===");
        TextFixer fixer = new TextFixer();
        String text = "    история каждой из крупных галактических цевилизаций может быть разделена на три различные, " +
                "ярко выраженные фазы: Борьба за выживание, Любопытство и Утонченность, также именуемые фазами " +
                "„Как?“, „Зачем?“ и „Где?“. Пример: если для первой фазы характерен вопрос: „Как бы нам поесть?“," +
                " а для второй „Зачем мы едим?“, то третья отличается вопросом: „Где бы нам лучше поужинать?“.   ";
        System.out.println(fixer.fixText(text));
    }
}