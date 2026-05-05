package com.bumptech.glide.load.d.c;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.load.b.v;
import com.bumptech.glide.load.i;
import com.bumptech.glide.load.k;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class e implements k<Uri, Drawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4362a;

    public e(Context context) {
        this.f4362a = context.getApplicationContext();
    }

    @Override // com.bumptech.glide.load.k
    public boolean a(Uri uri, i iVar) {
        return uri.getScheme().equals("android.resource");
    }

    @Override // com.bumptech.glide.load.k
    public v<Drawable> a(Uri uri, int i, int i2, i iVar) {
        Context contextA = a(uri, uri.getAuthority());
        return d.a(a.a(this.f4362a, contextA, a(contextA, uri)));
    }

    private Context a(Uri uri, String str) {
        if (str.equals(this.f4362a.getPackageName())) {
            return this.f4362a;
        }
        try {
            return this.f4362a.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            if (str.contains(this.f4362a.getPackageName())) {
                return this.f4362a;
            }
            throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e);
        }
    }

    private int a(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            return b(context, uri);
        }
        if (pathSegments.size() == 1) {
            return a(uri);
        }
        throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
    }

    private int b(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        String authority = uri.getAuthority();
        String str = pathSegments.get(0);
        String str2 = pathSegments.get(1);
        int identifier = context.getResources().getIdentifier(str2, str, authority);
        if (identifier == 0) {
            identifier = Resources.getSystem().getIdentifier(str2, str, "android");
        }
        if (identifier != 0) {
            return identifier;
        }
        throw new IllegalArgumentException("Failed to find resource id for: " + uri);
    }

    private int a(Uri uri) {
        try {
            return Integer.parseInt(uri.getPathSegments().get(0));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e);
        }
    }
}
