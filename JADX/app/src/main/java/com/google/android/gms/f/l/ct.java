package com.google.android.gms.f.l;

/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class ct implements com.google.firebase.b.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final com.google.firebase.b.e f6438a = new ct();

    private ct() {
    }

    @Override // com.google.firebase.b.b
    public final void encode(Object obj, com.google.firebase.b.f fVar) {
        int i = cu.f6439a;
        String strValueOf = String.valueOf(obj.getClass().getCanonicalName());
        throw new com.google.firebase.b.c(strValueOf.length() != 0 ? "Couldn't find encoder for type ".concat(strValueOf) : new String("Couldn't find encoder for type "));
    }
}
