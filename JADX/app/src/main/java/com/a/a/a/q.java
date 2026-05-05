package com.a.a.a;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.http.AndroidHttpClient;
import android.os.Build;
import com.a.a.a.e;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class q {
    public static com.a.a.o a(Context context, b bVar) {
        c cVar;
        c cVar2;
        String str;
        if (bVar == null) {
            if (Build.VERSION.SDK_INT >= 9) {
                cVar2 = new c((b) new j());
                return a(context, cVar2);
            }
            try {
                String packageName = context.getPackageName();
                str = packageName + "/" + context.getPackageManager().getPackageInfo(packageName, 0).versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
                str = "volley/0";
            }
            cVar = new c(new f(AndroidHttpClient.newInstance(str)));
        } else {
            cVar = new c(bVar);
        }
        cVar2 = cVar;
        return a(context, cVar2);
    }

    private static com.a.a.o a(Context context, com.a.a.h hVar) {
        final Context applicationContext = context.getApplicationContext();
        com.a.a.o oVar = new com.a.a.o(new e(new e.c() { // from class: com.a.a.a.q.1

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private File f3607b = null;

            @Override // com.a.a.a.e.c
            public File a() {
                if (this.f3607b == null) {
                    this.f3607b = new File(applicationContext.getCacheDir(), "volley");
                }
                return this.f3607b;
            }
        }), hVar);
        oVar.a();
        return oVar;
    }

    public static com.a.a.o a(Context context) {
        return a(context, (b) null);
    }
}
