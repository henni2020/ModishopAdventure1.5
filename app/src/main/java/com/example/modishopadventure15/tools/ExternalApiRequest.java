package com.example.modishopadventure15.tools;


import android.util.Log;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;


/*
    Verbindung mit Shop-Script aufnehmen und Ergebnis speichern
 */
public class ExternalApiRequest implements ToolConstants {
    protected String jsonResultString = null;
    protected JSONObject jsonObject = null;

    protected String serviceURL = DEFAULT_SERVICE_URL;
    protected HashMap<String, String> requestParams = null;
    public ExternalApiRequest() {
        this.jsonResultString ="";
        this.requestParams = new HashMap<String, String>();
    }

    public String getJsonResultString() {
        return jsonResultString;
    }

    public void addRequestParam(String key, String value) {
        this.requestParams.put(key, value);
    }

    public void setServiceURL(String serviceURL) {
        this.serviceURL = serviceURL;
    }

    public String postRequest() {
        String resultString="";
        //Log.d(LOG_TAG, Thread.currentThread().getStackTrace()[2].getClassName()+" ("+Thread.currentThread().getStackTrace()[2].getLineNumber()+")"+"\n" );

        // Vorbereiten
        StringBuilder sbParams = new StringBuilder();
        int i = 0;
        for (String key : this.requestParams.keySet()) {
            try {
                if (i != 0){
                    sbParams.append("&");
                }
                sbParams.append(key).append("=")
                        .append(URLEncoder.encode( this.requestParams.get(key), "UTF-8"));

            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
            //Log.d(LOG_TAG, "(84)key: " + key + "\n" );

            i++;
        }


        try{
            //Log.d(LOG_TAG, Thread.currentThread().getStackTrace()[2].getClassName()+" ("+Thread.currentThread().getStackTrace()[2].getLineNumber()+")"+"\n" );
            //Log.i(LOG_TAG, "url "+this.serviceURL);

            URL urlObj = new URL(this.serviceURL);
            //HttpsURLConnection conn = (HttpsURLConnection) urlObj.openConnection();
            HttpURLConnection conn = (HttpURLConnection) urlObj.openConnection();
            conn.setDoOutput(true);
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Accept-Charset", "UTF-8");

            conn.setReadTimeout(10000);
            conn.setConnectTimeout(15000);

            conn.connect();

            String paramsString = sbParams.toString();
            //Log.d(LOG_TAG, "paramsString: " + paramsString );

            DataOutputStream wr = new DataOutputStream(conn.getOutputStream());
            wr.writeBytes(paramsString);
            wr.flush();
            wr.close();


            try {
                InputStream in = new BufferedInputStream(conn.getInputStream());
                BufferedReader reader = new BufferedReader(new InputStreamReader(in));
                StringBuilder result = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    result.append(line);
                }

                resultString = result.toString();

            } catch (IOException e) {
                e.printStackTrace();
            } //  finally {
            if (conn != null) {
                conn.disconnect();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        this.jsonResultString = resultString;
        return resultString;
    }

    public String getKeyValue( String key ) throws org. json. JSONException {
        if( this.jsonObject==null ) {
            return "";
        }

        return this.jsonObject.get(key).toString();
    }

    public String jsonToText() {
        String resultString = "";
        String key;

        try {
            JSONObject jsonObject = new JSONObject(this.jsonResultString);
            resultString += jsonObjToText(jsonObject, 0 );
        } catch (JSONException e) {
            e.printStackTrace();
        }
        this.jsonObject = jsonObject;
        return resultString;
    }

    private String jsonObjToText( JSONObject jsonObject, int insert ) {
        String resultString = "";
        String key;

        String fillStr = makeFillStr(insert);

        try {
            //JSONObject jsonObject = new JSONObject(jsonTxt);
            Iterator<String> keys = jsonObject.keys();

            while(keys.hasNext()) {
                key = keys.next();
                //Log.d(LOG_TAG, "result3 from server key=" + key + "="+jsonObject.get(key) );
                if (jsonObject.get(key) instanceof JSONObject) {
                    // do something with jsonObject here
                    resultString += fillStr +key+" : \n";
                    resultString += jsonObjToText( (JSONObject) jsonObject.get(key), insert+2 ) + "\n";
                } else {
                    resultString += fillStr + key+" : "+ jsonObject.get(key) + "\n";
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return resultString;

    }

    private String makeFillStr(int n) {
        String ret="";
        for( int i=0; i<n; i++) {
            ret = ret+" ";
        }
        return ret;
    }


    public String findKey(String searchKey) {
        String value = null;

        try {
            JSONObject jsonObject = new JSONObject(this.jsonResultString);
            value = findKeyInJsonObj(jsonObject, searchKey );
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return value;
    }

    private String findKeyInJsonObj( JSONObject jsonObject, String searchKey ) {
        String key;
        String value = null;

        try {
            //JSONObject jsonObject = new JSONObject(jsonTxt);
            Iterator<String> keys = jsonObject.keys();

            while(keys.hasNext()) {
                key = keys.next();
                //Log.d(LOG_TAG, "result3 from server key=" + key + "="+jsonObject.get(key) );
                if (jsonObject.get(key) instanceof JSONObject) {
                    // do something with jsonObject here
                    value = findKeyInJsonObj( (JSONObject) jsonObject.get(key), searchKey );
                    if( value!=null ) {
                        break;
                    }
                } else {
                    if(Objects.equals(key, searchKey)) {
                        value = jsonObject.get(key).toString();
                        break;
                    }
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return value;
    }


    /*
    protected HashMap<String, String> MakePostParameters() {
        HashMap<String, String> params = new HashMap<String, String>();
        return params;
    }
    */

}

