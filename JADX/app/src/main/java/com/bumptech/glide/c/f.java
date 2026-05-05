package com.bumptech.glide.c;

import android.content.Context;
import android.util.Log;
import com.bumptech.glide.c.c;

/* JADX INFO: loaded from: classes.dex */
public class f implements d {
    @Override // com.bumptech.glide.c.d
    public c a(Context context, c.a aVar) {
        boolean z = androidx.core.content.a.b(context, "android.permission.ACCESS_NETWORK_STATE") == 0;
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            Log.d("ConnectivityMonitor", z ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        if (z) {
            return new e(context, aVar);
        }
        return new j();
    }
}
