package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.f;
import com.google.firebase.g.f;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseCommonRegistrar implements f {
    @Override // com.google.firebase.components.f
    public List<com.google.firebase.components.b<?>> getComponents() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(com.google.firebase.g.b.b());
        arrayList.add(com.google.firebase.d.a.a());
        arrayList.add(com.google.firebase.g.f.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(com.google.firebase.g.f.a("fire-core", "20.0.0"));
        arrayList.add(com.google.firebase.g.f.a("device-name", a(Build.PRODUCT)));
        arrayList.add(com.google.firebase.g.f.a("device-model", a(Build.DEVICE)));
        arrayList.add(com.google.firebase.g.f.a("device-brand", a(Build.BRAND)));
        arrayList.add(com.google.firebase.g.f.a("android-target-sdk", new f.a() { // from class: com.google.firebase.-$$Lambda$FirebaseCommonRegistrar$fkJ90LRLvCgt3OncJrxBTXLmzIc
            @Override // com.google.firebase.g.f.a
            public final String extract(Object obj) {
                return FirebaseCommonRegistrar.d((Context) obj);
            }
        }));
        arrayList.add(com.google.firebase.g.f.a("android-min-sdk", new f.a() { // from class: com.google.firebase.-$$Lambda$FirebaseCommonRegistrar$OfBN9KwYh3-W43WfhUL9sPmZ5sQ
            @Override // com.google.firebase.g.f.a
            public final String extract(Object obj) {
                return FirebaseCommonRegistrar.c((Context) obj);
            }
        }));
        arrayList.add(com.google.firebase.g.f.a("android-platform", new f.a() { // from class: com.google.firebase.-$$Lambda$FirebaseCommonRegistrar$gAc7-V3AjiF-8METbgdKH05SoEA
            @Override // com.google.firebase.g.f.a
            public final String extract(Object obj) {
                return FirebaseCommonRegistrar.b((Context) obj);
            }
        }));
        arrayList.add(com.google.firebase.g.f.a("android-installer", new f.a() { // from class: com.google.firebase.-$$Lambda$FirebaseCommonRegistrar$4deTVYRsaKRfZKrt5wit3vn8wx0
            @Override // com.google.firebase.g.f.a
            public final String extract(Object obj) {
                return FirebaseCommonRegistrar.a((Context) obj);
            }
        }));
        String strA = com.google.firebase.g.d.a();
        if (strA != null) {
            arrayList.add(com.google.firebase.g.f.a("kotlin", strA));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String d(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.targetSdkVersion) : BuildConfig.FLAVOR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String c(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return (applicationInfo == null || Build.VERSION.SDK_INT < 24) ? BuildConfig.FLAVOR : String.valueOf(applicationInfo.minSdkVersion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String b(Context context) {
        return (Build.VERSION.SDK_INT < 16 || !context.getPackageManager().hasSystemFeature("android.hardware.type.television")) ? (Build.VERSION.SDK_INT < 20 || !context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) ? (Build.VERSION.SDK_INT < 23 || !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) ? (Build.VERSION.SDK_INT < 26 || !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) ? BuildConfig.FLAVOR : "embedded" : "auto" : "watch" : "tv";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String a(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName != null ? a(installerPackageName) : BuildConfig.FLAVOR;
    }

    private static String a(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }
}
