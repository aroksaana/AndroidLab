package com.example.lab7artemenko

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView

class PatientAdapter(private val context: Context, private val dataSource: List<Patient>) : BaseAdapter() {

    private val inflater: LayoutInflater = context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater

    override fun getCount(): Int {
        return dataSource.size
    }

    override fun getItem(position: Int): Any {
        return dataSource[position]
    }

    override fun getItemId(position: Int): Long {
        return dataSource[position].id
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val rowView = convertView ?: inflater.inflate(R.layout.list_item_patient, parent, false)

        val textViewName = rowView.findViewById(R.id.textViewName) as TextView
        val patient = getItem(position) as Patient

        textViewName.text = "${patient.firstName} ${patient.lastName}"

        return rowView
    }
}
