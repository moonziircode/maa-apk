package com.google.android.gms.f.d;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class br extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private cs f5456a;

    public br(String str) {
        super(str);
        this.f5456a = null;
    }

    static br a() {
        return new br("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    static br b() {
        return new br("Protocol message contained an invalid tag (zero).");
    }

    static bs c() {
        return new bs("Protocol message tag had invalid wire type.");
    }

    static br d() {
        return new br("Failed to parse the message.");
    }

    static br e() {
        return new br("Protocol message had invalid UTF-8.");
    }

    public final br a(cs csVar) {
        this.f5456a = csVar;
        return this;
    }
}
