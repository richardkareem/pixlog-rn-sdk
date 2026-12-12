package com.pixlogsdk.components

import android.content.Context
import android.view.View

interface CoilImageDelegate {
    fun createView(context: Context): View
    fun loadImage(view: View, url: String?)
    fun setResizeMode(view: View, resizeMode: String?) {} // ada {} brti ga wajib di ovveride
    fun onDropView(view: View) {} // ada {} brti ga wajib di ovveride
}