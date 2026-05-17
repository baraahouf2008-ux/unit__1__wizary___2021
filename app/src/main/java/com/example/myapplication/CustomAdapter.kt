package com.example.myapplication

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import kotlinx.android.synthetic.main.item_layout.view.*

class CustomAdapter(context: Context, private val objects: Array<out String>,
                    private val number: Array<out String>,
                    private val price: Array<out String>) :
    ArrayAdapter<String>(context, R.layout.item_layout, objects) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {

        val l=LayoutInflater.from(context)
        val v=l.inflate(R.layout.item_layout,parent,false)
        v.textView5.text=objects[position]
        v.textView6.text=number[position]
        v.textView7.text=price[position]

        return v
    }
}