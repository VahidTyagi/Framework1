package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class configReader {
	
	private Properties prop;

    public configReader() {
        prop = new Properties();
        try (FileInputStream fis = new FileInputStream("src/main/resources/config.properties")) {
            prop.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("config.properties not found at expected path");
        }
    }

    public String getProperty(String key) {
        return prop.getProperty(key);
    }

    public long getImplicitWait() {
        String wait = prop.getProperty("implicit.wait", "10");
        return Long.parseLong(wait);
    }

}
