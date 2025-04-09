package com.example.modishopadventure15.tools;

import android.content.Context;
import android.util.Log;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

public class DataListCursorJsonLev1 extends DataListCursor {

    private boolean DataListCursorMarker=false;
    private TranslationHelper translator = null;

    private void initTranslationHelper(Context context) {
        try {
            translator = new TranslationHelper(context);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void initJsonData(String jsonResultString) {
        //Log.d(LOG_TAG, Thread.currentThread().getStackTrace()[2].getClassName()
        //        +" ("+Thread.currentThread().getStackTrace()[2].getLineNumber()
        //        +")\n jsonResultString="+jsonResultString+"\n" );

        String helpStr = "";
        String key;
        DataListCursorMarker = false;       // Marker for add keys
        HashMap<Integer, String> row = new HashMap<Integer, String>();

        this.addValueKey("valueName");  // add keys
        this.addValueKey("value");

        DataFormater dataFormater = new DataFormater();

        try {
            JSONObject jsonObject = new JSONObject(jsonResultString);
            Iterator<String> keys = jsonObject.keys();

            while(keys.hasNext()) {
                key = keys.next();
                //Log.d(LOG_TAG, "result3 from server key=" + key + "="+jsonObject.get(key) );
                if (jsonObject.get(key) instanceof JSONObject) {
                    // nix
                } else {
                    helpStr = jsonObject.get(key).toString();

                    if( helpStr.isEmpty() ) continue;

                    helpStr = helpStr.replaceAll ("<.*?>", "");
                    helpStr = dataFormater.formatValue(DataFormater.DATA_CONTEXT_PRODUCT, key, helpStr );


                    row = new HashMap<Integer, String>();
                    // row.put(0, key);
                    row.put(0, this.translator.translate(key));
                    row.put(1, helpStr );
                    //Log.d(LOG_TAG, Thread.currentThread().getStackTrace()[2].getClassName()
                    //        +" ("+Thread.currentThread().getStackTrace()[2].getLineNumber()
                    //        +")\n key="+key+"  value="+jsonObject.get(key).toString()+"\n" );

                    this.addRow(row);
//                    Log.d(LOG_TAG, Thread.currentThread().getStackTrace()[2].getClassName()
//                            +" ("+Thread.currentThread().getStackTrace()[2].getLineNumber()
//                            +")\n row="+row.toString()+"\n" );
//                    Log.d(LOG_TAG, Thread.currentThread().getStackTrace()[2].getClassName()
//                            +" ("+Thread.currentThread().getStackTrace()[2].getLineNumber()
//                            +")\n this.dataRowHM.toString()=\n"+this.dataRowHM.toString()+"\n" );
                  //  Log.d(LOG_TAG, this.dataRowHM.toString()+"\n" );

                }
            }


        } catch (JSONException e) {
            e.printStackTrace();
        }

    }

    public DataListCursorJsonLev1(String jsonResultString, Context context ) {
        initTranslationHelper(context);
        initJsonData(jsonResultString);
    }

}
