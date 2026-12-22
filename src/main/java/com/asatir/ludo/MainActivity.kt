package com.asatir.ludo

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.WindowManager
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient

class MainActivity : Activity() {
    private lateinit var game: WebView

    @Suppress("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        game = WebView(this)
        game.settings.javaScriptEnabled = true
        game.settings.domStorageEnabled = true
        game.settings.allowFileAccess = true
        game.settings.allowContentAccess = true
        game.webViewClient = WebViewClient()
        game.webChromeClient = WebChromeClient()
        game.setBackgroundColor(Color.rgb(21, 80, 145))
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
