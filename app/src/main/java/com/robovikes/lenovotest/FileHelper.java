package com.robovikes.lenovotest; // <--- Make sure this matches your project package!

import android.content.Context;
import android.util.Log;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;

public class FileHelper {

    private static final String FILE_NAME = "universal_data.txt";
    private static final String TAG = "FileHelper";

    /**
     * UNIVERSAL SAVE: Appends text to a new line.
     * Accessible from anywhere: FileHelper.saveLine(context, "your text");
     */
    public static void saveLine(Context context, String text) {
        if (context == null) return;

        try (FileOutputStream fos = context.openFileOutput(FILE_NAME, Context.MODE_APPEND)) {
            String dataWithNewline = text + "\n";
            fos.write(dataWithNewline.getBytes());
            Log.d(TAG, "Data saved successfully");
        } catch (IOException e) {
            Log.e(TAG, "Error saving data", e);
        }
    }

    /**
     * UNIVERSAL READ: Returns all file content as a string.
     * Accessible from anywhere: String data = FileHelper.getAllText(context);
     */
    public static String getAllText(Context context) {
        if (context == null) return "";

        StringBuilder sb = new StringBuilder();
        try (FileInputStream fis = context.openFileInput(FILE_NAME);
             InputStreamReader isr = new InputStreamReader(fis);
             BufferedReader reader = new BufferedReader(isr)) {

            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line).append("\n");
            }
        } catch (IOException e) {
            Log.e(TAG, "File not found or could not be read", e);
        }
        return sb.toString();
    }
}