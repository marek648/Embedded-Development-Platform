package lorinc.bluetooth.application;

import android.support.v7.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    public static textView[] texts = new textView[1000];
    public static button[] buttons = new button[1000];
    public static slider[] sliders = new slider[1000];
    public static console[] consoles = new console[1000];
    public static button markedbutton;
    public static textView markedtext;
    public static slider markedslider;
    public static console markedconsole;
    public static int LastId = savefile.getLastId();

    public static void save() {
        String txt = LastId + "=";
        int id = 0;
        while (id <= LastId) {
            String type = "0";
            if(texts[id] != null){
                txt = txt + texts[id].iid + "/" + id + "/" + "text" + "/" + texts[id].text + "/" + "0" + "/" + texts[id].size + "/" + "0" + "/" + texts[id].positionLeft + "/" + texts[id].positionTop + "/" + "0" + "/" + "0" + "/" + "0" + "=";
            }
            else if(buttons[id] != null){
                txt = txt + buttons[id].iid + "/" + id + "/" + "button" + "/" + buttons[id].text + "/" + buttons[id].command + "/" + buttons[id].width + "/" + buttons[id].height + "/" + buttons[id].positionLeft + "/" + buttons[id].positionTop + "/" + "0" + "/" + "0" + "/" + "0" + "=";
            }
            else if(sliders[id] != null){
                txt = txt + sliders[id].iid + "/" + id + "/" + "slider" + "/" + "0" + "/" + sliders[id].command + "/" + sliders[id].width + "/" + sliders[id].height + "/" + sliders[id].positionLeft + "/" + sliders[id].positionTop + "/" + sliders[id].maxval + "/" + sliders[id].minval + "/" + sliders[id].defval + "=";
            }
            else if(consoles[id] != null){
                txt = txt + consoles[id].iid + "/" + id + "/" + "console" + "/" + consoles[id].text + "/" + consoles[id].command + "/" + consoles[id].width + "/" + consoles[id].height + "/" + consoles[id].positionLeft + "/" + consoles[id].positionTop + "/" + "0" + "/" + "0" + "/" + "0" + "=";
            }
            id++;
        }
        savefile.writeFileInternalStorage(txt);
        /*int iid = 0;
        while (iid <= 5){
            int id = 0;
            while (id <= LastId){
                if(texts[id] != null){
                    savefile.setType(iid, id, "text");
                    savefile.setText(iid, id, texts[id].text);
                    savefile.setWidth(iid, id, texts[id].size);
                    savefile.setPositionTop(iid, id, texts[id].positionTop);
                    savefile.setPositionLeft(iid, id, texts[id].positionLeft);
                }
                else if(buttons[id] != null){
                    savefile.setType(iid, id, "button");
                    savefile.setText(iid, id, buttons[id].text);
                    savefile.setCommand(iid, id, buttons[id].command);
                    savefile.setWidth(iid, id, buttons[id].width);
                    savefile.setHeight(iid, id, buttons[id].height);
                    savefile.setPositionTop(iid, id, buttons[id].positionTop);
                    savefile.setPositionLeft(iid, id, buttons[id].positionLeft);
                }
                else if(sliders[id] != null){
                    savefile.setType(iid, id, "slider");
                    savefile.setCommand(iid, id, sliders[id].command);
                    savefile.setPositionTop(iid, id, sliders[id].positionTop);
                    savefile.setPositionLeft(iid, id, sliders[id].positionLeft);
                    savefile.setWidth(iid, id, sliders[id].width);
                    savefile.setMinimum(iid, id, sliders[id].minval);
                    savefile.setMaximum(iid, id, sliders[id].maxval);
                    savefile.setDefault(iid, id, sliders[id].defval);
                }
                else if(consoles[id] != null){
                    savefile.setType(iid, id, "console");
                    savefile.setText(iid, id, consoles[id].text);
                    savefile.setCommand(iid, id, consoles[id].command);
                    savefile.setWidth(iid, id, consoles[id].width);
                    savefile.setHeight(iid, id, consoles[id].height);
                    savefile.setPositionTop(iid, id, consoles[id].positionTop);
                    savefile.setPositionLeft(iid, id, consoles[id].positionLeft);
                }
            }
        }
        savefile.setLastId(MainActivity.LastId);*/
    }
}
