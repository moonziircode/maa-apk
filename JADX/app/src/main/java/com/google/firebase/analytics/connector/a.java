package com.google.firebase.analytics.connector;

import android.os.Bundle;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface a {

    /* JADX INFO: renamed from: com.google.firebase.analytics.connector.a$a, reason: collision with other inner class name */
    public interface InterfaceC0196a {
    }

    public interface b {
        void a(int i, Bundle bundle);
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f9534a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f9535b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f9536c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f9537d;
        public long e;
        public String f;
        public Bundle g;
        public String h;
        public Bundle i;
        public long j;
        public String k;
        public Bundle l;
        public long m;
        public boolean n;
        public long o;
    }

    int a(String str);

    InterfaceC0196a a(String str, b bVar);

    List<c> a(String str, String str2);

    Map<String, Object> a(boolean z);

    void a(c cVar);

    void a(String str, String str2, Bundle bundle);

    void a(String str, String str2, Object obj);

    void b(String str, String str2, Bundle bundle);
}
