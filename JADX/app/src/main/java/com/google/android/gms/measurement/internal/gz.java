package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
final class gz implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f7923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Uri f7924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f7925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ String f7926d;
    final /* synthetic */ hb e;

    gz(hb hbVar, boolean z, Uri uri, String str, String str2) {
        this.e = hbVar;
        this.f7923a = z;
        this.f7924b = uri;
        this.f7925c = str;
        this.f7926d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleA;
        Bundle bundleA2;
        hb hbVar = this.e;
        boolean z = this.f7923a;
        Uri uri = this.f7924b;
        String str = this.f7925c;
        String str2 = this.f7926d;
        hbVar.f7930a.u_();
        try {
            kd kdVarU = hbVar.f7930a.s.u();
            if (TextUtils.isEmpty(str2)) {
                bundleA = null;
            } else if (str2.contains("gclid") || str2.contains("utm_campaign") || str2.contains("utm_source") || str2.contains("utm_medium")) {
                String strValueOf = String.valueOf(str2);
                bundleA = kdVarU.a(Uri.parse(strValueOf.length() != 0 ? "https://google.com/search?".concat(strValueOf) : new String("https://google.com/search?")));
                if (bundleA != null) {
                    bundleA.putString("_cis", "referrer");
                }
            } else {
                kdVarU.s.y_().J_().a("Activity created with data 'referrer' without required params");
                bundleA = null;
            }
            if (z && (bundleA2 = hbVar.f7930a.s.u().a(uri)) != null) {
                bundleA2.putString("_cis", "intent");
                if (!bundleA2.containsKey("gclid") && bundleA != null && bundleA.containsKey("gclid")) {
                    bundleA2.putString("_cer", String.format("gclid=%s", bundleA.getString("gclid")));
                }
                hbVar.f7930a.c(str, "_cmp", bundleA2);
                hbVar.f7930a.f7932b.a(str, bundleA2);
            }
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            hbVar.f7930a.s.y_().J_().a("Activity created with referrer", str2);
            if (hbVar.f7930a.s.f().e(null, da.aa)) {
                if (bundleA != null) {
                    hbVar.f7930a.c(str, "_cmp", bundleA);
                    hbVar.f7930a.f7932b.a(str, bundleA);
                } else {
                    hbVar.f7930a.s.y_().J_().a("Referrer does not contain valid parameters", str2);
                }
                hbVar.f7930a.a("auto", "_ldl", (Object) null, true);
                return;
            }
            if (!str2.contains("gclid") || (!str2.contains("utm_campaign") && !str2.contains("utm_source") && !str2.contains("utm_medium") && !str2.contains("utm_term") && !str2.contains("utm_content"))) {
                hbVar.f7930a.s.y_().J_().a("Activity created with data 'referrer' without required params");
            } else {
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                hbVar.f7930a.a("auto", "_ldl", (Object) str2, true);
            }
        } catch (RuntimeException e) {
            hbVar.f7930a.s.y_().K_().a("Throwable caught in handleReferrerForOnActivityCreated", e);
        }
    }
}
