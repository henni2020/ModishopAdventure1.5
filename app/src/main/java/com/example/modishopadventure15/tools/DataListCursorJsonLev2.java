package com.example.modishopadventure15.tools;

import android.util.Log;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Iterator;

public class DataListCursorJsonLev2 extends DataListCursor {

    private boolean DataListCursorMarker=false;

    public DataListCursorJsonLev2( String jsonResultString ) {
        String resultString = "";
        String key;
        JSONObject jsonObject2;
        DataListCursorMarker = false;       // Marker for add keys

        try {
            JSONObject jsonObject = new JSONObject(jsonResultString);
            Iterator<String> keys = jsonObject.keys();

            while(keys.hasNext()) {
                key = keys.next();
                //Log.d(LOG_TAG, "result3 from server key=" + key + "="+jsonObject.get(key) );
                if (jsonObject.get(key) instanceof JSONObject) {
                    // do something with jsonObject here
                    jsonObject2 = (JSONObject) jsonObject.get(key);
                    Log.d(LOG_TAG, "result3 from server key=" + key + "="+jsonObject.get(key) );

                    if( isNumeric(key) ) {          // exclude other messages, data has only numeric keys
                        dataToCursorRec((JSONObject) jsonObject.get(key));
                        DataListCursorMarker = true;      // not anymore add keys
                    }
                } else {
                    //resultString += fillStr + key+" : "+ jsonObject.get(key) + "\n";
                }
            }

        } catch (JSONException e) {
            e.printStackTrace();
        }

        /*
        Log.d(LOG_TAG, Thread.currentThread().getStackTrace()[2].getClassName()
                +" ("+Thread.currentThread().getStackTrace()[2].getLineNumber()
                +")\n this.dlc.showValueKeys()="+this.dlc.showValueKeys()+"\n" );

        Log.d(LOG_TAG, Thread.currentThread().getStackTrace()[2].getClassName()
                +" ("+Thread.currentThread().getStackTrace()[2].getLineNumber()
                +")\n this.dlc.showData()="+this.dlc.showData()+"\n" );
        */
    }

    private void dataToCursorRec( JSONObject jsonObject ) {
        String resultString = "";
        String key;
        int k=0;

        HashMap<Integer, String> row = new HashMap<Integer, String>();

        try {
            Iterator<String> keys = jsonObject.keys();

            while(keys.hasNext()) {
                key = keys.next();
                if (jsonObject.get(key) instanceof JSONObject) {
                    //resultString += jsonObjToText( (JSONObject) jsonObject.get(key), insert+2 ) + "\n";
                } else {
                    row.put(k++, jsonObject.get(key).toString());
                    if( !DataListCursorMarker ) {   // only at first round
                        this.addValueKey(key);  // add keys
                    }
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }

        this.addRow(row);
    }

}
