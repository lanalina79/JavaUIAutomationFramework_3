package online.opencart_automation.managers;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReaderManager {
    private static final String CONFIG_FILE_PATH = "src/main/resources/config.properties";
    private static Properties properties;

    private static void initProperties() {
        try {
            FileInputStream fileInputStream = new FileInputStream(CONFIG_FILE_PATH);// creeaza on ibiect de tip fileinputstream capata parametru configfilepath/ reader
            properties = new Properties();  //initialization of property object
            properties.load(fileInputStream); //method load is to load the object pentru citirea datelor
            fileInputStream.close();//dupa incarcarea inchidem reader
        } catch (IOException e) {  //IOException is parent for FileNotFoundException - polymorphysm and heritage
            e.printStackTrace(); //throw new RuntimeException(e);//RuntimeError usually incetez executia programei.. To avoid this we are using e.printStackTrace whicj allow to continue exceution
        }
    }


    public static String getProperty(String key) {//aceasta metoda primeste keya proprietatii care vrem sa citim in config file
        if (properties == null) { //Checks whether the properties object has been initialized.
            initProperties(); //loads the configuration file into the properties object.
        }
        return properties.getProperty(key);// Gets the value corresponding to the provided key and returns it as a String
    }


}
