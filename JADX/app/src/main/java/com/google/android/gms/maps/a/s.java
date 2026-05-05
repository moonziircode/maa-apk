package com.google.android.gms.maps.a;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;

/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f7519a = "s";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f7520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static v f7521c;

    public static v a(Context context) throws com.google.android.gms.common.g {
        v wVar;
        com.google.android.gms.common.internal.q.a(context);
        v vVar = f7521c;
        if (vVar != null) {
            return vVar;
        }
        int iA = com.google.android.gms.common.i.a(context, 13400000);
        if (iA != 0) {
            throw new com.google.android.gms.common.g(iA);
        }
        Log.i(f7519a, "Making Creator dynamically");
        IBinder iBinder = (IBinder) a(b(context).getClassLoader(), "com.google.android.gms.maps.internal.CreatorImpl");
        if (iBinder == null) {
            wVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
            wVar = iInterfaceQueryLocalInterface instanceof v ? (v) iInterfaceQueryLocalInterface : new w(iBinder);
        }
        f7521c = wVar;
        try {
            wVar.a(com.google.android.gms.e.d.a(b(context).getResources()), com.google.android.gms.common.i.f5102a);
            return f7521c;
        } catch (RemoteException e) {
            throw new com.google.android.gms.maps.model.e(e);
        }
    }

    private static Context b(Context context) {
        Context context2 = f7520b;
        if (context2 != null) {
            return context2;
        }
        Context contextC = c(context);
        f7520b = contextC;
        return contextC;
    }

    private static Context c(Context context) {
        try {
            return DynamiteModule.a(context, DynamiteModule.f5311a, "com.google.android.gms.maps_dynamite").a();
        } catch (Exception e) {
            Log.e(f7519a, "Failed to load maps module, use legacy", e);
            return com.google.android.gms.common.i.b(context);
        }
    }

    private static <T> T a(ClassLoader classLoader, String str) {
        try {
            return (T) a(((ClassLoader) com.google.android.gms.common.internal.q.a(classLoader)).loadClass(str));
        } catch (ClassNotFoundException unused) {
            String strValueOf = String.valueOf(str);
            throw new IllegalStateException(strValueOf.length() != 0 ? "Unable to find dynamic class ".concat(strValueOf) : new String("Unable to find dynamic class "));
        }
    }

    private static <T> T a(Class<?> cls) {
        try {
            return (T) cls.newInstance();
        } catch (IllegalAccessException unused) {
            String strValueOf = String.valueOf(cls.getName());
            throw new IllegalStateException(strValueOf.length() != 0 ? "Unable to call the default constructor of ".concat(strValueOf) : new String("Unable to call the default constructor of "));
        } catch (InstantiationException unused2) {
            String strValueOf2 = String.valueOf(cls.getName());
            throw new IllegalStateException(strValueOf2.length() != 0 ? "Unable to instantiate the dynamic class ".concat(strValueOf2) : new String("Unable to instantiate the dynamic class "));
        }
    }
}
