package com.a.a;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3629b;

    public g(String str, String str2) {
        this.f3628a = str;
        this.f3629b = str2;
    }

    public final String a() {
        return this.f3628a;
    }

    public final String b() {
        return this.f3629b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        return TextUtils.equals(this.f3628a, gVar.f3628a) && TextUtils.equals(this.f3629b, gVar.f3629b);
    }

    public int hashCode() {
        return (this.f3628a.hashCode() * 31) + this.f3629b.hashCode();
    }

    public String toString() {
        return "Header[name=" + this.f3628a + ",value=" + this.f3629b + "]";
    }
}
