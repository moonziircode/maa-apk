package com.google.android.gms.f.k;

import com.karumi.dexter.BuildConfig;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class aa extends ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f6301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f6302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f6303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.datatransport.d f6304d;
    private Integer e;

    aa() {
    }

    @Override // com.google.android.gms.f.k.ac
    public final ac a(int i) {
        this.e = 0;
        return this;
    }

    @Override // com.google.android.gms.f.k.ac
    public final ac a(com.google.android.datatransport.d dVar) {
        Objects.requireNonNull(dVar, "Null firelogEventPriority");
        this.f6304d = dVar;
        return this;
    }

    public final ac a(String str) {
        this.f6301a = "common";
        return this;
    }

    @Override // com.google.android.gms.f.k.ac
    public final ac a(boolean z) {
        this.f6302b = Boolean.valueOf(z);
        return this;
    }

    @Override // com.google.android.gms.f.k.ac
    public final ad a() {
        String strConcat = this.f6301a == null ? " libraryName" : BuildConfig.FLAVOR;
        if (this.f6302b == null) {
            strConcat = strConcat.concat(" enableClearcut");
        }
        if (this.f6303c == null) {
            strConcat = String.valueOf(strConcat).concat(" enableFirelog");
        }
        if (this.f6304d == null) {
            strConcat = String.valueOf(strConcat).concat(" firelogEventPriority");
        }
        if (this.e == null) {
            strConcat = String.valueOf(strConcat).concat(" firelogEventType");
        }
        if (strConcat.isEmpty()) {
            return new ab(this.f6301a, this.f6302b.booleanValue(), this.f6303c.booleanValue(), this.f6304d, this.e.intValue(), null);
        }
        String strValueOf = String.valueOf(strConcat);
        throw new IllegalStateException(strValueOf.length() != 0 ? "Missing required properties:".concat(strValueOf) : new String("Missing required properties:"));
    }

    @Override // com.google.android.gms.f.k.ac
    public final ac b(boolean z) {
        this.f6303c = true;
        return this;
    }
}
