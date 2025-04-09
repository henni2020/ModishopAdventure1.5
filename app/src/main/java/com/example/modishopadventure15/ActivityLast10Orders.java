package com.example.modishopadventure15;


import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;

import androidx.appcompat.app.AppCompatActivity;

import com.example.modishopadventure15.tools.DataListCursorJsonLev2;
import com.example.modishopadventure15.tools.ExternalApiRequest;

public class ActivityLast10Orders extends AppCompatActivity  implements Constants {

    Context thisContext;

    private class DataApiDownloadRunnable implements Runnable {
        @Override
        public void run() {
            // vorher
            //Log.d(LOG_TAG, Thread.currentThread().getStackTrace()[2].getClassName()+" ("+Thread.currentThread().getStackTrace()[2].getLineNumber()+")"+"\n" );
            // API Request
            ExternalApiRequest ear = new ExternalApiRequest();
            //ear.addRequestParam("action", "read_products_data" );
            ear.addRequestParam("action", "read_10days_sales_volume" );

            //TextView tv = (TextView)findViewById(R.id.editTextProdModel2);
            //ear.addRequestParam("products_model", tv.getText().toString());
            ear.postRequest();

            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    // nachher
                    // display products_data
                    //Log.d(LOG_TAG, Thread.currentThread().getStackTrace()[2].getClassName()+" ("+Thread.currentThread().getStackTrace()[2].getLineNumber()+")"+"\n" );
                    //TextView tw = findViewById(R.id.textView_prod_model_data);
                    //tw.setText(ear.jsonToText() );


                    //Cursor mCursor = new TestCursor();
                    //String[] fromColumns = {"name", "tel"};
                    //DataListCursor dlc= ear.dataToCursor();
                    DataListCursorJsonLev2 dlc = new DataListCursorJsonLev2( ear.getJsonResultString() );
                    String[] fromColumns    = {"orders_id",         "customers_name",       "order_value"    };
                    int[]   toViews         = {R.id.data_name,   R.id.data_value,      R.id.order_value   };

                    //SimpleCursorAdapter adapter = new SimpleCursorAdapter(thisContext,
                    //        R.layout.list_row, mCursor, fromColumns, toViews, 0);
                    SimpleCursorAdapter adapter = new SimpleCursorAdapter(thisContext,
                            R.layout.list_row, dlc, fromColumns, toViews, 0);

                    ListView myListView = (ListView) findViewById(R.id.listview_activity_main);
                    myListView.setAdapter(adapter);


                }
            });
        }
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_last_10_orders);
        this.thisContext = (Context)this;

       // APIAdapter myAPIAdapter = new APIAdapter();

        /*
        String[] sampleQuotes = getResources().getStringArray(R.array.sample_quotes);
        String[] sampleAuthors = getResources().getStringArray(R.array.quote_authors);

        List<String> aktienListe = new ArrayList<>(Arrays.asList(sampleAuthors));

        APIAdapter myArrayAdapter =
                new APIAdapter(
                        this, // Die aktuelle Umgebung (diese Activity)
                        R.layout.list_row, // Die ID des Zeilenlayouts (der XML-Layout Datei)
                        R.id.quote_author,   // Die ID eines TextView-Elements im Zeilenlayout
                        sampleAuthors);  // Beispieldaten in einer ArrayList


        ListView myListView = (ListView) findViewById(R.id.listview_activity_main);
        myListView.setAdapter(myArrayAdapter);
        //myListView.setAdapter(myArrayAdapter2);
        */

        /**
         * OK Click
         */
        findViewById(R.id.button_ok).setOnClickListener(
                new View.OnClickListener() {
                    public void onClick(View v) {
                        ActivityLast10Orders.DataApiDownloadRunnable dadr = new ActivityLast10Orders.DataApiDownloadRunnable();
                        Thread t = new Thread(dadr);
                        t.start();

                    }
                });
        /**
         * Back Click
         */
        /*
        findViewById(R.id.button_prod_model_back).setOnClickListener(
                new View.OnClickListener() {
                    public void onClick(View v) {
                        ActivityLast10Orders.this.finish();
                    }
                });
        */

    }




}



