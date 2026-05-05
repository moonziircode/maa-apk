package com.google.android.gms.auth.api.signin.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.q;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Lock f4901a = new ReentrantLock();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f4902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lock f4903c = new ReentrantLock();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SharedPreferences f4904d;

    public static a a(Context context) {
        q.a(context);
        Lock lock = f4901a;
        lock.lock();
        try {
            if (f4902b == null) {
                f4902b = new a(context.getApplicationContext());
            }
            a aVar = f4902b;
            lock.unlock();
            return aVar;
        } catch (Throwable th) {
            f4901a.unlock();
            throw th;
        }
    }

    private a(Context context) {
        this.f4904d = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    public GoogleSignInAccount a() {
        return a(b("defaultGoogleSignInAccount"));
    }

    private final GoogleSignInAccount a(String str) {
        String strB;
        if (!TextUtils.isEmpty(str) && (strB = b(a("googleSignInAccount", str))) != null) {
            try {
                return GoogleSignInAccount.a(strB);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    private final String b(String str) {
        this.f4903c.lock();
        try {
            return this.f4904d.getString(str, null);
        } finally {
            this.f4903c.unlock();
        }
    }

    private static String a(String str, String str2) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(":");
        sb.append(str2);
        return sb.toString();
    }
}
