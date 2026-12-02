


public final class Menu {

    private Menu() {
        
    }

    public static int price(String item) {

        switch (item) {
            case "Pizza":
                return 300;

            case "Pasta":
                return 250;

            case "Soup":
                return 150;

            
        }
    
    return 0;
}
}
