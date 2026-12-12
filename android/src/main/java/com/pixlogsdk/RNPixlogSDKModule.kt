package com.pixlogsdk

import android.content.Intent
import android.nfc.Tag
import android.util.Log
import com.facebook.react.bridge.Arguments
import com.facebook.react.bridge.ReactApplicationContext
import com.facebook.react.bridge.ReadableMap
import com.pixlogsdk.NativeRNPixlogSDKSpec

/*
 contract SDK dengan TurboModule, yg nanti diambil alih oleh manager
  flow nya, Module -> Manager -> MainApp
 */

class RNPixlogSDKModule(reactContext: ReactApplicationContext) : NativeRNPixlogSDKSpec(reactContext) {

    private val manager: RNPixlogSDKManager = RNPixlogSDKManager.getInstance()

    init {
        manager.setReactContext(reactContext)
        manager.setModule(this)
    }

    override fun getName(): String = NAME

    override fun greeting(name: String): String {
        return "Hello miaw miaw from android ${name}"
    }

    override fun push(screenName: String, data: ReadableMap?) {
        manager.push(screenName, data, currentActivity)
    }

    override fun pop() {
        manager.pop(currentActivity)
    }

    companion object {
        const val NAME = "RNPixlogSDK"
    }
}
