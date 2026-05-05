package com.google.android.gms.f.l;

import com.karumi.dexter.BuildConfig;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class kd extends kf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f6855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f6856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f6857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.datatransport.d f6858d;
    private Integer e;

    kd() {
    }

    @Override // com.google.android.gms.f.l.kf
    public final kf a(int i) {
        this.e = 0;
        return this;
    }

    @Override // com.google.android.gms.f.l.kf
    public final kf a(com.google.android.datatransport.d dVar) {
        Objects.requireNonNull(dVar, "Null firelogEventPriority");
        this.f6858d = dVar;
        return this;
    }

    public final kf a(String str) {
        Objects.requireNonNull(str, "Null libraryName");
        this.f6855a = str;
        return this;
    }

    @Override // com.google.android.gms.f.l.kf
    public final kf a(boolean z) {
        this.f6856b = Boolean.valueOf(z);
        return this;
    }

    @Override // com.google.android.gms.f.l.kf
    public final kg a() {
        String strConcat = this.f6855a == null ? " libraryName" : BuildConfig.FLAVOR;
        if (this.f6856b == null) {
            strConcat = strConcat.concat(" enableClearcut");
        }
        if (this.f6857c == null) {
            strConcat = String.valueOf(strConcat).concat(" enableFirelog");
        }
        if (this.f6858d == null) {
            strConcat = String.valueOf(strConcat).concat(" firelogEventPriority");
        }
        if (this.e == null) {
            strConcat = String.valueOf(strConcat).concat(" firelogEventType");
        }
        if (strConcat.isEmpty()) {
            return new ke(this.f6855a, this.f6856b.booleanValue(), this.f6857c.booleanValue(), this.f6858d, this.e.intValue(), null);
        }
        String strValueOf = String.valueOf(strConcat);
        throw new IllegalStateException(strValueOf.length() != 0 ? "Missing required properties:".concat(strValueOf) : new String("Missing required properties:"));
    }

    @Override // com.google.android.gms.f.l.kf
    public final kf b(boolean z) {
        this.f6857c = true;
        return this;
    }
}
