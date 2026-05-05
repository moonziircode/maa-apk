package androidx.core.app;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f1908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CharSequence[] f1909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f1910d;
    private final int e;
    private final Bundle f;
    private final Set<String> g;

    public String a() {
        return this.f1907a;
    }

    public CharSequence b() {
        return this.f1908b;
    }

    public CharSequence[] c() {
        return this.f1909c;
    }

    public Set<String> d() {
        return this.g;
    }

    public boolean e() {
        return this.f1910d;
    }

    public int f() {
        return this.e;
    }

    public Bundle g() {
        return this.f;
    }

    static RemoteInput[] a(n[] nVarArr) {
        if (nVarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[nVarArr.length];
        for (int i = 0; i < nVarArr.length; i++) {
            remoteInputArr[i] = a(nVarArr[i]);
        }
        return remoteInputArr;
    }

    static RemoteInput a(n nVar) {
        RemoteInput.Builder builderAddExtras = new RemoteInput.Builder(nVar.a()).setLabel(nVar.b()).setChoices(nVar.c()).setAllowFreeFormInput(nVar.e()).addExtras(nVar.g());
        if (Build.VERSION.SDK_INT >= 29) {
            builderAddExtras.setEditChoicesBeforeSending(nVar.f());
        }
        return builderAddExtras.build();
    }
}
