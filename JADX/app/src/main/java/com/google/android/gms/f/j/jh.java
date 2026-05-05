package com.google.android.gms.f.j;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class jh extends IOException {
    public jh(String str) {
        super(str);
    }

    static jg a() {
        return new jg("Protocol message tag had invalid wire type.");
    }

    static jh b() {
        return new jh("Protocol message contained an invalid tag (zero).");
    }

    static jh c() {
        return new jh("Protocol message had invalid UTF-8.");
    }

    static jh d() {
        return new jh("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    static jh e() {
        return new jh("Failed to parse the message.");
    }

    static jh f() {
        return new jh("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
