package com.google.android.gms.common.data;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.a.a.a.k;
import com.google.android.gms.common.internal.a.c;
import com.google.android.gms.common.internal.q;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class DataHolder extends com.google.android.gms.common.internal.a.a implements Closeable {
    public static final Parcelable.Creator<DataHolder> CREATOR = new b();
    private static final a k = new com.google.android.gms.common.data.a(new String[0], null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String[] f5087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bundle f5088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CursorWindow[] f5089d;
    private final int e;
    private final Bundle f;
    private int[] g;
    private int h;
    private boolean i = false;
    private boolean j = true;

    DataHolder(int i, String[] strArr, CursorWindow[] cursorWindowArr, int i2, Bundle bundle) {
        this.f5086a = i;
        this.f5087b = strArr;
        this.f5089d = cursorWindowArr;
        this.e = i2;
        this.f = bundle;
    }

    public final void a() {
        this.f5088c = new Bundle();
        int i = 0;
        int i2 = 0;
        while (true) {
            String[] strArr = this.f5087b;
            if (i2 >= strArr.length) {
                break;
            }
            this.f5088c.putInt(strArr[i2], i2);
            i2++;
        }
        this.g = new int[this.f5089d.length];
        int numRows = 0;
        while (true) {
            CursorWindow[] cursorWindowArr = this.f5089d;
            if (i < cursorWindowArr.length) {
                this.g[i] = numRows;
                numRows += this.f5089d[i].getNumRows() - (numRows - cursorWindowArr[i].getStartPosition());
                i++;
            } else {
                this.h = numRows;
                return;
            }
        }
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String[] f5090a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList<HashMap<String, Object>> f5091b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f5092c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final HashMap<Object, Integer> f5093d;
        private boolean e;
        private String f;

        private a(String[] strArr, String str) {
            this.f5090a = (String[]) q.a(strArr);
            this.f5091b = new ArrayList<>();
            this.f5092c = null;
            this.f5093d = new HashMap<>();
            this.e = false;
            this.f = null;
        }

        /* synthetic */ a(String[] strArr, String str, com.google.android.gms.common.data.a aVar) {
            this(strArr, null);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = c.a(parcel);
        c.a(parcel, 1, this.f5087b, false);
        c.a(parcel, 2, (Parcelable[]) this.f5089d, i, false);
        c.a(parcel, 3, b());
        c.a(parcel, 4, c(), false);
        c.a(parcel, k.DEFAULT_IMAGE_TIMEOUT_MS, this.f5086a);
        c.a(parcel, iA);
        if ((i & 1) != 0) {
            close();
        }
    }

    public final int b() {
        return this.e;
    }

    public final Bundle c() {
        return this.f;
    }

    public final boolean d() {
        boolean z;
        synchronized (this) {
            z = this.i;
        }
        return z;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            if (!this.i) {
                this.i = true;
                int i = 0;
                while (true) {
                    CursorWindow[] cursorWindowArr = this.f5089d;
                    if (i >= cursorWindowArr.length) {
                        break;
                    }
                    cursorWindowArr[i].close();
                    i++;
                }
            }
        }
    }

    protected final void finalize() throws Throwable {
        try {
            if (this.j && this.f5089d.length > 0 && !d()) {
                close();
                String string = toString();
                StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 178);
                sb.append("Internal data leak within a DataBuffer object detected!  Be sure to explicitly call release() on all DataBuffer extending objects when you are done with them. (internal object: ");
                sb.append(string);
                sb.append(")");
                Log.e("DataBuffer", sb.toString());
            }
        } finally {
            super.finalize();
        }
    }
}
