package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f5174a = 4225;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f5175b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static i f5176c;

    protected abstract boolean a(a aVar, ServiceConnection serviceConnection, String str);

    protected abstract void b(a aVar, ServiceConnection serviceConnection, String str);

    public static int a() {
        return f5174a;
    }

    public static i a(Context context) {
        synchronized (f5175b) {
            if (f5176c == null) {
                f5176c = new ak(context.getApplicationContext());
            }
        }
        return f5176c;
    }

    protected static final class a {
        private static final Uri f = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f5177a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f5178b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ComponentName f5179c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f5180d;
        private final boolean e;

        public a(String str, String str2, int i, boolean z) {
            this.f5177a = q.a(str);
            this.f5178b = q.a(str2);
            this.f5180d = i;
            this.e = z;
        }

        public final String toString() {
            String str = this.f5177a;
            if (str != null) {
                return str;
            }
            q.a(this.f5179c);
            return this.f5179c.flattenToString();
        }

        public final String a() {
            return this.f5178b;
        }

        public final ComponentName b() {
            return this.f5179c;
        }

        public final int c() {
            return this.f5180d;
        }

        public final Intent a(Context context) {
            if (this.f5177a != null) {
                Intent intentB = this.e ? b(context) : null;
                return intentB == null ? new Intent(this.f5177a).setPackage(this.f5178b) : intentB;
            }
            return new Intent().setComponent(this.f5179c);
        }

        private final Intent b(Context context) {
            Bundle bundleCall;
            Bundle bundle = new Bundle();
            bundle.putString("serviceActionBundleKey", this.f5177a);
            try {
                bundleCall = context.getContentResolver().call(f, "serviceIntentCall", (String) null, bundle);
            } catch (IllegalArgumentException e) {
                String strValueOf = String.valueOf(e);
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 34);
                sb.append("Dynamic intent resolution failed: ");
                sb.append(strValueOf);
                Log.w("ConnectionStatusConfig", sb.toString());
                bundleCall = null;
            }
            Intent intent = bundleCall != null ? (Intent) bundleCall.getParcelable("serviceResponseIntentKey") : null;
            if (intent == null) {
                String strValueOf2 = String.valueOf(this.f5177a);
                Log.w("ConnectionStatusConfig", strValueOf2.length() != 0 ? "Dynamic lookup for intent failed for action: ".concat(strValueOf2) : new String("Dynamic lookup for intent failed for action: "));
            }
            return intent;
        }

        public final int hashCode() {
            return p.a(this.f5177a, this.f5178b, this.f5179c, Integer.valueOf(this.f5180d), Boolean.valueOf(this.e));
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return p.a(this.f5177a, aVar.f5177a) && p.a(this.f5178b, aVar.f5178b) && p.a(this.f5179c, aVar.f5179c) && this.f5180d == aVar.f5180d && this.e == aVar.e;
        }
    }

    public final void a(String str, String str2, int i, ServiceConnection serviceConnection, String str3, boolean z) {
        b(new a(str, str2, i, z), serviceConnection, str3);
    }
}
