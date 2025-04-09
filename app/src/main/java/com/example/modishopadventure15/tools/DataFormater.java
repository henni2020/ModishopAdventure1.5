package com.example.modishopadventure15.tools;

import java.text.DecimalFormat;

public class DataFormater {
    public static final int DATA_CONTEXT_PRODUCT = 1;

    public String formatValue( int dataContext, String key, String value ) {
        if( dataContext==DATA_CONTEXT_PRODUCT ) {
            return formatValueContextProduct(key, value);
        }

        return value; // nothing to format
    }

    private String formatValueContextProduct(String key, String value) {
        String ret = value;

        switch( key ) {
            case "products_price":
                //ret = value+" EUR";

                Double p = Double.valueOf(value);
                //ret = String.format("%1$.3.2f", p);
                ret = String.format("%1$,.2f %2$s", p, "€");
                ret = ret.replace(",", "*"); // change decimal-sep. from "." to ","
                ret = ret.replace(".", ","); // and 1000-sep. from "," to "."
                ret = ret.replace("*", ".");
                break;
            case "products_short_description":
                ret = value.replaceAll ("<.*?>", "");   // kill html tags
                ret = ret.replace("&nbsp;", "");
                break;

        }
        return ret;
    }
}
