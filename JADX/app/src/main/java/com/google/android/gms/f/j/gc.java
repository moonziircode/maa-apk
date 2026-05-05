package com.google.android.gms.f.j;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
final class gc implements fz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static gc f5969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f5970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ContentObserver f5971c;

    private gc() {
        this.f5970b = null;
        this.f5971c = null;
    }

    private gc(Context context) {
        this.f5970b = context;
        gb gbVar = new gb(this, null);
        this.f5971c = gbVar;
        context.getContentResolver().registerContentObserver(fp.f5953a, true, gbVar);
    }

    static gc a(Context context) {
        gc gcVar;
        synchronized (gc.class) {
            if (f5969a == null) {
                f5969a = androidx.core.content.b.a(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new gc(context) : new gc();
            }
            gcVar = f5969a;
        }
        return gcVar;
    }

    static synchronized void a() {
        Context context;
        gc gcVar = f5969a;
        if (gcVar != null && (context = gcVar.f5970b) != null && gcVar.f5971c != null) {
            context.getContentResolver().unregisterContentObserver(f5969a.f5971c);
        }
        f5969a = null;
    }

    @Override // com.google.android.gms.f.j.fz
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final String a(final String str) {
        if (this.f5970b == null) {
            return null;
        }
        try {
            return (String) fx.a(new fy() { // from class: com.google.android.gms.f.j.ga
                @Override // com.google.android.gms.f.j.fy
                public final Object a() {
                    return this.f5967a.c(str);
                }
            });
        } catch (IllegalStateException | SecurityException e) {
            String strValueOf = String.valueOf(str);
            Log.e("GservicesLoader", strValueOf.length() != 0 ? "Unable to read GServices for: ".concat(strValueOf) : new String("Unable to read GServices for: "), e);
            return null;
        }
    }

    public final /* synthetic */ String c(String str) {
        return fp.a(this.f5970b.getContentResolver(), str, (String) null);
    }
}
