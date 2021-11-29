package com.example.budget_app

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

/**
 * Maria Barba 1932567
 * Cathy Tham 1944919
 * Celine Tran 1938648
 *
 * The CustomAdapter class creates a  List<ItemsViewModel> to use with the RecyclerView
 */
class CustomAdapter(private val mList: List<ItemsViewModel>) : RecyclerView.Adapter<CustomAdapter.ViewHolder>() {

    /**
     * onCreateViewHolder gets called when the CustomAdapter gets called
     */
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        // inflates the card_view_design view
        // that is used to hold list item
        val view = LayoutInflater.from(parent.context).inflate(R.layout.card_view_design, parent, false)
        //return a ViewHolder
        return ViewHolder(view)
    }

    /**
     * onBindViewHolder binds the list items to a view
     */
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val ItemsViewModel = mList[position]

        // sets the image to the imageview from our itemHolder class
        holder.categoryTextView.text=ItemsViewModel.category

        // sets the text to the textview from our itemHolder class
        holder.spendingTextView.text = ItemsViewModel.spending.toString()

    }
    /**
     *  getItemCount returns the number of the items in the list
     */
    override fun getItemCount(): Int {
        return mList.size
    }
    /**
     * Holds the views for adding it to image and text
     */
    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val categoryTextView: TextView = itemView.findViewById(R.id.categoryView)
        val spendingTextView: TextView = itemView.findViewById(R.id.totalSpending)
    }
}