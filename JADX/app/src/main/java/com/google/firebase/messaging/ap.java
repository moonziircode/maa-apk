package com.google.firebase.messaging;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class ap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f10250a;
    private final Executor e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayDeque<String> f10253d = new ArrayDeque<>();
    private boolean f = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10251b = "topic_operation_queue";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f10252c = ",";

    private ap(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        this.f10250a = sharedPreferences;
        this.e = executor;
    }

    static ap a(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        ap apVar = new ap(sharedPreferences, "topic_operation_queue", ",", executor);
        apVar.d();
        return apVar;
    }

    private boolean a(boolean z) {
        if (!z || this.f) {
            return z;
        }
        e();
        return true;
    }

    private void d() {
        synchronized (this.f10253d) {
            this.f10253d.clear();
            String string = this.f10250a.getString(this.f10251b, BuildConfig.FLAVOR);
            if (!TextUtils.isEmpty(string) && string.contains(this.f10252c)) {
                String[] strArrSplit = string.split(this.f10252c, -1);
                if (strArrSplit.length == 0) {
                    Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                }
                for (String str : strArrSplit) {
                    if (!TextUtils.isEmpty(str)) {
                        this.f10253d.add(str);
                    }
                }
            }
        }
    }

    private void e() {
        this.e.execute(new Runnable(this) { // from class: com.google.firebase.messaging.aq

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final ap f10254a;

            {
                this.f10254a = this;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f10254a.c();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void c() {
        synchronized (this.f10253d) {
            this.f10250a.edit().putString(this.f10251b, a()).commit();
        }
    }

    public String a() {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = this.f10253d.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(this.f10252c);
        }
        return sb.toString();
    }

    public boolean a(Object obj) {
        boolean zRemove;
        synchronized (this.f10253d) {
            zRemove = this.f10253d.remove(obj);
            a(zRemove);
        }
        return zRemove;
    }

    public boolean a(String str) {
        boolean zAdd;
        if (TextUtils.isEmpty(str) || str.contains(this.f10252c)) {
            return false;
        }
        synchronized (this.f10253d) {
            zAdd = this.f10253d.add(str);
            a(zAdd);
        }
        return zAdd;
    }

    public String b() {
        String strPeek;
        synchronized (this.f10253d) {
            strPeek = this.f10253d.peek();
        }
        return strPeek;
    }
}
