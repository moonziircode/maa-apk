package com.google.firebase.perf.a;

import com.google.firebase.perf.a.a;
import com.google.firebase.perf.f.g;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b implements a.b {
    private final WeakReference<a.b> appStateCallback;
    private final a appStateMonitor;
    private g currentAppState;
    private boolean isRegisteredForAppState;

    protected b() {
        this(a.a());
    }

    protected b(a aVar) {
        this.isRegisteredForAppState = false;
        this.currentAppState = g.APPLICATION_PROCESS_STATE_UNKNOWN;
        this.appStateMonitor = aVar;
        this.appStateCallback = new WeakReference<>(this);
    }

    protected void registerForAppState() {
        if (this.isRegisteredForAppState) {
            return;
        }
        this.currentAppState = this.appStateMonitor.c();
        this.appStateMonitor.a(this.appStateCallback);
        this.isRegisteredForAppState = true;
    }

    protected void unregisterForAppState() {
        if (this.isRegisteredForAppState) {
            this.appStateMonitor.b(this.appStateCallback);
            this.isRegisteredForAppState = false;
        }
    }

    protected void incrementTsnsCount(int i) {
        this.appStateMonitor.a(i);
    }

    @Override // com.google.firebase.perf.a.a.b
    public void onUpdateAppState(g gVar) {
        if (this.currentAppState == g.APPLICATION_PROCESS_STATE_UNKNOWN) {
            this.currentAppState = gVar;
        } else {
            if (this.currentAppState == gVar || gVar == g.APPLICATION_PROCESS_STATE_UNKNOWN) {
                return;
            }
            this.currentAppState = g.FOREGROUND_BACKGROUND;
        }
    }

    public g getAppState() {
        return this.currentAppState;
    }
}
