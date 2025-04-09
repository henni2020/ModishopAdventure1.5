package com.example.modishopadventure15.tools;

import android.content.Context;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class TranslationHelper {
    private Properties translations = new Properties();

    public TranslationHelper(Context context) throws IOException {
        String filename = "translations.properties";

        try {
            InputStream inputStream = context.getAssets().open(filename);
            translations.load(inputStream);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public String translate(String key) {
        return translations.getProperty(key, key); // Falls keine Übersetzung vorhanden, Key zurückgeben
    }

    /*
    public static void main(String[] args) throws IOException {
        TranslationHelper translator = new TranslationHelper("src/properties/translations.properties");
        System.out.println(translator.translate("product_model")); // Ausgabe: Artikelnummer
    }

     */
}