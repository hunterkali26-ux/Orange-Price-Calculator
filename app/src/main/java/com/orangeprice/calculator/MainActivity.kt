package com.orangeprice.calculator

import android.annotation.SuppressLint
import android.content.pm.ActivityInfo
import android.os.Bundle
import android.view.View
import android.view.WindowInsetsController
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var webView: WebView
    private var isPresentationMode = false

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Full-screen immersive from the start
        setImmersiveFullScreen(true)

        webView = WebView(this)
        setContentView(webView)

        val settings: WebSettings = webView.settings
        settings.javaScriptEnabled = true
        settings.domStorageEnabled = false
        settings.databaseEnabled = false
        settings.geolocationEnabled = false
        settings.saveFormData = false
        settings.savePassword = false
        settings.builtInZoomControls = false
        settings.displayZoomControls = false
        settings.setSupportZoom(false)
        settings.cacheMode = WebSettings.LOAD_NO_CACHE

        webView.setWebChromeClient(WebChromeClient())
        webView.setWebViewClient(object : WebViewClient() {
            override fun shouldOverrideUrlLoading(view: WebView, url: String): Boolean {
                // Prevent navigation to external sites
                return true
            }
        })

        webView.addJavascriptInterface(
            CalculatorBridge(this),
            "AndroidBridge"
        )

        webView.loadUrl("file:///android_asset/index.html")
    }

    override fun onBackPressed() {
        if (isPresentationMode) {
            // Exit presentation mode instead of closing app
            exitPresentationMode()
        } else {
            super.onBackPressed()
        }
    }

    private fun setImmersiveFullScreen(enable: Boolean) {
        val window = window
        val controller: WindowInsetsController? = window.insetsController
        if (controller != null) {
            if (enable) {
                controller.hide(android.view.WindowInsets.Type.systemBars())
                controller.systemBarsBehavior =
                    WindowInsetsController.BEHAVIOR_SHOW_BARS_BY_SWIPE
            } else {
                controller.show(android.view.WindowInsets.Type.systemBars())
            }
        }
    }

    fun enterPresentationMode(result: String) {
        isPresentationMode = true
        setImmersiveFullScreen(true)
        requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
        // The JS side already called showPresentation() before notifying the bridge,
        // so the overlay is already visible. We only need to rotate to landscape.
    }

    fun exitPresentationMode() {
        isPresentationMode = false
        setImmersiveFullScreen(true)
        requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        // Hide the JS overlay (idempotent; needed for physical back button).
        webView.post {
            webView.loadUrl("javascript:hidePresentation()")
        }
    }

    inner class CalculatorBridge(private val activity: MainActivity) {
        @JavascriptInterface
        fun onEqualsPressed(result: String) {
            activity.runOnUiThread {
                activity.enterPresentationMode(result)
            }
        }

        @JavascriptInterface
        fun onBackPressed() {
            activity.runOnUiThread {
                activity.exitPresentationMode()
            }
        }
    }
}