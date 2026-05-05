package com.google.android.gms.j;

import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
final class af<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f7429a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Queue<ag<TResult>> f7430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7431c;

    af() {
    }

    public final void a(ag<TResult> agVar) {
        synchronized (this.f7429a) {
            if (this.f7430b == null) {
                this.f7430b = new ArrayDeque();
            }
            this.f7430b.add(agVar);
        }
    }

    public final void a(l<TResult> lVar) {
        ag<TResult> agVarPoll;
        synchronized (this.f7429a) {
            if (this.f7430b != null && !this.f7431c) {
                this.f7431c = true;
                while (true) {
                    synchronized (this.f7429a) {
                        agVarPoll = this.f7430b.poll();
                        if (agVarPoll == null) {
                            this.f7431c = false;
                            return;
                        }
                    }
                    agVarPoll.a(lVar);
                }
            }
        }
    }
}
