package com.omgrod.launcher.utils

import android.annotation.SuppressLint

object Constants {
    const val PACKAGE_NAME = "com.gdpsxx.johnrickgdps"

    const val COCOS_LIB_NAME = "cocos2dcpp"
    const val FMOD_LIB_NAME = "fmod"
    const val LAUNCHER_FIX_LIB_NAME = "launcherfix"

    // this value is hardcoded into GD
    @SuppressLint("SdCardPath")
    const val GJ_DATA_DIR = "/data/data/${PACKAGE_NAME}"

    // RGDPS es versionCode 34, asi que bajamos el minimo para que no lo bloquee
    const val SUPPORTED_VERSION_CODE_MIN = 34L

    // anything below this version code shows a warning on the main menu
    const val SUPPORTED_VERSION_CODE_MIN_WARNING = 34L

    // anything above this version code will show a warning when starting the game
    const val SUPPORTED_VERSION_CODE = 34L

    const val SUPPORTED_VERSION_STRING = "2.2.143"
}
