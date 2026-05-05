package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.z;
import androidx.lifecycle.i;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new Parcelable.Creator<b>() { // from class: androidx.fragment.app.b.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i) {
            return new b[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int[] f2373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList<String> f2374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int[] f2375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int[] f2376d;
    final int e;
    final String f;
    final int g;
    final int h;
    final CharSequence i;
    final int j;
    final CharSequence k;
    final ArrayList<String> l;
    final ArrayList<String> m;
    final boolean n;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public b(a aVar) {
        int size = aVar.f2502d.size();
        this.f2373a = new int[size * 5];
        if (!aVar.j) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f2374b = new ArrayList<>(size);
        this.f2375c = new int[size];
        this.f2376d = new int[size];
        int i = 0;
        int i2 = 0;
        while (i < size) {
            z.a aVar2 = aVar.f2502d.get(i);
            int i3 = i2 + 1;
            this.f2373a[i2] = aVar2.f2503a;
            this.f2374b.add(aVar2.f2504b != null ? aVar2.f2504b.mWho : null);
            int i4 = i3 + 1;
            this.f2373a[i3] = aVar2.f2505c;
            int i5 = i4 + 1;
            this.f2373a[i4] = aVar2.f2506d;
            int i6 = i5 + 1;
            this.f2373a[i5] = aVar2.e;
            this.f2373a[i6] = aVar2.f;
            this.f2375c[i] = aVar2.g.ordinal();
            this.f2376d[i] = aVar2.h.ordinal();
            i++;
            i2 = i6 + 1;
        }
        this.e = aVar.i;
        this.f = aVar.l;
        this.g = aVar.f2297c;
        this.h = aVar.m;
        this.i = aVar.n;
        this.j = aVar.o;
        this.k = aVar.p;
        this.l = aVar.q;
        this.m = aVar.r;
        this.n = aVar.s;
    }

    public b(Parcel parcel) {
        this.f2373a = parcel.createIntArray();
        this.f2374b = parcel.createStringArrayList();
        this.f2375c = parcel.createIntArray();
        this.f2376d = parcel.createIntArray();
        this.e = parcel.readInt();
        this.f = parcel.readString();
        this.g = parcel.readInt();
        this.h = parcel.readInt();
        this.i = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.j = parcel.readInt();
        this.k = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.l = parcel.createStringArrayList();
        this.m = parcel.createStringArrayList();
        this.n = parcel.readInt() != 0;
    }

    public a a(n nVar) {
        a aVar = new a(nVar);
        int i = 0;
        int i2 = 0;
        while (i < this.f2373a.length) {
            z.a aVar2 = new z.a();
            int i3 = i + 1;
            aVar2.f2503a = this.f2373a[i];
            if (n.a(2)) {
                Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i2 + " base fragment #" + this.f2373a[i3]);
            }
            String str = this.f2374b.get(i2);
            if (str != null) {
                aVar2.f2504b = nVar.c(str);
            } else {
                aVar2.f2504b = null;
            }
            aVar2.g = i.b.values()[this.f2375c[i2]];
            aVar2.h = i.b.values()[this.f2376d[i2]];
            int i4 = i3 + 1;
            aVar2.f2505c = this.f2373a[i3];
            int i5 = i4 + 1;
            aVar2.f2506d = this.f2373a[i4];
            int i6 = i5 + 1;
            aVar2.e = this.f2373a[i5];
            aVar2.f = this.f2373a[i6];
            aVar.e = aVar2.f2505c;
            aVar.f = aVar2.f2506d;
            aVar.g = aVar2.e;
            aVar.h = aVar2.f;
            aVar.a(aVar2);
            i2++;
            i = i6 + 1;
        }
        aVar.i = this.e;
        aVar.l = this.f;
        aVar.f2297c = this.g;
        aVar.j = true;
        aVar.m = this.h;
        aVar.n = this.i;
        aVar.o = this.j;
        aVar.p = this.k;
        aVar.q = this.l;
        aVar.r = this.m;
        aVar.s = this.n;
        aVar.a(1);
        return aVar;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.f2373a);
        parcel.writeStringList(this.f2374b);
        parcel.writeIntArray(this.f2375c);
        parcel.writeIntArray(this.f2376d);
        parcel.writeInt(this.e);
        parcel.writeString(this.f);
        parcel.writeInt(this.g);
        parcel.writeInt(this.h);
        TextUtils.writeToParcel(this.i, parcel, 0);
        parcel.writeInt(this.j);
        TextUtils.writeToParcel(this.k, parcel, 0);
        parcel.writeStringList(this.l);
        parcel.writeStringList(this.m);
        parcel.writeInt(this.n ? 1 : 0);
    }
}
