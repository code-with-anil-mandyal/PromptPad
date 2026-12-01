package com.codewithmandyal.promptpad

import android.app.Application
import com.codewithmandyal.promptpad.BuildConfig
import com.google.firebase.FirebaseApp
import com.google.firebase.appcheck.FirebaseAppCheck
import com.google.firebase.appcheck.debug.DebugAppCheckProviderFactory
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class PromptPadApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        FirebaseApp.initializeApp(this)

        if (BuildConfig.DEBUG) {

            FirebaseAppCheck.getInstance()
                .installAppCheckProviderFactory(
                    DebugAppCheckProviderFactory.getInstance()
                )

            FirebaseAppCheck.getInstance()
                .getAppCheckToken(false)
                .addOnSuccessListener { tokenResult ->
                    android.util.Log.d(
                        "PromptPadApp",
                        "App Check token successfully obtained"
                    )
                }
                .addOnFailureListener { exception ->
                    android.util.Log.e(
                        "PromptPadApp",
                        "App Check token request failed",
                        exception
                    )
                }
        }
    }
}