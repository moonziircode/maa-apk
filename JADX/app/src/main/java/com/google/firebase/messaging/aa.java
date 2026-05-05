package com.google.firebase.messaging;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.firebase.d.c;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.b f10218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ah f10219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.d.d f10220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.firebase.e.b<com.google.firebase.g.g> f10221d;
    private final com.google.firebase.e.b<com.google.firebase.d.c> e;
    private final com.google.firebase.installations.d f;

    aa(com.google.firebase.b bVar, ah ahVar, com.google.android.gms.d.d dVar, com.google.firebase.e.b<com.google.firebase.g.g> bVar2, com.google.firebase.e.b<com.google.firebase.d.c> bVar3, com.google.firebase.installations.d dVar2) {
        this.f10218a = bVar;
        this.f10219b = ahVar;
        this.f10220c = dVar;
        this.f10221d = bVar2;
        this.e = bVar3;
        this.f = dVar2;
    }

    aa(com.google.firebase.b bVar, ah ahVar, com.google.firebase.e.b<com.google.firebase.g.g> bVar2, com.google.firebase.e.b<com.google.firebase.d.c> bVar3, com.google.firebase.installations.d dVar) {
        this(bVar, ahVar, new com.google.android.gms.d.d(bVar.a()), bVar2, bVar3, dVar);
    }

    private com.google.android.gms.j.l<Bundle> a(String str, String str2, String str3, Bundle bundle) {
        b(str, str2, str3, bundle);
        return this.f10220c.a(bundle);
    }

    private String a() {
        try {
            return a(MessageDigest.getInstance("SHA-1").digest(this.f10218a.b().getBytes()));
        } catch (NoSuchAlgorithmException unused) {
            return "[HASH-ERROR]";
        }
    }

    private static String a(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    private Bundle b(String str, String str2, String str3, Bundle bundle) {
        c.a aVarA;
        bundle.putString("scope", str3);
        bundle.putString("sender", str2);
        bundle.putString("subtype", str2);
        bundle.putString("appid", str);
        bundle.putString("gmp_app_id", this.f10218a.c().b());
        bundle.putString("gmsv", Integer.toString(this.f10219b.e()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.f10219b.c());
        bundle.putString("app_ver_name", this.f10219b.d());
        bundle.putString("firebase-app-name-hash", a());
        try {
            String strA = ((com.google.firebase.installations.h) com.google.android.gms.j.o.a((com.google.android.gms.j.l) this.f.a(false))).a();
            if (TextUtils.isEmpty(strA)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", strA);
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("cliv", "fcm-22.0.0");
        com.google.firebase.d.c cVar = this.e.get();
        com.google.firebase.g.g gVar = this.f10221d.get();
        if (cVar != null && gVar != null && (aVarA = cVar.a("fire-iid")) != c.a.NONE) {
            bundle.putString("Firebase-Client-Log-Type", Integer.toString(aVarA.a()));
            bundle.putString("Firebase-Client", gVar.a());
        }
        return bundle;
    }

    private com.google.android.gms.j.l<String> b(com.google.android.gms.j.l<Bundle> lVar) {
        return lVar.a(ab.f10222a, new com.google.android.gms.j.c(this) { // from class: com.google.firebase.messaging.ac

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final aa f10223a;

            {
                this.f10223a = this;
            }

            @Override // com.google.android.gms.j.c
            public Object then(com.google.android.gms.j.l lVar2) {
                return this.f10223a.a(lVar2);
            }
        });
    }

    static boolean b(String str) {
        return "SERVICE_NOT_AVAILABLE".equals(str) || "INTERNAL_SERVER_ERROR".equals(str) || "InternalServerError".equals(str);
    }

    com.google.android.gms.j.l<String> a(String str) {
        return b(a(str, ah.a(this.f10218a), "*", new Bundle()));
    }

    com.google.android.gms.j.l<?> a(String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        String strValueOf = String.valueOf(str3);
        bundle.putString("gcm.topic", strValueOf.length() != 0 ? "/topics/".concat(strValueOf) : new String("/topics/"));
        String strValueOf2 = String.valueOf(str3);
        return b(a(str, str2, strValueOf2.length() != 0 ? "/topics/".concat(strValueOf2) : new String("/topics/"), bundle));
    }

    final /* synthetic */ String a(com.google.android.gms.j.l lVar) throws Exception {
        return a((Bundle) lVar.a(IOException.class));
    }

    com.google.android.gms.j.l<?> b(String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        String strValueOf = String.valueOf(str3);
        bundle.putString("gcm.topic", strValueOf.length() != 0 ? "/topics/".concat(strValueOf) : new String("/topics/"));
        bundle.putString("delete", "1");
        String strValueOf2 = String.valueOf(str3);
        return b(a(str, str2, strValueOf2.length() != 0 ? "/topics/".concat(strValueOf2) : new String("/topics/"), bundle));
    }

    private String a(Bundle bundle) throws IOException {
        if (bundle == null) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        String string = bundle.getString("registration_id");
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString("unregistered");
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString("error");
        if ("RST".equals(string3)) {
            throw new IOException("INSTANCE_ID_RESET");
        }
        if (string3 != null) {
            throw new IOException(string3);
        }
        String strValueOf = String.valueOf(bundle);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 21);
        sb.append("Unexpected response: ");
        sb.append(strValueOf);
        Log.w("FirebaseMessaging", sb.toString(), new Throwable());
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }
}
