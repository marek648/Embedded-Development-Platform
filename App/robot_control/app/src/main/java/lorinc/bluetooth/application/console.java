/*
 *
 * Date: 25.4.2020
 * Author: Marek Lörinc
 *
 */

package lorinc.bluetooth.application;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Point;
import android.support.constraint.ConstraintLayout;
import android.support.constraint.ConstraintSet;
import android.text.InputType;
import android.view.Display;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;


public class console {
    Context context;
    int id;
    int iid;
    String command = "";
    int positionTop = 0;
    int positionLeft = 0;
    int width = 0;
    int height = 0;
    Button console;
    String text;
    RelativeLayout layout;
    RelativeLayout editmenu;
    Display display;
    ConstraintLayout mainlayout;
    public console(int iid, int id, final Context context, Display display, RelativeLayout rl, RelativeLayout em, ConstraintLayout mainlayout, boolean old){
        this.display = display;
        this.context = context;
        this.id = id;
        this.iid = iid;
        this.mainlayout = mainlayout;
        layout = rl;
        editmenu = em;
        console = new Button(context);
        console.setAllCaps(false);
        console.setGravity(Gravity.RIGHT);
        console.setGravity(Gravity.TOP);
        console.setTextColor(Color.parseColor("#EEEEEE"));
        if(old){
            this.setText(savefile.getText(iid, id));
            this.setCommand(savefile.getCommand(iid, id));
            this.setPositionLeft(savefile.getPositionLeft(iid, id));
            this.setPositionTop(savefile.getPositionTop(iid, id));
            this.setWidth(savefile.getWidth(iid, id));
            this.setHeight(savefile.getHeight(iid, id));
        }else{
            this.setText("text");
            this.setCommand("command");
            this.setPositionLeft(100);
            this.setPositionTop(100);
            this.setWidth(750);
            this.setHeight(500);
        }
        console.setBackgroundResource(R.drawable.console);
        layout.addView(console);
        console.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(context, command + " / ", Toast.LENGTH_SHORT).show();
                ControlActivity.sendCommand(command);
                setText(ControlActivity.receiveCommand());
            }
        });
    }
    public void setText(String txt){
        text = txt;
        console.setText(text);
    }
    public void setCommand(String cmd){
        command = cmd + "\n";
    }
    public void setPositionTop(int position){
        positionTop = position;
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams( RelativeLayout.LayoutParams.WRAP_CONTENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(positionLeft, positionTop, 0, 0);
        console.setLayoutParams(params);;
    }
    public void setPositionLeft(int position){
        positionLeft = position;
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams( RelativeLayout.LayoutParams.WRAP_CONTENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(positionLeft, positionTop, 0, 0);
        console.setLayoutParams(params);
    }
    public void setWidth(int width){
        this.width = width;
        console.setWidth(width);
    }
    public void setHeight(int height){
        this.height = height;
        console.setHeight(height);
    }
    @SuppressWarnings("all")
    public void mark(boolean all){
        console.setBackgroundResource(R.drawable.consoleborder);
        if(all){
            console.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    for(int i = 0;i < MainActivity.LastId;i++){
                        if(MainActivity.sliders[i] != null) MainActivity.sliders[i].unmark();
                        if(MainActivity.buttons[i] != null) MainActivity.buttons[i].unmark();
                        if(MainActivity.consoles[i] != null) MainActivity.consoles[i].unmark();
                        if(MainActivity.texts[i] != null) MainActivity.texts[i].unmark();
                    }
                    MainActivity.consoles[id].mark(false);
                    View title = editmenu.getChildAt(0);
                    View removebtn = editmenu.getChildAt(1);
                    View remove = editmenu.getChildAt(2);
                    editmenu.removeAllViews();
                    editmenu.addView(title);
                    editmenu.addView(removebtn);
                    editmenu.addView(remove);
                    editmenu.setVisibility(View.VISIBLE);
                    EditText editCommand = new EditText(context);

                    RelativeLayout.LayoutParams editCommandparams = new RelativeLayout.LayoutParams( RelativeLayout.LayoutParams.WRAP_CONTENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
                    editCommandparams.setMargins(40, 80, 0, 0);
                    editCommand.setLayoutParams(editCommandparams);

                    editCommand.setTextColor(Color.parseColor("#EEEEEE"));

                    editCommand.setTextSize(15);

                    editCommand.setEms(8);

                    editCommand.setText(command);

                    editCommand.setInputType(InputType.TYPE_TEXT_FLAG_AUTO_COMPLETE);

                    editmenu.addView(editCommand);


                    TextView textwidth = new TextView(context);
                    EditText editwidth = new EditText(context);

                    RelativeLayout.LayoutParams textwidthparams = new RelativeLayout.LayoutParams( RelativeLayout.LayoutParams.WRAP_CONTENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
                    textwidthparams.setMargins(55, 230, 0, 0);
                    textwidth.setLayoutParams(textwidthparams);
                    RelativeLayout.LayoutParams editwidthparams = new RelativeLayout.LayoutParams( RelativeLayout.LayoutParams.WRAP_CONTENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
                    editwidthparams.setMargins(180, 190, 0, 0);
                    editwidth.setLayoutParams(editwidthparams);

                    textwidth.setTextColor(Color.parseColor("#DDDDDD"));
                    editwidth.setTextColor(Color.parseColor("#EEEEEE"));

                    textwidth.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
                    editwidth.setEms(3);

                    textwidth.setText("Width:");
                    editwidth.setText(""+width);

                    editwidth.setInputType(InputType.TYPE_CLASS_NUMBER);
                    editwidth.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);

                    editmenu.addView(textwidth);
                    editmenu.addView(editwidth);

                    TextView textheight = new TextView(context);
                    EditText editheight = new EditText(context);

                    RelativeLayout.LayoutParams textheightparams = new RelativeLayout.LayoutParams( RelativeLayout.LayoutParams.WRAP_CONTENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
                    textheightparams.setMargins(55, 320, 0, 0);
                    textheight.setLayoutParams(textheightparams);
                    RelativeLayout.LayoutParams editheightparams = new RelativeLayout.LayoutParams( RelativeLayout.LayoutParams.WRAP_CONTENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
                    editheightparams.setMargins(180, 280, 0, 0);
                    editheight.setLayoutParams(editheightparams);

                    textheight.setTextColor(Color.parseColor("#DDDDDD"));
                    editheight.setTextColor(Color.parseColor("#EEEEEE"));

                    textheight.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
                    editheight.setEms(3);

                    textheight.setText("Height:");
                    editheight.setText(""+height);

                    editheight.setInputType(InputType.TYPE_CLASS_NUMBER);
                    editheight.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);

                    editmenu.addView(textheight);
                    editmenu.addView(editheight);

                    editCommand.setOnEditorActionListener(
                            new EditText.OnEditorActionListener() {
                                @Override
                                public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                                    if(v.getText() != null && !v.getText().toString().equals("")) setCommand(v.getText().toString());
                                    return true;
                                }
                            }
                    );

                    editwidth.setOnEditorActionListener(
                            new EditText.OnEditorActionListener() {
                                @Override
                                public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                                    if(v.getText() != null && !v.getText().toString().equals("")) setWidth(Integer.parseInt(v.getText().toString()));
                                    return true;
                                }
                            }
                    );
                    editheight.setOnEditorActionListener(
                            new EditText.OnEditorActionListener() {
                                @Override
                                public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                                    if(v.getText() != null && !v.getText().toString().equals("")) setHeight(Integer.parseInt(v.getText().toString()));
                                    return true;
                                }
                            }
                    );
                }
            });
        }else{
            MainActivity.markedconsole = this;
            Point size = new Point();
            display.getSize(size);
            final int maxX = size.x-width;
            final int maxY = size.y-height;
            if(positionTop > maxY/2){
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(mainlayout);
                constraintSet.removeFromVerticalChain(R.id.editmenu);
                constraintSet.connect(R.id.editmenu, ConstraintSet.TOP,  R.id.clayout, ConstraintSet.TOP);
                constraintSet.applyTo(mainlayout);
                ConstraintLayout.LayoutParams newLayoutParams = (ConstraintLayout.LayoutParams) editmenu.getLayoutParams();
                newLayoutParams.setMargins(0, 155, 25, 25);
                editmenu.setLayoutParams(newLayoutParams);
            }else{
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(mainlayout);
                constraintSet.removeFromVerticalChain(R.id.editmenu);
                constraintSet.connect(R.id.editmenu, ConstraintSet.BOTTOM,  R.id.clayout, ConstraintSet.BOTTOM);
                constraintSet.applyTo(mainlayout);
                ConstraintLayout.LayoutParams newLayoutParams = (ConstraintLayout.LayoutParams) editmenu.getLayoutParams();
                newLayoutParams.setMargins(0, 155, 25, 25);
                editmenu.setLayoutParams(newLayoutParams);
            }
            console.setOnTouchListener(new View.OnTouchListener() {
                public boolean onTouch(View v, MotionEvent me) {
                    if (me.getAction() == MotionEvent.ACTION_MOVE){
                        int x = (int)me.getRawX() - v.getWidth()/2;
                        int y = (int)((me.getRawY() - v.getHeight()*1.5)-132);
                        if(x > maxX) x = maxX;
                        if(y > maxY) y = maxY;
                        if(x < 0) x = 0;
                        if(y < 0) y = 0;
                        /*RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(v.getWidth(),  v.getHeight());
                        params.setMargins(x, y, 0, 0);
                        v.setLayoutParams(params);*/
                        setPositionTop(y);
                        setPositionLeft(x);
                        if(y > maxY/2){
                            ConstraintSet constraintSet = new ConstraintSet();
                            constraintSet.clone(mainlayout);
                            constraintSet.removeFromVerticalChain(R.id.editmenu);
                            constraintSet.connect(R.id.editmenu, ConstraintSet.TOP,  R.id.clayout, ConstraintSet.TOP);
                            constraintSet.applyTo(mainlayout);
                            ConstraintLayout.LayoutParams newLayoutParams = (ConstraintLayout.LayoutParams) editmenu.getLayoutParams();
                            newLayoutParams.setMargins(0, 155, 25, 25);
                            editmenu.setLayoutParams(newLayoutParams);
                        }else{
                            ConstraintSet constraintSet = new ConstraintSet();
                            constraintSet.clone(mainlayout);
                            constraintSet.removeFromVerticalChain(R.id.editmenu);
                            constraintSet.connect(R.id.editmenu, ConstraintSet.BOTTOM,  R.id.clayout, ConstraintSet.BOTTOM);
                            constraintSet.applyTo(mainlayout);
                            ConstraintLayout.LayoutParams newLayoutParams = (ConstraintLayout.LayoutParams) editmenu.getLayoutParams();
                            newLayoutParams.setMargins(0, 155, 25, 25);
                            editmenu.setLayoutParams(newLayoutParams);
                        }
                    }
                    return true;
                }
            });
            console.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                }
            });
        }
    }
    @SuppressWarnings("all")
    public void unmark(){
        console.setBackgroundResource(R.drawable.console);
        if(MainActivity.markedconsole != null && MainActivity.markedconsole.equals(this)) MainActivity.markedconsole = null;
        console.setOnTouchListener(new View.OnTouchListener() {
            public boolean onTouch(View v, MotionEvent me) {
                return false;
            }
        });
        console.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(context, command, Toast.LENGTH_SHORT).show();
                ControlActivity.sendCommand(command);
                setText(ControlActivity.receiveCommand());
            }
        });
    }
    public void remove(){
        for(int i = 0;i < MainActivity.LastId;i++){
            if(MainActivity.consoles[i] != null && MainActivity.consoles[i].equals(this)){
                MainActivity.consoles[i].unmark();
                MainActivity.consoles[i] = null;
            }
        }
        layout.removeView(console);
    }
}
