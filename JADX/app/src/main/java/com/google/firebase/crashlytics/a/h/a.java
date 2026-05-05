package com.google.firebase.crashlytics.a.h;

import android.content.Context;
import com.google.android.datatransport.b;
import com.google.android.datatransport.c;
import com.google.android.datatransport.e;
import com.google.android.datatransport.f;
import com.google.android.datatransport.g;
import com.google.android.datatransport.h;
import com.google.android.datatransport.runtime.q;
import com.google.android.gms.j.l;
import com.google.firebase.crashlytics.a.c.m;
import com.google.firebase.crashlytics.a.e.aa;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.firebase.crashlytics.a.e.a.a f10028a = new com.google.firebase.crashlytics.a.e.a.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f10029b = a("hts/cahyiseot-agolai.o/1frlglgc/aclg", "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f10030c = a("AzSBpY4F0rHiHFdinTvM", "IayrSTFL9eJ69YeSUO2");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final e<aa, byte[]> f10031d = new e() { // from class: com.google.firebase.crashlytics.a.h.-$$Lambda$a$sKGgI-Ojm40PeMyRL_oV55P5vz4
        @Override // com.google.android.datatransport.e
        public final Object apply(Object obj) {
            return a.a((aa) obj);
        }
    };
    private final f<aa> e;
    private final e<aa, byte[]> f;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] a(aa aaVar) {
        return f10028a.a(aaVar).getBytes(Charset.forName("UTF-8"));
    }

    public static a a(Context context) {
        q.a(context);
        g gVarA = q.a().a(new com.google.android.datatransport.cct.a(f10029b, f10030c));
        b bVarA = b.a("json");
        e<aa, byte[]> eVar = f10031d;
        return new a(gVarA.a("FIREBASE_CRASHLYTICS_REPORT", aa.class, bVarA, eVar), eVar);
    }

    a(f<aa> fVar, e<aa, byte[]> eVar) {
        this.e = fVar;
        this.f = eVar;
    }

    public l<m> a(final m mVar) {
        aa aaVarA = mVar.a();
        final com.google.android.gms.j.m mVar2 = new com.google.android.gms.j.m();
        this.e.a(c.c(aaVarA), new h() { // from class: com.google.firebase.crashlytics.a.h.-$$Lambda$a$OTHUp6kQ2I_qnhTo07qBQFeDF0g
            @Override // com.google.android.datatransport.h
            public final void onSchedule(Exception exc) {
                a.a(mVar2, mVar, exc);
            }
        });
        return mVar2.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(com.google.android.gms.j.m mVar, m mVar2, Exception exc) {
        if (exc != null) {
            mVar.b(exc);
        } else {
            mVar.b(mVar2);
        }
    }

    private static String a(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb = new StringBuilder(str.length() + str2.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            if (str2.length() > i) {
                sb.append(str2.charAt(i));
            }
        }
        return sb.toString();
    }
}
