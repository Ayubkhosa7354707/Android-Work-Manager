package com.ayub.khosa.android_work_manager.service

import com.ayub.khosa.android_work_manager.utils.PrintLogs


class CrashTrackerService {

    var isInitialized: Boolean = false
        private set

    fun initialize() {
        isInitialized = true
    }

    fun log(tag: String?, data: String) {
        PrintLogs.printInfo(tag+" "+data)

    }
}