package com.example.modishopadventure15;


import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.modishopadventure15.tools.DataListCursorJsonLev1;
import com.example.modishopadventure15.tools.ExternalApiRequest;
import com.example.modishopadventure15.tools.ImageDownloader;

public class ActivityProdModel2 extends AppCompatActivity  implements Constants {

    Context thisContext;

    private class ImageDownloadRunnable implements Runnable {
        String imageName;

        public ImageDownloadRunnable(String imageName) {
            this.imageName = imageName;
        }

        @Override
        public void run() {
            // vorher
           // Log.d(LOG_TAG, Thread.currentThread().getStackTrace()[2].getClassName()+" ("+Thread.currentThread().getStackTrace()[2].getLineNumber()+")"+"\n" );
            // API Request

            // Image Downaload
            //String url = "http://debian5/hendrik.cajubrasil/images/product_images/thumbnail_images/121_0.jpg";
            String url = "http://debian5/hendrik.cajubrasil/images/product_images/thumbnail_images/"+this.imageName;
            ImageDownloader id = new ImageDownloader(url);
            Bitmap bitmap = id.downloadImage();

            runOnUiThread(new Runnable() {
                @Override
                public void run() {

                 //   Log.d(LOG_TAG, Thread.currentThread().getStackTrace()[2].getClassName()+" ("+Thread.currentThread().getStackTrace()[2].getLineNumber()+")"+"\n" );
                    // nachher
                    // Anzeige setzen
                    ImageView bmImage = (ImageView)findViewById(R.id.imageDisplay);
                    bmImage.setImageBitmap(bitmap);
                }
            });
        }


    }
    private class DataApiDownloadRunnable implements Runnable {
        @Override
        public void run() {
            // vorher
            //Log.d(LOG_TAG, Thread.currentThread().getStackTrace()[2].getClassName()+" ("+Thread.currentThread().getStackTrace()[2].getLineNumber()+")"+"\n" );
            // API Request
            ExternalApiRequest ear = new ExternalApiRequest();
            ear.addRequestParam("action", "read_products_data" );
            //ear.addRequestParam("action", "read_10days_sales_volume" );

            TextView tv = (TextView)findViewById(R.id.editTextProdModel2);
            ear.addRequestParam("products_model", tv.getText().toString());
            ear.postRequest();

            // Image Downaload
            //String url = "http://debian5/hendrik.cajubrasil/images/product_images/thumbnail_images/121_0.jpg";
            //ImageDownloader id = new ImageDownloader(url);
            //Bitmap bitmap = id.downloadImage();

            runOnUiThread(new Runnable() {
                @Override
                public void run() {

                    // nachher
                    // display products_data
                    DataListCursorJsonLev1 dlc = new DataListCursorJsonLev1( ear.getJsonResultString(), thisContext );
                    String[] fromColumns    = {"valueName",      "value"    };
                    int[]   toViews         = {R.id.data_name,   R.id.data_value};

                    SimpleCursorAdapter adapter = new SimpleCursorAdapter(thisContext,
                            R.layout.activity_prod_model2_list_row, dlc, fromColumns, toViews, 0);

                    ListView myListView = (ListView) findViewById(R.id.listview_data);
                    myListView.setAdapter(adapter);





                    //Log.d(LOG_TAG, Thread.currentThread().getStackTrace()[2].getClassName()+" ("+Thread.currentThread().getStackTrace()[2].getLineNumber()+")"+"\n" );

                    String pi = ear.findKey("products_image");

                    if( pi==null ) {
                        return;
                    }
                   // Log.d(LOG_TAG, Thread.currentThread().getStackTrace()[2].getClassName()+" ("+Thread.currentThread().getStackTrace()[2].getLineNumber()+") pi="+pi+"\n" );

                    ImageDownloadRunnable idr = new ImageDownloadRunnable(pi);
                    Thread t2 = new Thread(idr);
                    t2.start();

                }
            });
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_prod_model2);
        this.thisContext = (Context)this;

        //TextView tw = (TextView)findViewById(R.id.textView_prod_model_data);
        //tw.setMovementMethod(new ScrollingMovementMethod());

        /**
         * OK Click
         */
        findViewById(R.id.button_prod_model_query).setOnClickListener(
                new View.OnClickListener() {
                    public void onClick(View v) {
                        //Log.d(LOG_TAG, Thread.currentThread().getStackTrace()[2].getClassName()+" ("+Thread.currentThread().getStackTrace()[2].getLineNumber()+")"+"\n" );

                        DataApiDownloadRunnable dadr = new DataApiDownloadRunnable();
                        Thread t = new Thread(dadr);
                        t.start();
                    }
                });

        /**
         * Back Click
         */
        findViewById(R.id.button_prod_model_back).setOnClickListener(
                new View.OnClickListener() {
                    public void onClick(View v) {
                        ActivityProdModel2.this.finish();
                    }
                });


    }




}
