package com.example.modishopadventure15.tools;

import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Speichert Daten für Listen
 */

public class DataListCursor implements ToolConstants, Cursor {
    protected HashMap<Integer, String>                    // Keys
            dataKeysHM = new HashMap<Integer, String>();
    int dataKeysCouter = 0;

    protected HashMap<Integer, HashMap<Integer,String>> // Rows
            dataRowHM = new HashMap<Integer, HashMap<Integer, String>>();
    protected int dataRowCounter = 0;

    protected int actualRowPosition = 0;

    public void addValueKey( String valueKey ) {
        dataKeysHM.put(dataKeysCouter++, valueKey);
    }

    public void addRow( HashMap<Integer, String>row ) {
        dataRowHM.put(dataRowCounter++, row);
    }



    public String showValueKeys() {
        return dataKeysHM.toString();
    }

    public String showData() {
        String ret="";
        HashMap<Integer,String> row;

        for(int i=0; i<this.dataRowCounter; i++ ) {
            row = dataRowHM.get(i);
            ret = ret + row.toString()+"\n";
        }
        return ret;
    }

    // -----------------------------------------------------


    @Override
    public int getCount() {
        return this.dataRowCounter;
    }

    @Override
    public int getPosition() {
        return this.actualRowPosition;
    }

    @Override
    public boolean move(int offset) {
        int oldPos = actualRowPosition;
        actualRowPosition+=offset;
        if( actualRowPosition>(dataRowCounter-1) )     actualRowPosition=(dataRowCounter-1);
        if( actualRowPosition<0 )                      actualRowPosition=0;

        return (oldPos!=actualRowPosition);
    }

    @Override
    public boolean moveToPosition(int position) {
        if( position>(dataRowCounter-1) )   return false;
        if( position<0 )                    return false;

        actualRowPosition = position;
        return true;
    }

    @Override
    public boolean moveToFirst() {
        actualRowPosition = 0;
        return true;
    }

    @Override
    public boolean moveToLast() {
        actualRowPosition = (dataRowCounter-1);
        return true;
    }

    @Override
    public boolean moveToNext() {
        if( actualRowPosition<(dataRowCounter-1) ) {
            actualRowPosition++;
            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean moveToPrevious() {
        if( actualRowPosition>0 ) {
            actualRowPosition--;
            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean isFirst() {
        return (actualRowPosition==0);
    }

    @Override
    public boolean isLast() {
        return (actualRowPosition==(dataRowCounter-1));
    }

    @Override
    public boolean isBeforeFirst() {
        return false;
    }

    @Override
    public boolean isAfterLast() {
        return false;
    }

    @Override
    public int getColumnIndex(String columnName) {
        int ret=-1;
        String name;

        for(int i=0; i<dataKeysHM.size(); i++ ) {
            name = dataKeysHM.get(i);

            if( name.equals(columnName) ) {
                ret = i;
                break;
            }
        }

        return ret;
    }

    @Override
    public int getColumnIndexOrThrow(String columnName) throws IllegalArgumentException {
        int ret = -1;

        try {
            ret = this.getColumnIndex(columnName);
        }
        catch (IllegalArgumentException e) {
            System.out.println(
                    "Caught IllegalArgumentException: " + e);
        }

        return ret;
    }

    @Override
    public String getColumnName(int columnIndex) {
        if( columnIndex>(dataKeysHM.size()-1) ) return "";
        if( columnIndex<0 )                    	return "";

        return dataKeysHM.get(columnIndex);
    }

    @Override
    public String[] getColumnNames() {
        String[] ret = new String[dataKeysHM.size()];

        for( int i=0; i<dataKeysHM.size(); i++ ) {
            ret[i]=dataKeysHM.get(i);
        }
        // return colNamesArr;
        return ret;

    }

    @Override
    public int getColumnCount() {
        return dataKeysHM.size();
    }

    @Override
    public byte[] getBlob(int columnIndex) {
        byte[] byteArray = null;
        String value = getString(columnIndex);

        try {
            byteArray = value.getBytes("IBM01140");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
        return byteArray;
    }

    @Override
    public String getString(int columnIndex) {
        if( columnIndex<0 ) return "";

        HashMap<Integer,String> row = dataRowHM.get(this.actualRowPosition);

        if( columnIndex >= row.size() ) return "";

        return row.get(columnIndex);
    }

    @Override
    public void copyStringToBuffer(int columnIndex, CharArrayBuffer buffer) {
        // buffer.data[buffer.sizeCopied++] = getString(columnIndex);
    }

    @Override
    public short getShort(int columnIndex) {
        String s = getString(columnIndex);
        if( !isNumeric(s) ) return (short) 0.0;

        return Short.valueOf(getString(columnIndex));
    }

    @Override
    public int getInt(int columnIndex) {
        String s = getString(columnIndex);
        if( !isNumeric(s) ) return (int)0;

        return Integer.valueOf(getString(columnIndex));
    }

    @Override
    public long getLong(int columnIndex) {
        String s = getString(columnIndex);
        if( !isNumeric(s) ) return (long)0.0;

        return Long.valueOf(s);
    }

    public static boolean isNumeric(String str) {
        try {
            Double.parseDouble(str);
            return true;
        } catch(NumberFormatException e){
            return false;
        }
    }

    @Override
    public float getFloat(int columnIndex) {
        String s = getString(columnIndex);
        if( !isNumeric(s) ) return (float) 0.0;

        return Float.valueOf(getString(columnIndex));
    }

    @Override
    public double getDouble(int columnIndex) {
        String s = getString(columnIndex);
        if( !isNumeric(s) ) return (double) 0.0;

        return Double.valueOf(getString(columnIndex));
    }

    @Override
    public int getType(int columnIndex) {
        return FIELD_TYPE_STRING;
        //return 0;
    }

    @Override
    public boolean isNull(int columnIndex) {
        return false;
    }

    @Override
    public void deactivate() {

    }

    @Override
    public boolean requery() {
        return true;
    }

    @Override
    public void close() {

    }

    @Override
    public boolean isClosed() {
        return false;
    }

    @Override
    public void registerContentObserver(ContentObserver observer) {

    }

    @Override
    public void unregisterContentObserver(ContentObserver observer) {

    }

    @Override
    public void registerDataSetObserver(DataSetObserver observer) {

    }

    @Override
    public void unregisterDataSetObserver(DataSetObserver observer) {

    }

    @Override
    public void setNotificationUri(ContentResolver cr, Uri uri) {

    }

    @Override
    public Uri getNotificationUri() {
        return null;
    }

    @Override
    public boolean getWantsAllOnMoveCalls() {
        return false;
    }

    @Override
    public void setExtras(Bundle extras) {

    }

    @Override
    public Bundle getExtras() {
        return null;
    }

    @Override
    public Bundle respond(Bundle extras) {
        return null;
    }
}