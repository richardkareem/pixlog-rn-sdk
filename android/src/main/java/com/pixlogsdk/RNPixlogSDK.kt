package com.pixlogsdk

import com.pixlogsdk.components.CoilImageDelegate

class RNPixlogSDK {
    companion object {
        @Volatile
        private var sharedInstance : RNPixlogSDK? = null
        fun getInstance(): RNPixlogSDK =
            sharedInstance ?: synchronized(this){
                sharedInstance ?: RNPixlogSDK()
            }.also { sharedInstance = it }
    }

    fun setDelegate(delegate: RNPixlogSDKDelegate){
        RNPixlogSDKManager.getInstance().setDelegate(delegate)
    }

    fun setCoilImageDelegate(delegate: CoilImageDelegate){
        RNPixlogSDKManager.getInstance().setCoilImageDelegate(delegate)
    }
}