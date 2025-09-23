/*
 *
 * Date: 18.4.2020
 * Author: Marek Lörinc
 *
 */

package lorinc.bluetooth.application

import android.app.ProgressDialog
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothSocket
import android.content.Context
import android.content.pm.ActivityInfo
import android.os.AsyncTask
import android.os.Bundle
import android.support.constraint.ConstraintLayout
import android.support.v7.app.AppCompatActivity
import android.util.Log
import android.view.View
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.TextView
import java.io.IOException
import java.util.*


class ControlActivity: AppCompatActivity() {
    var maxinterfaces = 5
    var iid = 0
    var context: Context = this
    companion object {
        var m_myUUID: UUID = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB")
        var m_bluetoothSocket: BluetoothSocket? = null
        lateinit var m_progress: ProgressDialog
        lateinit var m_bluetoothAdapter: BluetoothAdapter
        var m_isConnected: Boolean = false
        lateinit var m_address: String
        @JvmStatic
        fun sendCommand(input: String) {
            if (Companion.m_bluetoothSocket != null) {
                try{
                    Companion.m_bluetoothSocket!!.outputStream.write(input.toByteArray())
                } catch(e: IOException) {
                    e.printStackTrace()
                }
            }
        }
        @JvmStatic
        fun receiveCommand(): String? {
            var cmd = ""
            return cmd
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        MainActivity.save()
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.control_layout)
        this.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        savefile.context = context

        m_address = intent.getStringExtra(SelectDeviceActivity.EXTRA_ADDRESS)

        ConnectToDevice(this).execute()
        val display = windowManager.defaultDisplay

        val create = findViewById(R.id.createbutton) as ImageView
        val createtext = findViewById(R.id.createtext) as TextView
        val createbtn = findViewById(R.id.createbtn) as TextView
        val createsldr = findViewById(R.id.createsldr) as TextView
        //val createconsole = findViewById(R.id.createconsole) as TextView
        val createmenu = findViewById(R.id.createmenu) as RelativeLayout
        val createmenuremove = findViewById(R.id.createmenuremove) as ImageView

        val mainlayout = findViewById(R.id.clayout) as ConstraintLayout

        val edit = findViewById(R.id.editbutton) as ImageView
        val editmenu = findViewById(R.id.editmenu) as RelativeLayout
        val editmenuremove = findViewById(R.id.editmenuremove) as ImageView
        val remove = findViewById(R.id.removeV) as TextView

        val leftarrow = findViewById(R.id.leftarrow) as ImageView
        val rightarrow = findViewById(R.id.rightarrow) as ImageView
        val name = findViewById(R.id.name) as TextView


        create.setOnClickListener(View.OnClickListener {
            editmenuremove.callOnClick()
            createmenu.visibility = View.VISIBLE
            createtext.setVisibility(View.VISIBLE)
            createbtn.setVisibility(View.VISIBLE)
            createsldr.setVisibility(View.VISIBLE)
            //createconsole.setVisibility(View.VISIBLE)
        })
        createmenuremove.setOnClickListener(View.OnClickListener { createmenu.visibility = View.INVISIBLE })
        createtext.setOnClickListener(View.OnClickListener {
            MainActivity.texts[MainActivity.LastId] = textView(iid, MainActivity.LastId, context, display, findViewById(R.id.rlayout) as RelativeLayout, editmenu, mainlayout, false)
            MainActivity.LastId++
        })
        createbtn.setOnClickListener(View.OnClickListener {
            MainActivity.buttons[MainActivity.LastId] = button(iid, MainActivity.LastId, context, display, findViewById(R.id.rlayout) as RelativeLayout, editmenu, mainlayout, false)
            MainActivity.LastId++
        })
        createsldr.setOnClickListener(View.OnClickListener {
            MainActivity.sliders[MainActivity.LastId] = slider(iid, MainActivity.LastId, context, display, findViewById(R.id.rlayout) as RelativeLayout, editmenu, mainlayout, false)
            MainActivity.LastId++
        })
        /*createconsole.setOnClickListener(View.OnClickListener {
            MainActivity.consoles[MainActivity.LastId] = console(iid, MainActivity.LastId, context, display, findViewById(R.id.rlayout) as RelativeLayout, editmenu, mainlayout, false)
            MainActivity.LastId++
        })*/


        edit.setOnClickListener(View.OnClickListener {
            createmenuremove.callOnClick()
            for (i in 0 until MainActivity.LastId) {
                if (MainActivity.consoles[i] != null) MainActivity.consoles[i].mark(true)
                if (MainActivity.sliders[i] != null) MainActivity.sliders[i].mark(true)
                if (MainActivity.buttons[i] != null) MainActivity.buttons[i].mark(true)
                if (MainActivity.texts[i] != null) MainActivity.texts[i].mark(true)
            }
        })
        editmenuremove.setOnClickListener(View.OnClickListener {
            editmenu.visibility = View.INVISIBLE
            for (i in 0 until MainActivity.LastId) {
                if (MainActivity.consoles[i] != null) MainActivity.consoles[i].unmark()
                if (MainActivity.sliders[i] != null) MainActivity.sliders[i].unmark()
                if (MainActivity.buttons[i] != null) MainActivity.buttons[i].unmark()
                if (MainActivity.texts[i] != null) MainActivity.texts[i].unmark()
            }
        })
        remove.setOnClickListener(View.OnClickListener {
            if (MainActivity.markedtext != null) MainActivity.markedtext.remove()
            if (MainActivity.markedbutton != null) MainActivity.markedbutton.remove()
            if (MainActivity.markedslider != null) MainActivity.markedslider.remove()
            if (MainActivity.markedconsole != null) MainActivity.markedconsole.remove()
            editmenuremove.callOnClick()
        })
        leftarrow.setOnClickListener(View.OnClickListener {
            createmenuremove.callOnClick()
            editmenuremove.callOnClick()
            iid--
            if(iid < 0)  iid = maxinterfaces
            loadInterface(iid, false)
            name.setText("" + iid)
            if(iid == 0) name.setText("Default")
        })
        rightarrow.setOnClickListener(View.OnClickListener {
            createmenuremove.callOnClick()
            editmenuremove.callOnClick()
            iid++
            if(iid > maxinterfaces)  iid = 0
            loadInterface(iid, false)
            name.setText("" + iid)
            if(iid == 0) name.setText("Default")
        })

        if (MainActivity.LastId == 0){
            MainActivity.buttons[MainActivity.LastId] = button(0, MainActivity.LastId, context, display, findViewById(R.id.rlayout) as RelativeLayout, editmenu, mainlayout, false)
            MainActivity.buttons[MainActivity.LastId].setText("UP")
            MainActivity.buttons[MainActivity.LastId].setCommand("UP")
            MainActivity.buttons[MainActivity.LastId].setPositionLeft(390)
            MainActivity.buttons[MainActivity.LastId].setPositionTop(250)
            MainActivity.buttons[MainActivity.LastId].setWidth(300)
            MainActivity.buttons[MainActivity.LastId].setHeight(150)
            MainActivity.LastId++

            MainActivity.buttons[MainActivity.LastId] = button(0, MainActivity.LastId, context, display, findViewById(R.id.rlayout) as RelativeLayout, editmenu, mainlayout, false)
            MainActivity.buttons[MainActivity.LastId].setText("STOP")
            MainActivity.buttons[MainActivity.LastId].setCommand("STOP")
            MainActivity.buttons[MainActivity.LastId].setPositionLeft(390)
            MainActivity.buttons[MainActivity.LastId].setPositionTop(425)
            MainActivity.buttons[MainActivity.LastId].setWidth(300)
            MainActivity.buttons[MainActivity.LastId].setHeight(150)
            MainActivity.LastId++

            MainActivity.buttons[MainActivity.LastId] = button(0, MainActivity.LastId, context, display, findViewById(R.id.rlayout) as RelativeLayout, editmenu, mainlayout, false)
            MainActivity.buttons[MainActivity.LastId].setText("DOWN")
            MainActivity.buttons[MainActivity.LastId].setCommand("DOWN")
            MainActivity.buttons[MainActivity.LastId].setPositionLeft(390)
            MainActivity.buttons[MainActivity.LastId].setPositionTop(600)
            MainActivity.buttons[MainActivity.LastId].setWidth(300)
            MainActivity.buttons[MainActivity.LastId].setHeight(150)
            MainActivity.LastId++

            MainActivity.buttons[MainActivity.LastId] = button(0, MainActivity.LastId, context, display, findViewById(R.id.rlayout) as RelativeLayout, editmenu, mainlayout, false)
            MainActivity.buttons[MainActivity.LastId].setText("LEFT")
            MainActivity.buttons[MainActivity.LastId].setCommand("LEFT")
            MainActivity.buttons[MainActivity.LastId].setPositionLeft(65)
            MainActivity.buttons[MainActivity.LastId].setPositionTop(425)
            MainActivity.buttons[MainActivity.LastId].setWidth(300)
            MainActivity.buttons[MainActivity.LastId].setHeight(150)
            MainActivity.LastId++

            MainActivity.buttons[MainActivity.LastId] = button(0, MainActivity.LastId, context, display, findViewById(R.id.rlayout) as RelativeLayout, editmenu, mainlayout, false)
            MainActivity.buttons[MainActivity.LastId].setText("RIGHT")
            MainActivity.buttons[MainActivity.LastId].setCommand("RIGHT")
            MainActivity.buttons[MainActivity.LastId].setPositionLeft(715)
            MainActivity.buttons[MainActivity.LastId].setPositionTop(425)
            MainActivity.buttons[MainActivity.LastId].setWidth(300)
            MainActivity.buttons[MainActivity.LastId].setHeight(150)
            MainActivity.LastId++


            MainActivity.texts[MainActivity.LastId] = textView(0, MainActivity.LastId, context, display, findViewById(R.id.rlayout) as RelativeLayout, editmenu, mainlayout, false)
            MainActivity.texts[MainActivity.LastId].setText("Servo 1")
            MainActivity.texts[MainActivity.LastId].setPositionLeft(15)
            MainActivity.texts[MainActivity.LastId].setPositionTop(800)
            MainActivity.texts[MainActivity.LastId].setSize(12)
            MainActivity.LastId++
            MainActivity.sliders[MainActivity.LastId] = slider(0, MainActivity.LastId, context, display, findViewById(R.id.rlayout) as RelativeLayout, editmenu, mainlayout, false)
            MainActivity.sliders[MainActivity.LastId].setCommand("SA")
            MainActivity.sliders[MainActivity.LastId].setPositionLeft(30)
            MainActivity.sliders[MainActivity.LastId].setPositionTop(820)
            MainActivity.sliders[MainActivity.LastId].setWidth(900)
            MainActivity.sliders[MainActivity.LastId].setDefval(50)
            MainActivity.sliders[MainActivity.LastId].setMaxval(100)
            MainActivity.sliders[MainActivity.LastId].setMinval(0)
            MainActivity.LastId++

            MainActivity.texts[MainActivity.LastId] = textView(0, MainActivity.LastId, context, display, findViewById(R.id.rlayout) as RelativeLayout, editmenu, mainlayout, false)
            MainActivity.texts[MainActivity.LastId].setText("Servo 2")
            MainActivity.texts[MainActivity.LastId].setPositionLeft(15)
            MainActivity.texts[MainActivity.LastId].setPositionTop(970)
            MainActivity.texts[MainActivity.LastId].setSize(12)
            MainActivity.LastId++
            MainActivity.sliders[MainActivity.LastId] = slider(0, MainActivity.LastId, context, display, findViewById(R.id.rlayout) as RelativeLayout, editmenu, mainlayout, false)
            MainActivity.sliders[MainActivity.LastId].setCommand("SB")
            MainActivity.sliders[MainActivity.LastId].setPositionLeft(30)
            MainActivity.sliders[MainActivity.LastId].setPositionTop(990)
            MainActivity.sliders[MainActivity.LastId].setWidth(900)
            MainActivity.sliders[MainActivity.LastId].setDefval(50)
            MainActivity.sliders[MainActivity.LastId].setMaxval(100)
            MainActivity.sliders[MainActivity.LastId].setMinval(0)
            MainActivity.LastId++
        }
        else {
            loadInterface(0, true)
        }
    }
    private fun loadInterface(iid: Int, firstload:Boolean){
        val display = windowManager.defaultDisplay
        val editmenu = findViewById(R.id.editmenu) as RelativeLayout
        val mainlayout = findViewById(R.id.clayout) as ConstraintLayout
        val layout = findViewById(R.id.rlayout) as RelativeLayout

        if(firstload){
            var iid1 = 0
            while(iid1 <= maxinterfaces){
                var id = 0
                while(id <= MainActivity.LastId){
                    if(savefile.getType(iid1, id).equals("text")) {
                        MainActivity.texts[id] = textView(iid1, id, context, display, layout, editmenu, mainlayout, true)
                    }
                    if(savefile.getType(iid1, id).equals("button")) {
                        MainActivity.buttons[id] = button(iid1, id, context, display, layout, editmenu, mainlayout, true)
                    }
                    if(savefile.getType(iid1, id).equals("slider")) {
                        MainActivity.sliders[id] = slider(iid1, id, context, display, layout, editmenu, mainlayout, true)
                    }
                    if(savefile.getType(iid1, id).equals("console")) {
                        MainActivity.consoles[id] = console(iid1, id, context, display, layout, editmenu, mainlayout, true)
                    }
                    id++
                }
                iid1++
            }

        }

        MainActivity.save()

        layout.removeAllViews()

        var id = 0
        while(id <= MainActivity.LastId){
            if (MainActivity.texts[id] != null && MainActivity.texts[id].iid == iid) {
                layout.addView(MainActivity.texts[id].textView)
            } else if (MainActivity.buttons[id] != null && MainActivity.buttons[id].iid == iid) {
                layout.addView(MainActivity.buttons[id].button)
            } else if (MainActivity.sliders[id] != null && MainActivity.sliders[id].iid == iid) {
                layout.addView(MainActivity.sliders[id].seekBar)
            } else if (MainActivity.consoles[id] != null && MainActivity.consoles[id].iid == iid) {
                layout.addView(MainActivity.consoles[id].console)
            }
            id++
        }
    }

    private fun disconnect() {
        if (m_bluetoothSocket != null) {
            try {
                m_bluetoothSocket!!.close()
                m_bluetoothSocket = null
                m_isConnected = false
            } catch (e: IOException) {
                e.printStackTrace()
            }
        }
        finish()
    }

    private class ConnectToDevice(c: Context) : AsyncTask<Void, Void, String>() {
        private var connectSuccess: Boolean = true
        private val context: Context

        init {
            this.context = c
        }

        override fun onPreExecute() {
            super.onPreExecute()
            m_progress = ProgressDialog.show(context, "Connecting...", "")
        }

        override fun doInBackground(vararg p0: Void?): String? {
            try {
                if (m_bluetoothSocket == null || !m_isConnected) {
                    m_bluetoothAdapter = BluetoothAdapter.getDefaultAdapter()
                    val device: BluetoothDevice = m_bluetoothAdapter.getRemoteDevice(m_address)
                    m_bluetoothSocket = device.createInsecureRfcommSocketToServiceRecord(m_myUUID)
                    BluetoothAdapter.getDefaultAdapter().cancelDiscovery()
                    m_bluetoothSocket!!.connect()
                }
            } catch (e: IOException) {
                connectSuccess = false
                e.printStackTrace()
            }
            return null
        }

        override fun onPostExecute(result: String?) {
            super.onPostExecute(result)
            if (!connectSuccess) {
                Log.i("data", "couldn't connect")
            } else {
                m_isConnected = true
            }
            m_progress.dismiss()
        }
    }
}
