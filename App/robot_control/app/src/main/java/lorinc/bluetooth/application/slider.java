/*
 *
 * Date: 23.4.2020
 * Author: Marek Lörinc
 *
 */
package lorinc.bluetooth.application;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Point;
import android.support.constraint.ConstraintLayout;
import android.support.constraint.ConstraintSet;
import android.text.InputType;
import android.view.Display;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import java.util.concurrent.TimeUnit;


public class slider {
    Context context;
    int id;
    int iid;
    String command = "";
    int positionTop = 0;
    int positionLeft = 0;
    int width = 0;
    int height = 0;
    int minval = 0;
    int maxval = 0;
    int defval = 0;
    SeekBar seekBar;
    RelativeLayout layout;
    RelativeLayout editmenu;
    Display display;
    ConstraintLayout mainlayout;
    public slider(int iid, int id, final Context context, Display display, RelativeLayout rl, RelativeLayout em, ConstraintLayout mainlayout, boolean old){
        this.display = display;
        this.context = context;
        this.id = id;
        this.iid = iid;
        this.mainlayout = mainlayout;
        layout = rl;
        editmenu = em;
        seekBar = new SeekBar(context);
        if(old){
            this.setCommand(savefile.getCommand(iid, id));
            this.setPositionLeft(savefile.getPositionLeft(iid, id));
            this.setPositionTop(savefile.getPositionTop(iid, id));
            this.setWidth(savefile.getWidth(iid, id));
            this.setMinval(savefile.getMinimum(iid, id));
            this.setMaxval(savefile.getMaximum(iid, id));
            this.setDefval(savefile.getDefault(iid, id));
        }else{
            this.setCommand("command");
            this.setPositionLeft(100);
            this.setPositionTop(100);
            this.setWidth(250);
            this.setMinval(0);
            this.setMaxval(10);
            this.setDefval(5);
        }
        seekBar.setProgressTintList(ColorStateList.valueOf(Color.parseColor("#1A1AEA")));
        seekBar.setThumbTintList(ColorStateList.valueOf(Color.parseColor("#1A1AD5")));
        seekBar.setBackgroundResource(R.drawable.text);
        layout.addView(seekBar);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                /*Toast.makeText(context, command+progress, Toast.LENGTH_SHORT).show();
                ControlActivity.sendCommand(command+progress);
                try {
                    TimeUnit.MILLISECONDS.sleep(20);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }*/
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                return;
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                Toast.makeText(context, command+seekBar.getProgress(), Toast.LENGTH_SHORT).show();
                ControlActivity.sendCommand(command+seekBar.getProgress());
            }
        });
    }
    public void setCommand(String cmd){
        command = cmd;
    }
    public void setPositionTop(int position){
        positionTop = position;
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(width,175);
        params.setMargins(positionLeft, positionTop, 0, 0);
        seekBar.setLayoutParams(params);
    }
    public void setPositionLeft(int position){
        positionLeft = position;
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(width,175);
        params.setMargins(positionLeft, positionTop, 0, 0);
        seekBar.setLayoutParams(params);
    }
    public void setWidth(int width){
        this.width = width;
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(width,175);
        params.setMargins(positionLeft, positionTop, 0, 0);
        seekBar.setLayoutParams(params);
    }
    public void setMinval(int minval){
        this.minval = minval;
        seekBar.setMin(minval);
    }
    public void setMaxval(int maxval){
        this.maxval = maxval;
        seekBar.setMax(maxval);
    }
    public void setDefval(int defval){
        this.defval = defval;
        seekBar.setProgress(defval);
    }
    @SuppressWarnings("all")
    public void mark(boolean all){
        seekBar.setBackgroundResource(R.drawable.textborder);
        if(all){
            seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
                @Override
                public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                    return;
                }

                @Override
                public void onStartTrackingTouch(SeekBar seekBar) {
                    for(int i = 0;i < MainActivity.LastId;i++){
                        if(MainActivity.sliders[i] != null) MainActivity.sliders[i].unmark();
                        if(MainActivity.texts[i] != null) MainActivity.texts[i].unmark();
                        if(MainActivity.sliders[i] != null) MainActivity.sliders[i].unmark();
                        if(MainActivity.consoles[i] != null) MainActivity.consoles[i].unmark();
                    }
                    MainActivity.sliders[id].mark(false);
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

                    editmenu.addView(textwidth);
                    editmenu.addView(editwidth);

                    TextView textmaxvalue = new TextView(context);
                    EditText editmaxvalue = new EditText(context);

                    RelativeLayout.LayoutParams textmaxvalueparams = new RelativeLayout.LayoutParams( RelativeLayout.LayoutParams.WRAP_CONTENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
                    textmaxvalueparams.setMargins(55, 350, 0, 0);
                    textmaxvalue.setLayoutParams(textmaxvalueparams);
                    RelativeLayout.LayoutParams editmaxvalueparams = new RelativeLayout.LayoutParams( RelativeLayout.LayoutParams.WRAP_CONTENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
                    editmaxvalueparams.setMargins(260, 310, 0, 0);
                    editmaxvalue.setLayoutParams(editmaxvalueparams);

                    textmaxvalue.setTextColor(Color.parseColor("#DDDDDD"));
                    editmaxvalue.setTextColor(Color.parseColor("#EEEEEE"));

                    textmaxvalue.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
                    editmaxvalue.setEms(3);

                    textmaxvalue.setText("Max value:");
                    editmaxvalue.setText(""+maxval);

                    editmaxvalue.setInputType(InputType.TYPE_CLASS_NUMBER);
                    editmaxvalue.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);

                    editmenu.addView(textmaxvalue);
                    editmenu.addView(editmaxvalue);

                    TextView textminvalue = new TextView(context);
                    EditText editminvalue = new EditText(context);

                    RelativeLayout.LayoutParams textminvalueparams = new RelativeLayout.LayoutParams( RelativeLayout.LayoutParams.WRAP_CONTENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
                    textminvalueparams.setMargins(55, 440, 0, 0);
                    textminvalue.setLayoutParams(textminvalueparams);
                    RelativeLayout.LayoutParams editminvalueparams = new RelativeLayout.LayoutParams( RelativeLayout.LayoutParams.WRAP_CONTENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
                    editminvalueparams.setMargins(250, 400, 0, 0);
                    editminvalue.setLayoutParams(editminvalueparams);

                    textminvalue.setTextColor(Color.parseColor("#DDDDDD"));
                    editminvalue.setTextColor(Color.parseColor("#EEEEEE"));

                    textminvalue.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
                    editminvalue.setEms(3);

                    textminvalue.setText("Min value:");
                    editminvalue.setText(""+minval);

                    editminvalue.setInputType(InputType.TYPE_CLASS_NUMBER);
                    editminvalue.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);

                    editmenu.addView(textminvalue);
                    editmenu.addView(editminvalue);

                    TextView textdefvalue = new TextView(context);
                    EditText editdefvalue = new EditText(context);

                    RelativeLayout.LayoutParams textdefvalueparams = new RelativeLayout.LayoutParams( RelativeLayout.LayoutParams.WRAP_CONTENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
                    textdefvalueparams.setMargins(55, 530, 0, 0);
                    textdefvalue.setLayoutParams(textdefvalueparams);
                    RelativeLayout.LayoutParams editdefvalueparams = new RelativeLayout.LayoutParams( RelativeLayout.LayoutParams.WRAP_CONTENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
                    editdefvalueparams.setMargins(300, 490, 0, 0);
                    editdefvalue.setLayoutParams(editdefvalueparams);

                    textdefvalue.setTextColor(Color.parseColor("#DDDDDD"));
                    editdefvalue.setTextColor(Color.parseColor("#EEEEEE"));

                    textdefvalue.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
                    editdefvalue.setEms(3);

                    textdefvalue.setText("Default value:");
                    editdefvalue.setText(""+defval);

                    editdefvalue.setInputType(InputType.TYPE_CLASS_NUMBER);
                    editdefvalue.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);

                    editmenu.addView(textdefvalue);
                    editmenu.addView(editdefvalue);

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

                    editminvalue.setOnEditorActionListener(
                            new EditText.OnEditorActionListener() {
                                @Override
                                public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                                    if(v.getText() != null && !v.getText().toString().equals("")) setMinval(Integer.parseInt(v.getText().toString()));
                                    return true;
                                }
                            }
                    );
                    editmaxvalue.setOnEditorActionListener(
                            new EditText.OnEditorActionListener() {
                                @Override
                                public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                                    if(v.getText() != null && !v.getText().toString().equals("")) setMaxval(Integer.parseInt(v.getText().toString()));
                                    return true;
                                }
                            }
                    );
                    editdefvalue.setOnEditorActionListener(
                            new EditText.OnEditorActionListener() {
                                @Override
                                public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                                    if(v.getText() != null && !v.getText().toString().equals("")) setDefval(Integer.parseInt(v.getText().toString()));
                                    return true;
                                }
                            }
                    );
                }

                @Override
                public void onStopTrackingTouch(SeekBar seekBar) {
                    return;
                }
            });
        }else{
            MainActivity.markedslider = this;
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
            seekBar.setOnTouchListener(new View.OnTouchListener() {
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
            seekBar.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                }
            });
        }
    }
    @SuppressWarnings("all")
    public void unmark(){
        seekBar.setBackgroundResource(R.drawable.text);
        if(MainActivity.markedslider != null && MainActivity.markedslider.equals(this)) MainActivity.markedslider = null;
        seekBar.setOnTouchListener(new View.OnTouchListener() {
            public boolean onTouch(View v, MotionEvent me) {
                return false;
            }
        });
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                /*Toast.makeText(context, command+seekBar.getProgress(), Toast.LENGTH_SHORT).show();
                ControlActivity.sendCommand(command+seekBar.getProgress());
                ControlActivity.sendCommand(command+progress);
                try {
                    TimeUnit.MILLISECONDS.sleep(20);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }*/
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                return;
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                Toast.makeText(context, command + seekBar.getProgress(), Toast.LENGTH_SHORT).show();
                ControlActivity.sendCommand(command + seekBar.getProgress() + "\n");
            }
        });
    }
    public void remove(){
        for(int i = 0;i < MainActivity.LastId;i++){
            if(MainActivity.sliders[i] != null && MainActivity.sliders[i].equals(this)){
                MainActivity.sliders[i].unmark();
                MainActivity.sliders[i] = null;
            }
        }
        layout.removeView(seekBar);
    }
}
