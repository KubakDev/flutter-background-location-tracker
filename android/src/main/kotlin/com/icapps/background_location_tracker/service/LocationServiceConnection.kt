package com.icapps.background_location_tracker.service

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.IBinder

internal class LocationServiceConnection : ServiceConnection {
    var service: LocationUpdatesService? = null
    private var bound = false

    override fun onServiceConnected(name: ComponentName, binder: IBinder) {
        val localBinder = binder as LocationUpdatesService.LocalBinder
        service = localBinder.service
        bound = true
    }

    override fun onServiceDisconnected(name: ComponentName) {
        service = null
        bound = false
    }

    fun bound(ctx: Context) {
        if (!bound) {
            ctx.bindService(Intent(ctx, LocationUpdatesService::class.java), this, Context.BIND_AUTO_CREATE)
        }
    }

    fun onStop(ctx: Context) {
        if (bound) {
            ctx.unbindService(this)
            bound = false
        }
    }
}