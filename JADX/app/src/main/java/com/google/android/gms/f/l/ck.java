package com.google.android.gms.f.l;

import java.io.PrintStream;

/* JADX INFO: loaded from: classes.dex */
public final class ck {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final ce f6423a;

    static {
        ce ciVar;
        Integer num = null;
        try {
            try {
                num = (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Exception e) {
                System.err.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
                e.printStackTrace(System.err);
            }
            ciVar = (num == null || num.intValue() < 19) ? !Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic") ? new ch() : new ci() : new cj();
        } catch (Throwable th) {
            PrintStream printStream = System.err;
            String name = ci.class.getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 133);
            sb.append("An error has occurred when initializing the try-with-resources desuguring strategy. The default strategy ");
            sb.append(name);
            sb.append("will be used. The error is: ");
            printStream.println(sb.toString());
            th.printStackTrace(System.err);
            ciVar = new ci();
        }
        f6423a = ciVar;
        if (num == null) {
            return;
        }
        num.intValue();
    }

    public static void a(Throwable th, Throwable th2) {
        f6423a.a(th, th2);
    }
}
