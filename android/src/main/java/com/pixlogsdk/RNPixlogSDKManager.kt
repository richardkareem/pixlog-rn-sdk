package com.pixlogsdk

import android.app.Activity
import com.facebook.react.bridge.ReactApplicationContext
import com.facebook.react.bridge.ReadableMap
import com.pixlogsdk.components.CoilImageDelegate

/*
 manager ini kayak business logic dari sdk
 karena make delegate, yg handle dari main app
 */
class RNPixlogSDKManager private constructor() {

    private var reactContext: ReactApplicationContext? = null
    private var delegate: RNPixlogSDKDelegate? = null
    private var coilImageDelegate: CoilImageDelegate? = null
    private var module: RNPixlogSDKModule? = null

    companion object {
        @Volatile
        private var instance: RNPixlogSDKManager? = null

        fun getInstance(): RNPixlogSDKManager {
            return instance ?: synchronized(this) {
                instance ?: RNPixlogSDKManager().also { instance = it }
            }
        }
    }

    fun setReactContext(ctx: ReactApplicationContext) {
        reactContext = ctx
    }

    fun setDelegate(_delegate: RNPixlogSDKDelegate) {
        delegate = _delegate
    }

    fun setCoilImageDelegate(_delegate: CoilImageDelegate) {
        coilImageDelegate = _delegate
    }

    fun getCoilImageDelegate(): CoilImageDelegate? = coilImageDelegate

    fun setModule(_module: RNPixlogSDKModule) {
        module = _module
    }

    fun push(
        screenName: String,
        data: ReadableMap?,
        currentActivity: Activity?
    ) {
        delegate?.push(screenName, data, currentActivity)
    }

    fun pop(currentActivity: Activity?) {
        delegate?.pop(currentActivity)
    }
}