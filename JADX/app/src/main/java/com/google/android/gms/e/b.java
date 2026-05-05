package com.google.android.gms.e;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public interface b extends IInterface {

    public static abstract class a extends com.google.android.gms.f.f.a implements b {

        /* JADX INFO: renamed from: com.google.android.gms.e.b$a$a, reason: collision with other inner class name */
        public static class C0135a extends com.google.android.gms.f.f.b implements b {
            C0135a(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.dynamic.IObjectWrapper");
            }
        }

        public a() {
            super("com.google.android.gms.dynamic.IObjectWrapper");
        }

        public static b a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
            if (iInterfaceQueryLocalInterface instanceof b) {
                return (b) iInterfaceQueryLocalInterface;
            }
            return new C0135a(iBinder);
        }
    }
}
