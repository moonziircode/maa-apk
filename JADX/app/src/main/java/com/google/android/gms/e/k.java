package com.google.android.gms.e;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
final class k implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Context f5338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ Intent f5339b;

    k(Context context, Intent intent) {
        this.f5338a = context;
        this.f5339b = intent;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
            this.f5338a.startActivity(this.f5339b);
        } catch (ActivityNotFoundException e) {
            Log.e("DeferredLifecycleHelper", "Failed to start resolution intent", e);
        }
    }
}
