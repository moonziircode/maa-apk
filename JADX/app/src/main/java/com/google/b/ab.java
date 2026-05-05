package com.google.b;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class ab extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ar f8921a;

    public ab(String str) {
        super(str);
        this.f8921a = null;
    }

    public ab a(ar arVar) {
        this.f8921a = arVar;
        return this;
    }

    static ab a() {
        return new ab("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    static ab b() {
        return new ab("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    static ab c() {
        return new ab("CodedInputStream encountered a malformed varint.");
    }

    static ab d() {
        return new ab("Protocol message contained an invalid tag (zero).");
    }

    static ab e() {
        return new ab("Protocol message end-group tag did not match expected tag.");
    }

    static a f() {
        return new a("Protocol message tag had invalid wire type.");
    }

    public static class a extends ab {
        public a(String str) {
            super(str);
        }
    }

    static ab g() {
        return new ab("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    static ab h() {
        return new ab("Failed to parse the message.");
    }

    static ab i() {
        return new ab("Protocol message had invalid UTF-8.");
    }
}
