# Android Work Manager

An Android application demonstrating background task scheduling using **WorkManager** from Android Jetpack.

WorkManager is the recommended library for deferrable, guaranteed background work. Tasks continue to run even if the app is closed or the device restarts.

## Features

- One-time background tasks using `OneTimeWorkRequest`
- Periodic background tasks using `PeriodicWorkRequest`
- Work constraints (network, charging, battery)
- Observe work status with `WorkInfo`
- Guaranteed execution after app restart or device reboot

## Tech Stack

- **Language:** Kotlin
- **UI:** XML / Jetpack Compose
- **Architecture:** MVVM
- **Library:** AndroidX WorkManager

## How It Works

1. A `Worker` class defines the background task in `doWork()`
2. A `WorkRequest` defines how and when the task should run
3. `Constraints` define conditions, for example internet or charging
4. `WorkManager` enqueues and executes the work

```kotlin
val constraints = Constraints.Builder()
    .setRequiredNetworkType(NetworkType.CONNECTED)
    .build()

val workRequest = OneTimeWorkRequestBuilder<MyWorker>()
    .setConstraints(constraints)
    .build()

WorkManager.getInstance(context).enqueue(workRequest)
