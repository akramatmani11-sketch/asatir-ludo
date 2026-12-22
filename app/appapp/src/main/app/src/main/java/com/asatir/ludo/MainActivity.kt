package com.asatir.ludo

import android.app.Activity
import android.os.Bundle
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.view.View
import android.view.WindowManager

class MainActivity : Activity() {
    private lateinit var game: WebView

    @Suppress("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.setFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON,
                        WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        window.decorView.systemUiVisibility =
            (View.SYSTEM_UI_FLAG_LAYOUT_STABLE or
             View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN or
             View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION)
        game = WebView(this)
        game.settings.javaScriptEnabled = true
        game.settings.domStorageEnabled = true
        game.settings.allowFileAccess = true
        game.settings.allowContentAccess = true
        game.webViewClient = WebViewClient()
        game.webChromeClient = WebChromeClient()
        game.setBackgroundColor(android.graphics.Color.rgb(21, 80, 145))
        setContentView(game)
        game.loadUrl("file:///android_asset/index.html")
    }

    override fun onBackPressed() {
        if (::game.isInitialized && game.canGoBack()) game.goBack()
        else super.onBackPressed()
    }

    override fun onDestroy() {
        if (::game.isInitialized) game.destroy()
        super.onDestroy()
    }
}
