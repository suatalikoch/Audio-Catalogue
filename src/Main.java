import services.CatalogueManager;
import utils.Logger;

public class Main {
    public static void main(String[] args)  {
        CatalogueManager catalogueManager = new CatalogueManager();
        CommandLineInterface commandLineInterface = new CommandLineInterface(catalogueManager);

        try {
            commandLineInterface.start();
        } catch (Exception e) {
                Logger.error("Application error: " + e.getMessage());
        }
    }
}