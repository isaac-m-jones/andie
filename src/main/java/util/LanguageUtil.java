/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Locale;
import java.util.Properties;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author dinno
 */
public class LanguageUtil {

    private static final Properties languageProperties = new Properties();
    private static ResourceBundle bundle;

    /**
     * <p>
     * Private constructor to prevent instantiation.
     * </p>
     */
    private LanguageUtil() {
        // Prevent instantiation
    }

    /**
     * <p>
     * Gets a language bundle for the region/language stored in the
     * language.properties file.
     * </p>
     *
     * @return the bundle
     */
    public static ResourceBundle getBundle() {
        if (bundle == null) {
            loadBundle();
        }
        return bundle;
    }

    /**
     * Loads the region and language properties from the language.properties
     * file, creates a locale using those values, and then loads the resource
     * bundle for that locale.
     */
    private static void loadBundle() {
        // load language properties from file
        try {
            languageProperties.load(new FileReader("language.properties")); // NOI18N
        } catch (IOException ex) {
            // if file doesn't exist, set defaults and create file
            setLanguage("NZ", "en"); // NOI18N

            // Try again
            try {
                languageProperties.store(new FileWriter("language.properties"), null); // NOI18N
            } catch (IOException ex1) {
                // Something is really wrong, so just log it
                Logger.getLogger(LanguageUtil.class.getName()).log(Level.SEVERE, null, ex1);
            }
        }

        // get region and language from properties (using NZ and en as defaults if no properties exist)
        String region = languageProperties.getProperty("region", "NZ"); // NOI18N
        String language = languageProperties.getProperty("language", "en"); // NOI18N

        // create locale from region/language
        Locale locale = new Locale.Builder()
                .setRegion(region)
                .setLanguage(language)
                .build();

        // load bundle for locale
        bundle = ResourceBundle.getBundle("Bundle", locale); // NOI18N
    }

    /**
     * <p>
     * Store the passed region (ISO 639 code) and language (ISO 3166 two
     * character code) in the language.properties file.
     * </p>
     *
     * @param region ISO 3166 language code
     * @param language ISO 639 region code
     */
    public static void setLanguage(String region, String language) {
        // store region/language in properties
        languageProperties.setProperty("region", region); // NOI18N
        languageProperties.setProperty("language", language); // NOI18N

        // write properties to file
        try {
            languageProperties.store(new FileWriter("language.properties"), null); // NOI18N
        } catch (IOException ex) {
            Logger.getLogger(LanguageUtil.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

}
