package com.bumptech.glide.load.c;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.load.c.n;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class s<Data> implements n<Integer, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n<Uri, Data> f4261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f4262b;

    @Override // com.bumptech.glide.load.c.n
    public boolean a(Integer num) {
        return true;
    }

    public s(Resources resources, n<Uri, Data> nVar) {
        this.f4262b = resources;
        this.f4261a = nVar;
    }

    @Override // com.bumptech.glide.load.c.n
    public n.a<Data> a(Integer num, int i, int i2, com.bumptech.glide.load.i iVar) {
        Uri uriB = b(num);
        if (uriB == null) {
            return null;
        }
        return this.f4261a.a(uriB, i, i2, iVar);
    }

    private Uri b(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f4262b.getResourcePackageName(num.intValue()) + '/' + this.f4262b.getResourceTypeName(num.intValue()) + '/' + this.f4262b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e) {
            if (!Log.isLoggable("ResourceLoader", 5)) {
                return null;
            }
            Log.w("ResourceLoader", "Received invalid resource id: " + num, e);
            return null;
        }
    }

    public static class c implements o<Integer, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f4265a;

        public c(Resources resources) {
            this.f4265a = resources;
        }

        @Override // com.bumptech.glide.load.c.o
        public n<Integer, InputStream> a(r rVar) {
            return new s(this.f4265a, rVar.a(Uri.class, InputStream.class));
        }
    }

    public static class b implements o<Integer, ParcelFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f4264a;

        public b(Resources resources) {
            this.f4264a = resources;
        }

        @Override // com.bumptech.glide.load.c.o
        public n<Integer, ParcelFileDescriptor> a(r rVar) {
            return new s(this.f4264a, rVar.a(Uri.class, ParcelFileDescriptor.class));
        }
    }

    public static final class a implements o<Integer, AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f4263a;

        public a(Resources resources) {
            this.f4263a = resources;
        }

        @Override // com.bumptech.glide.load.c.o
        public n<Integer, AssetFileDescriptor> a(r rVar) {
            return new s(this.f4263a, rVar.a(Uri.class, AssetFileDescriptor.class));
        }
    }

    public static class d implements o<Integer, Uri> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f4266a;

        public d(Resources resources) {
            this.f4266a = resources;
        }

        @Override // com.bumptech.glide.load.c.o
        public n<Integer, Uri> a(r rVar) {
            return new s(this.f4266a, v.a());
        }
    }
}
