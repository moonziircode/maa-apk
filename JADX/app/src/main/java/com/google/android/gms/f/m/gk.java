package com.google.android.gms.f.m;

import com.karumi.dexter.BuildConfig;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class gk extends gm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f7300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f7301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f7302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.datatransport.d f7303d;
    private Integer e;

    gk() {
    }

    @Override // com.google.android.gms.f.m.gm
    public final gm a(int i) {
        this.e = 0;
        return this;
    }

    @Override // com.google.android.gms.f.m.gm
    public final gm a(com.google.android.datatransport.d dVar) {
        Objects.requireNonNull(dVar, "Null firelogEventPriority");
        this.f7303d = dVar;
        return this;
    }

    public final gm a(String str) {
        this.f7300a = "vision-common";
        return this;
    }

    @Override // com.google.android.gms.f.m.gm
    public final gm a(boolean z) {
        this.f7301b = Boolean.valueOf(z);
        return this;
    }

    @Override // com.google.android.gms.f.m.gm
    public final gn a() {
        String strConcat = this.f7300a == null ? " libraryName" : BuildConfig.FLAVOR;
        if (this.f7301b == null) {
            strConcat = strConcat.concat(" enableClearcut");
        }
        if (this.f7302c == null) {
            strConcat = String.valueOf(strConcat).concat(" enableFirelog");
        }
        if (this.f7303d == null) {
            strConcat = String.valueOf(strConcat).concat(" firelogEventPriority");
        }
        if (this.e == null) {
            strConcat = String.valueOf(strConcat).concat(" firelogEventType");
        }
        if (strConcat.isEmpty()) {
            return new gl(this.f7300a, this.f7301b.booleanValue(), this.f7302c.booleanValue(), this.f7303d, this.e.intValue(), null);
        }
        String strValueOf = String.valueOf(strConcat);
        throw new IllegalStateException(strValueOf.length() != 0 ? "Missing required properties:".concat(strValueOf) : new String("Missing required properties:"));
    }

    @Override // com.google.android.gms.f.m.gm
    public final gm b(boolean z) {
        this.f7302c = true;
        return this;
    }
}
