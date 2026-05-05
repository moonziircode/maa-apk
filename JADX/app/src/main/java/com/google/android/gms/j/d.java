package com.google.android.gms.j;

/* JADX INFO: loaded from: classes.dex */
public final class d extends IllegalStateException {
    private d(String str, Throwable th) {
        super(str, th);
    }

    public static IllegalStateException a(l<?> lVar) {
        String string;
        if (!lVar.a()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception excE = lVar.e();
        if (excE != null) {
            string = "failure";
        } else if (lVar.b()) {
            String strValueOf = String.valueOf(lVar.d());
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 7);
            sb.append("result ");
            sb.append(strValueOf);
            string = sb.toString();
        } else {
            string = lVar.c() ? "cancellation" : "unknown issue";
        }
        String strValueOf2 = String.valueOf(string);
        return new d(strValueOf2.length() != 0 ? "Complete with: ".concat(strValueOf2) : new String("Complete with: "), excE);
    }
}
