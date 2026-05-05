package com.google.android.gms.f.k;

import com.karumi.dexter.BuildConfig;
import java.util.Arrays;
import java.util.Objects;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public final class av {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f6330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final au f6332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private au f6333d;

    /* synthetic */ av(String str, at atVar) {
        au auVar = new au(null);
        this.f6332c = auVar;
        this.f6333d = auVar;
        if (!f6330a) {
            synchronized (av.class) {
                if (!f6330a) {
                    f6330a = true;
                }
            }
        }
        Objects.requireNonNull(str);
        this.f6331b = str;
    }

    private final av b(String str, @NullableDecl Object obj) {
        au auVar = new au(null);
        this.f6333d.f6329c = auVar;
        this.f6333d = auVar;
        auVar.f6328b = obj;
        auVar.f6327a = str;
        return this;
    }

    public final av a(String str, @NullableDecl Object obj) {
        b(str, obj);
        return this;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.f6331b);
        sb.append('{');
        au auVar = this.f6332c.f6329c;
        String str = BuildConfig.FLAVOR;
        while (auVar != null) {
            Object obj = auVar.f6328b;
            sb.append(str);
            String str2 = auVar.f6327a;
            if (str2 != null) {
                sb.append(str2);
                sb.append('=');
            }
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r3.length() - 1);
            }
            auVar = auVar.f6329c;
            str = ", ";
        }
        sb.append('}');
        return sb.toString();
    }
}
