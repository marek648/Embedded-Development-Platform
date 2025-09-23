/*
 *
 * Date: 22.4.2020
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
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;

public class textView {
    Context context;
    int id;
    int iid;
    int positionTop = 0;
    int positionLeft = 0;
    int size = 0;
    TextView textView;
    String text;
    RelativeLayout layout;
    RelativeLayout editmenu;
    Display display;
    ConstraintLayout mainlayout;
    public textView(int iid, int id, final Context context, Display display, RelativeLayout rl, RelativeLayout em, ConstraintLayout mainlayout, boolean old){
        this.display = display;
        this.context = context;
        this.id = id;
        this.iid = iid;
        this.mainlayout = mainlayout;
        layout = rl;
        editmenu = em;
        textView = new TextView(context);
        if(old){
            this.setText(savefile.getText(iid, id));
            this.setPositionLeft(savefile.getPositionLeft(iid, id));
            this.setPositionTop(savefile.getPositionTop(iid, id));
            this.setSize(savefile.getWidth(iid, id));
        }else{
            this.setText("text");
            this.setPositionLeft(100);
            this.setPositionTop(100);
            this.setSize(20);
        }
        textView.setBackgroundResource(R.drawable.text);
        layout.addView(textView);
    }
    public void setText(String txt){
        text = txt;
        textView.setText(text);
    }
    public void setPositionTop(int position){
        positionTop = position;
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams( RelativeLayout.LayoutParams.WRAP_CONTENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(positionLeft, positionTop, 0, 0);
        textView.setLayoutParams(params);
    }
    public void setPositionLeft(int position){
        positionLeft = position;
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams( RelativeLayout.LayoutParams.WRAP_CONTENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(positionLeft, positionTop, 0, 0);
        textView.setLayoutParams(params);
    }
    public void setSize(int size){
        this.size = size;
        textView.setTextSize(size);
    }
    @SuppressWarnings("all")
    public void mark(boolean all){
        textView.setBackgroundResource(R.drawable.textborder);
        if(all){
            textView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    for(int i = 0;i < MainActivity.LastId;i++){
                        if(MainActivity.sliders[i] != null) MainActivity.sliders[i].unmark();
                        if(MainActivity.buttons[i] != null) MainActivity.buttons[i].unmark();
                        if(MainActivity.texts[i] != null) MainActivity.texts[i].unmark();
                        if(MainActivity.consoles[i] != null) MainActivity.consoles[i].unmark();
                    }
                    MainActivity.texts[id].mark(false);
                    View title = editmenu.getChildAt(0);
                    View removebtn = editmenu.getChildAt(1);
                    View remove = editmenu.getChildAt(2);
                    editmenu.removeAllViews();
                    editmenu.addView(title);
                    editmenu.addView(removebtn);
                    editmenu.addView(remove);
                    editmenu.setVisibility(View.VISIBLE);
                    EditText editText = new EditText(context);

                    RelativeLayout.LayoutParams editTextparams = new RelativeLayout.LayoutParams( RelativeLayout.LayoutParams.WRAP_CONTENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
                    editTextparams.setMargins(40, 80, 0, 0);
                    editText.setLayoutParams(editTextparams);

                    editText.setTextColor(Color.parseColor("#EEEEEE"));

                    editText.setTextSize(15);

                    editText.setEms(8);

                    editText.setText(text);

                    editText.setInputType(InputType.TYPE_TEXT_FLAG_AUTO_COMPLETE);

                    editmenu.addView(editText);

                    TextView textsize = new TextView(context);
                    EditText editsize = new EditText(context);

                    RelativeLayout.LayoutParams textsizeparams = new RelativeLayout.LayoutParams( RelativeLayout.LayoutParams.WRAP_CONTENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
                    textsizeparams.setMargins(55, 230, 0, 0);
                    textsize.setLayoutParams(textsizeparams);
                    RelativeLayout.LayoutParams editsizeparams = new RelativeLayout.LayoutParams( RelativeLayout.LayoutParams.WRAP_CONTENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
                    editsizeparams.setMargins(180, 190, 0, 0);
                    editsize.setLayoutParams(editsizeparams);

                    textsize.setTextColor(Color.parseColor("#DDDDDD"));
                    editsize.setTextColor(Color.parseColor("#EEEEEE"));

                    textsize.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
                    editsize.setEms(3);

                    textsize.setText("Size:");
                    editsize.setText(""+size);

                    editsize.setInputType(InputType.TYPE_CLASS_NUMBER);
                    editsize.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);

                    editmenu.addView(textsize);
                    editmenu.addView(editsize);

                    editText.setOnEditorActionListener(
                            new EditText.OnEditorActionListener() {
                                @Override
                                public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                                    if(v.getText() != null && !v.getText().toString().equals("")) setText(v.getText().toString());
                                    return true;
                                }
                            }
                    );


                    editsize.setOnEditorActionListener(
                            new EditText.OnEditorActionListener() {
                                @Override
                                public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                                    if(v.getText() != null && !v.getText().toString().equals("")) setSize(Integer.parseInt(v.getText().toString()));
                                    return true;
                                }
                            }
                    );
                }
            });
        }else{
            MainActivity.markedtext = this;
            Point size = new Point();
            display.getSize(size);;
            final int maxX = size.x-textView.getWidth();
            final int maxY = size.y-textView.getHeight();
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
            textView.setOnTouchListener(new View.OnTouchListener() {
                public boolean onTouch(View v, MotionEvent me) {
                    if (me.getAction() == MotionEvent.ACTION_MOVE  ){
                        Point size = new Point();
                        display.getSize(size);
                        int x = (int)me.getRawX() - v.getWidth()/2;
                        int y = (int)((me.getRawY() - v.getHeight()*1.5)-132);
                        if(x > maxX) x = maxX;
                        if(y > maxY) y = maxY;
                        if(x < 0) x = 0;
                        if(y < 0) y = 0;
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
            textView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                }
            });
        }
    }
    @SuppressWarnings("all")
    public void unmark(){
        textView.setBackgroundResource(R.drawable.text);
        textView.setOnTouchListener(new View.OnTouchListener() {
            public boolean onTouch(View v, MotionEvent me) {
                return false;
            }
        });
        if(MainActivity.markedtext != null && MainActivity.markedtext.equals(this)) MainActivity.markedtext = null;
        textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });
    }
    public void remove(){
        for(int i = 0;i < MainActivity.LastId;i++){
            if(MainActivity.texts[i] != null && MainActivity.texts[i].equals(this)){
                MainActivity.texts[i].unmark();
                MainActivity.texts[i] = null;
            }
        }
        layout.removeView(textView);
    }
}
