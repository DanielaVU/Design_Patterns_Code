package templatemethod;

public class Main {
    public static void main(String[] args) {
        CaffeineBeverage coffee = new Coffee();
        CaffeineBeverage tea = new Tea();
        System.out.println("Making coffee:");
        coffee.prepareRecipe();
        System.out.println("Making tea:");
        tea.prepareRecipe();
    }
}
