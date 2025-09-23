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
            return cmd;
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        MainActivity.save();
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.control_layout)
        this.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        savefile.setContext(context);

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
            if(iid <= 0){
                iid = 0
            }else{
                iid--
                loadInterface(iid, false)
                name.setText(""+iid)
            }
            if(iid == 0) name.setText("Default")
        })
        rightarrow.setOnClickListener(View.OnClickListener {
            createmenuremove.callOnClick()
            editmenuremove.callOnClick()
            iid++;
            loadInterface(iid, false)
            name.setText(""+iid)
            if(iid == 0) name.setText("Default")
        })
        loadInterface(0, true)
    }
    private fun loadInterface(iid: Int, firstload:Boolean){
        if(!firstload) MainActivity.save();
        val display = windowManager.defaultDisplay
        val editmenu = findViewById(R.id.editmenu) as RelativeLayout
        val mainlayout = findViewById(R.id.clayout) as ConstraintLayout
        (findViewById(R.id.rlayout) as RelativeLayout).removeAllViews()
        var id = 0
        while(id <= MainActivity.LastId){
            if(savefile.getType(iid, id).equals("text")) {
                MainActivity.texts[id] = textView(iid, id, context, display, findViewById(R.id.rlayout) as RelativeLayout, editmenu, mainlayout, true)
            }
            if(savefile.getType(iid, id).equals("button")) {
                MainActivity.buttons[id] = button(iid, id, context, display, findViewById(R.id.rlayout) as RelativeLayout, editmenu, mainlayout, true)
            }
            if(savefile.getType(iid, id).equals("slider")) {
                MainActivity.sliders[id] = slider(iid, id, context, display, findViewById(R.id.rlayout) as RelativeLayout, editmenu, mainlayout, true)
            }
            if(savefile.getType(iid, id).equals("console")) {
                MainActivity.consoles[id] = console(iid, id, context, display, findViewById(R.id.rlayout) as RelativeLayout, editmenu, mainlayout, true)
            }
            id++;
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
