package com.pixlogsdk

import com.facebook.react.BaseReactPackage
import com.facebook.react.bridge.NativeModule
import com.facebook.react.bridge.ReactApplicationContext
import com.facebook.react.module.model.ReactModuleInfo
import com.facebook.react.module.model.ReactModuleInfoProvider
import com.pixlogsdk.components.CoilImageDelegate
import com.pixlogsdk.components.coilimage.CoilImageManager
import com.facebook.react.uimanager.ViewManager

/*
 Register BaseReactPackage (contract antara Android dengan New Arch)
 */
class RNPixlogSDKPackage(
    private val coilImageDelegate: CoilImageDelegate? = null
) : BaseReactPackage() {

     override fun createViewManagers(reactContext: ReactApplicationContext): List<ViewManager<*, *>> {
         return listOf(
             CoilImageManager(coilImageDelegate)
         )
     }
    override fun getModule(name: String, reactContext: ReactApplicationContext): NativeModule? =
        if (name == RNPixlogSDKModule.NAME) {
            RNPixlogSDKModule(reactContext)
        } else {
            null
        }

    override fun getReactModuleInfoProvider() = ReactModuleInfoProvider {
        mapOf(
            RNPixlogSDKModule.NAME to ReactModuleInfo(
                name = RNPixlogSDKModule.NAME,
                className = RNPixlogSDKModule.NAME,
                canOverrideExistingModule = false,
                needsEagerInit = false,
                isCxxModule = false,
                isTurboModule = true
            )
        )
    }
}
