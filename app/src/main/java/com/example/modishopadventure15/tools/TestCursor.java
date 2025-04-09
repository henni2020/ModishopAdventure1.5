package com.example.modishopadventure15.tools;

import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;

public class TestCursor implements Cursor {
    /*
     col names   0:name        1:tel

     rows
     0             Henni        123
     1             Fritzi       456
     2             Klausi       789
     */


    int actPos = 0;
    final int MAX_VALUES = 3;
    final int MAX_POS = MAX_VALUES-1;

    @Override
    public int getCount() {
        return MAX_VALUES;
    }

    @Override
    public int getPosition() {
        return this.actPos;
    }

    @Override
    public boolean move(int offset) {
        int oldPos = actPos;
        actPos+=offset;
        if( actPos>MAX_POS )    actPos=MAX_POS;
        if( actPos<0 )          actPos=0;

        return (oldPos!=actPos);
    }

    @Override
    public boolean moveToPosition(int position) {
        if( position>MAX_POS )    return false;
        if( position<0 )          return false;

        actPos = position;
        return true;
    }

    @Override
    public boolean moveToFirst() {
        actPos = 0;
        return true;
    }

    @Override
    public boolean moveToLast() {
        actPos = MAX_POS;
        return true;
    }

    @Override
    public boolean moveToNext() {
        if( actPos<MAX_POS ) {
            actPos++;
            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean moveToPrevious() {
        if( actPos>0 ) {
            actPos--;
            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean isFirst() {
        return (actPos==0);
    }

    @Override
    public boolean isLast() {
        return (actPos==MAX_POS);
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
        if( columnName.equals("name"))  return 0;
        if( columnName.equals("tel"))  return 1;

        return -1;  // doesn't exists
    }

    @Override
    public int getColumnIndexOrThrow(String columnName) throws IllegalArgumentException {
        try {
            if( columnName.equals("name"))  return 0;
            if( columnName.equals("tel"))  return 1;
        }
        catch (IllegalArgumentException e) {
            System.out.println(
                    "Caught IllegalArgumentException: " + e);
        }

        return 0;
    }

    @Override
    public String getColumnName(int columnIndex) {
        if( columnIndex==0 )  return "name";
        if( columnIndex==1 )  return "tel";

        return "";
    }

    @Override
    public String[] getColumnNames() {
        return new String[]{"name", "tel"};
    }

    @Override
    public int getColumnCount() {
        return MAX_VALUES;
    }

    @Override
    public byte[] getBlob(int columnIndex) {
        if( columnIndex==0 ) return new byte[]{65,65,65,49,50,51};  // AAA123
        if( columnIndex==1 ) return new byte[]{65,65,65,52,53,54};  // AAA456
        if( columnIndex==2 ) return new byte[]{65,65,65,55,56,57};  // AAA789

        return new byte[]{65,65,65,55,56,57};  // AAA789
    }

    @Override
    public String getString(int columnIndex) {
        /*
                       0            1
        0             Henni        123
        1             Fritzi       456
        2             Klausi       789
        */
        String[] all;

        switch( actPos ) {
            case 0:
                all = new String[]{ "Henni", "123" };
            break;
            case 1:
                all = new String[]{ "Fritzi", "456" } ;
            break;
            case 2:
                all = new String[]{ "Klausi", "789" } ;
            break;
            default:
                all = new String[]{ "xxx", "000" } ;
        }
        return all[columnIndex];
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
