package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;

/* JADX INFO: loaded from: classes.dex */
public final class km {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ey f8144a;

    public km(ey eyVar) {
        this.f8144a = eyVar;
    }

    final void a() {
        this.f8144a.z_().u_();
        if (c()) {
            if (d()) {
                this.f8144a.m().p.a(null);
                Bundle bundle = new Bundle();
                bundle.putString("source", "(not set)");
                bundle.putString("medium", "(not set)");
                bundle.putString("_cis", "intent");
                bundle.putLong("_cc", 1L);
                this.f8144a.p().c("auto", "_cmpx", bundle);
            } else {
                String strA = this.f8144a.m().p.a();
                if (TextUtils.isEmpty(strA)) {
                    this.f8144a.y_().L_().a("Cache still valid but referrer not found");
                } else {
                    long jA = ((this.f8144a.m().q.a() / 3600000) - 1) * 3600000;
                    Uri uri = Uri.parse(strA);
                    Bundle bundle2 = new Bundle();
                    Pair pair = new Pair(uri.getPath(), bundle2);
                    for (String str : uri.getQueryParameterNames()) {
                        bundle2.putString(str, uri.getQueryParameter(str));
                    }
                    ((Bundle) pair.second).putLong("_cc", jA);
                    this.f8144a.p().c(pair.first == null ? "app" : (String) pair.first, "_cmp", (Bundle) pair.second);
                }
                this.f8144a.m().p.a(null);
            }
            this.f8144a.m().q.a(0L);
        }
    }

    final void a(String str, Bundle bundle) {
        String string;
        this.f8144a.z_().u_();
        if (this.f8144a.D()) {
            return;
        }
        if (bundle.isEmpty()) {
            string = null;
        } else {
            if (true == str.isEmpty()) {
                str = "auto";
            }
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            string = builder.build().toString();
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.f8144a.m().p.a(string);
        this.f8144a.m().q.a(this.f8144a.c().a());
    }

    final void b() {
        if (c() && d()) {
            this.f8144a.m().p.a(null);
        }
    }

    final boolean c() {
        return this.f8144a.m().q.a() > 0;
    }

    final boolean d() {
        return c() && this.f8144a.c().a() - this.f8144a.m().q.a() > this.f8144a.f().c(null, da.Q);
    }
}
