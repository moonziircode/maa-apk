package com.google.android.gms.f.j;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Double f6024a;

    public i(Double d2) {
        if (d2 == null) {
            this.f6024a = Double.valueOf(Double.NaN);
        } else {
            this.f6024a = d2;
        }
    }

    @Override // com.google.android.gms.f.j.q
    public final q a(String str, et etVar, List<q> list) {
        if ("toString".equals(str)) {
            return new u(f());
        }
        throw new IllegalArgumentException(String.format("%s.%s is not a function.", f(), str));
    }

    @Override // com.google.android.gms.f.j.q
    public final q c() {
        return new i(this.f6024a);
    }

    @Override // com.google.android.gms.f.j.q
    public final Boolean d() {
        boolean z = false;
        if (!Double.isNaN(this.f6024a.doubleValue()) && this.f6024a.doubleValue() != 0.0d) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // com.google.android.gms.f.j.q
    public final Double e() {
        return this.f6024a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            return this.f6024a.equals(((i) obj).f6024a);
        }
        return false;
    }

    @Override // com.google.android.gms.f.j.q
    public final String f() {
        if (Double.isNaN(this.f6024a.doubleValue())) {
            return "NaN";
        }
        if (Double.isInfinite(this.f6024a.doubleValue())) {
            return this.f6024a.doubleValue() > 0.0d ? "Infinity" : "-Infinity";
        }
        BigDecimal bigDecimalStripTrailingZeros = BigDecimal.valueOf(this.f6024a.doubleValue()).stripTrailingZeros();
        DecimalFormat decimalFormat = new DecimalFormat("0E0");
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        decimalFormat.setMinimumFractionDigits((bigDecimalStripTrailingZeros.scale() > 0 ? bigDecimalStripTrailingZeros.precision() : bigDecimalStripTrailingZeros.scale()) - 1);
        String str = decimalFormat.format(bigDecimalStripTrailingZeros);
        int iIndexOf = str.indexOf("E");
        if (iIndexOf <= 0) {
            return str;
        }
        int i = Integer.parseInt(str.substring(iIndexOf + 1));
        return ((i >= 0 || i <= -7) && (i < 0 || i >= 21)) ? str.replace("E-", "e-").replace("E", "e+") : bigDecimalStripTrailingZeros.toPlainString();
    }

    @Override // com.google.android.gms.f.j.q
    public final Iterator<q> h() {
        return null;
    }

    public final int hashCode() {
        return this.f6024a.hashCode();
    }

    public final String toString() {
        return f();
    }
}
