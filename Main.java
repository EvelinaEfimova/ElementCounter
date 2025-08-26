import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Integer[] numbers = {1, 2, 2, 3, 1, 4, 2};
        Map<Integer, Integer> numberCount = CollectionUtils.countElements(numbers);
        System.out.println("Частота чисел: " + numberCount);

        String[] words = {"java", "junior", "java", "hello", "eve"};
        Map<String, Integer> wordCount = CollectionUtils.countElements(words);
        System.out.println("Частота слов: " + wordCount);
    }
}
