package com.pixlogsdk.components.coilimage

import android.view.View
import com.facebook.react.module.annotations.ReactModule
import com.facebook.react.uimanager.SimpleViewManager
import com.facebook.react.uimanager.ThemedReactContext
import com.facebook.react.uimanager.ViewManagerDelegate
import com.facebook.react.uimanager.annotations.ReactProp
import com.facebook.react.viewmanagers.CoilImageManagerDelegate
import com.facebook.react.viewmanagers.CoilImageManagerInterface
import com.pixlogsdk.RNPixlogSDKManager
import com.pixlogsdk.components.CoilImageDelegate

@ReactModule(name = CoilImageManager.REACT_CLASS)
class CoilImageManager(
    private val imageDelegate: CoilImageDelegate? = null
) : SimpleViewManager<View>(),
    CoilImageManagerInterface<View> {

    private val delegate: ViewManagerDelegate<View> =
        CoilImageManagerDelegate(this)

    private fun resolveDelegate(): CoilImageDelegate? =
        imageDelegate ?: RNPixlogSDKManager.getInstance().getCoilImageDelegate()

    override fun getDelegate(): ViewManagerDelegate<View> = delegate

    override fun getName(): String = REACT_CLASS

    override fun createViewInstance(context: ThemedReactContext): View {
        return resolveDelegate()?.createView(context) ?: View(context)
    }

    @ReactProp(name = "sourceUrl")
    override fun setSourceUrl(view: View, value: String?) {
        resolveDelegate()?.loadImage(view, value)
    }

    @ReactProp(name = "resizeMode")
    override fun setResizeMode(view: View, value: String?) {
        resolveDelegate()?.setResizeMode(view, value)
    }

    override fun onDropViewInstance(view: View) {
        resolveDelegate()?.onDropView(view)
        super.onDropViewInstance(view)
    }

    companion object {
        const val REACT_CLASS = "CoilImage"
    }
}