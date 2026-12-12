package com.pixlogsdk

import android.app.Activity
import com.facebook.react.bridge.ReadableMap

interface RNPixlogSDKDelegate {
    fun push(screenName: String, data: ReadableMap?, currentActivity: Activity?)
    fun pop(currentActivity: Activity?)
}