package com.bumptech.glide.load.a;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import com.bumptech.glide.load.a.e;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class m implements e<ParcelFileDescriptor> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f3967a;

    @Override // com.bumptech.glide.load.a.e
    public void b() {
    }

    public static boolean c() {
        return Build.VERSION.SDK_INT >= 21;
    }

    public m(ParcelFileDescriptor parcelFileDescriptor) {
        this.f3967a = new b(parcelFileDescriptor);
    }

    @Override // com.bumptech.glide.load.a.e
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public ParcelFileDescriptor a() throws IOException {
        return this.f3967a.a();
    }

    public static final class a implements e.a<ParcelFileDescriptor> {
        @Override // com.bumptech.glide.load.a.e.a
        public e<ParcelFileDescriptor> a(ParcelFileDescriptor parcelFileDescriptor) {
            return new m(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.a.e.a
        public Class<ParcelFileDescriptor> a() {
            return ParcelFileDescriptor.class;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ParcelFileDescriptor f3968a;

        b(ParcelFileDescriptor parcelFileDescriptor) {
            this.f3968a = parcelFileDescriptor;
        }

        ParcelFileDescriptor a() throws IOException {
            try {
                Os.lseek(this.f3968a.getFileDescriptor(), 0L, OsConstants.SEEK_SET);
                return this.f3968a;
            } catch (ErrnoException e) {
                throw new IOException(e);
            }
        }
    }
}
