package com.google.gson.internal;

import java.math.BigDecimal;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends Number {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10770a;

    public f(String str) {
        this.f10770a = str;
    }

    @Override // java.lang.Number
    public int intValue() {
        try {
            try {
                return Integer.parseInt(this.f10770a);
            } catch (NumberFormatException unused) {
                return new BigDecimal(this.f10770a).intValue();
            }
        } catch (NumberFormatException unused2) {
            return (int) Long.parseLong(this.f10770a);
        }
    }

    @Override // java.lang.Number
    public long longValue() {
        try {
            return Long.parseLong(this.f10770a);
        } catch (NumberFormatException unused) {
            return new BigDecimal(this.f10770a).longValue();
        }
    }

    @Override // java.lang.Number
    public float floatValue() {
        return Float.parseFloat(this.f10770a);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return Double.parseDouble(this.f10770a);
    }

    public String toString() {
        return this.f10770a;
    }

    public int hashCode() {
        return this.f10770a.hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        String str = this.f10770a;
        String str2 = ((f) obj).f10770a;
        return str == str2 || str.equals(str2);
    }
}
