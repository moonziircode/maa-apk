package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public abstract class k<E> extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f2444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n f2445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f2446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f2447d;
    private final int e;

    @Override // androidx.fragment.app.h
    public View a(int i) {
        return null;
    }

    @Deprecated
    public void a(e eVar, String[] strArr, int i) {
    }

    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    @Override // androidx.fragment.app.h
    public boolean a() {
        return true;
    }

    public boolean a(e eVar) {
        return true;
    }

    public boolean a(String str) {
        return false;
    }

    void b(e eVar) {
    }

    public void d() {
    }

    public abstract E e();

    k(f fVar) {
        this(fVar, fVar, new Handler(), 0);
    }

    k(Activity activity, Context context, Handler handler, int i) {
        this.f2445b = new o();
        this.f2444a = activity;
        this.f2446c = (Context) androidx.core.f.f.a(context, "context == null");
        this.f2447d = (Handler) androidx.core.f.f.a(handler, "handler == null");
        this.e = i;
    }

    public LayoutInflater b() {
        return LayoutInflater.from(this.f2446c);
    }

    public void a(e eVar, Intent intent, int i, Bundle bundle) {
        if (i != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        this.f2446c.startActivity(intent);
    }

    @Deprecated
    public void a(e eVar, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        if (i != -1) {
            throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
        }
        androidx.core.app.a.a(this.f2444a, intentSender, i, intent, i2, i3, i4, bundle);
    }

    Activity f() {
        return this.f2444a;
    }

    Context g() {
        return this.f2446c;
    }

    Handler h() {
        return this.f2447d;
    }
}
