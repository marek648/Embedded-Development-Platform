/*
 *
 * Date: 28.4.2020
 * Author: Marek Lörinc
 *
 */
package lorinc.bluetooth.application;

import android.content.Context;
import android.widget.Toast;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.util.ResourceBundle;

public class savefile {
    public static Context context;

    /*
    0=interface id(int)
    1=id(int)
    2=type(string)
    3=text(string)
    4=command(string)
    5=width/font size(int)
    6=height(int)
    7=position left
    8=position top
    9=Maximum value(int)
    10=Minimum value(int)
    11=Default value(int)
     */

    public static int getLastId() {
        int value = 0;
        String text = readFileInternalStorage();
        String[] lines = text.split("=");
        if(lines[0] != null && !lines[0].equals("")) value = Integer.parseInt(lines[0]);
        return value;
    }

    public static String getType(int iid, int id) {
        return get(iid, id, 2);
    }
    public static String getText(int iid, int id) {
        return get(iid, id, 3);
    }
    public static String getCommand(int iid, int id) {
        return get(iid, id, 4);
    }
    public static int getWidth(int iid, int id) {
        return Integer.parseInt(get(iid, id, 5));
    }
    public static int getHeight(int iid, int id) {
        return Integer.parseInt(get(iid, id, 6));
    }
    public static int getPositionLeft(int iid, int id) {
        return Integer.parseInt(get(iid, id, 7));
    }
    public static int getPositionTop(int iid, int id) {
        return Integer.parseInt(get(iid, id, 8));
    }
    public static int getMaximum(int iid, int id) {
        return Integer.parseInt(get(iid, id, 9));
    }
    public static int getMinimum(int iid, int id) {
        return Integer.parseInt(get(iid, id, 10));
    }
    public static int getDefault(int iid, int id) {
        return Integer.parseInt(get(iid, id, 11));
    }

    public static String get(int iid, int id, int index){
        String text = readFileInternalStorage();
        String word = "0";
        String[] lines = text.split("=");
        int i = 1;
        while (i < lines.length){
            if(lines[i] != null){
                String[] words = lines[i].split("/");
                if(words[1] != null && !words[1].equals("") && Integer.parseInt(words[1]) == id && words[0] != null && !words[0].equals("") && Integer.parseInt(words[0]) == iid){
                    if(index < words.length && words[index] != null && !words[index].equals("")) word = words[index];
                }
            }
            i++;
        }
        return word;
    }

    public static void writeFileInternalStorage(String text) {
        createUpdateFile("file", text, false);
    }

    public static void createUpdateFile(String fileName, String content, boolean update) {
        FileOutputStream outputStream;

        try {
            if (update) {
                outputStream = context.openFileOutput(fileName, Context.MODE_APPEND);
            } else {
                outputStream = context.openFileOutput(fileName, Context.MODE_PRIVATE);
            }
            outputStream.write(content.getBytes());
            outputStream.flush();
            outputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String readFileInternalStorage() {
        String text = "";
        try {
            FileInputStream fileInputStream = context.openFileInput("file");
            BufferedReader reader = new BufferedReader(new InputStreamReader(fileInputStream));

            StringBuffer sb = new StringBuffer();
            String line = reader.readLine();

            while (line != null) {
                sb.append(line);
                line = reader.readLine();
            }
            text = sb.toString();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return text;
    }
}
