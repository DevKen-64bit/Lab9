public class PairTest {
    public static void main(String[] args) {
        System.out.println("--- Testing Pair Class ---");
        
        // TODO: สร้าง Pair<String, Integer> และทดลองใช้งาน
        Pair<String, Integer> wordCount = new Pair<>("hello", 5);
        System.out.println("Key: " + wordCount.getkey());   // ได้ "hello"
        System.out.println("Value: " + wordCount.getvalue()); // ได้ 5


        // TODO: สร้าง Pair<Product, Boolean> และทดลองใช้งาน
        Product apple = new Product("p1", "Apple", "Fruit", 10.0, 50);
        Pair<Product, Boolean> productStatus = new Pair<>(apple, true);
        System.out.println("Product: " + productStatus.getkey().name()); // ควรจะได้ "Apple"
        System.out.println("Is Available: " + productStatus.getvalue()); // ควรจะได้ true
    }
}