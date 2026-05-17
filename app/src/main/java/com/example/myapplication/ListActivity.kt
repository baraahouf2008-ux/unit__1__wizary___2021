package com.example.myapplication

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import kotlinx.android.synthetic.main.activity_list.*

class ListActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list)

        val name= arrayOf("شركة فايزر","شركة موديرنا","شركة أسترازينيكا","شركة جونسون","شركة سينوفارم")
        val number= arrayOf("2","2","3","1","2")
        val price= arrayOf("30","33","40","50","25")
        val effictive= arrayOf("95%","99%","98%","88%","90%")

        val m=CustomAdapter(this,name,number,price)
        list.adapter=m

        list.setOnItemClickListener { adapterView, view, i, l ->
        val i=effictive[i]
            Toast.makeText(this,"نسبة الجرعة:$i",Toast.LENGTH_SHORT).show()

        }
    }
}