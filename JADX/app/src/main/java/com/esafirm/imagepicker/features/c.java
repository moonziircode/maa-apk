package com.esafirm.imagepicker.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.esafirm.imagepicker.model.Image;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class c extends com.esafirm.imagepicker.features.c.a implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new Parcelable.Creator<c>() { // from class: com.esafirm.imagepicker.features.c.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c createFromParcel(Parcel parcel) {
            return new c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c[] newArray(int i) {
            return new c[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<Image> f4513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<File> f4514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f4515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f4516d;
    private String e;
    private int f;
    private int g;
    private int h;
    private int i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private transient String o;

    @Override // com.esafirm.imagepicker.features.c.a, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public c() {
        this.f = -1;
    }

    public int a() {
        return this.f;
    }

    public int b() {
        return this.g;
    }

    public void a(int i) {
        this.g = i;
    }

    public int c() {
        return this.h;
    }

    public void b(int i) {
        this.h = i;
    }

    public boolean d() {
        return this.n;
    }

    public void a(boolean z) {
        this.n = z;
    }

    public boolean e() {
        return this.k;
    }

    public boolean f() {
        return this.l;
    }

    public boolean g() {
        return this.m;
    }

    public String h() {
        return this.f4515c;
    }

    public String i() {
        return this.f4516d;
    }

    public String j() {
        return this.e;
    }

    public ArrayList<Image> k() {
        return this.f4513a;
    }

    public void a(ArrayList<Image> arrayList) {
        this.f4513a = arrayList;
    }

    public ArrayList<File> l() {
        return this.f4514b;
    }

    public boolean m() {
        return this.j;
    }

    public void b(boolean z) {
        this.j = z;
    }

    public void c(int i) {
        this.i = i;
    }

    public int n() {
        return this.i;
    }

    public String o() {
        return this.o;
    }

    @Override // com.esafirm.imagepicker.features.c.a, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.f4513a);
        parcel.writeByte((byte) (this.f4514b != null ? 1 : 0));
        ArrayList<File> arrayList = this.f4514b;
        if (arrayList != null) {
            parcel.writeList(arrayList);
        }
        parcel.writeString(this.f4515c);
        parcel.writeString(this.f4516d);
        parcel.writeString(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
        parcel.writeInt(this.h);
        parcel.writeInt(this.i);
        parcel.writeByte(this.j ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.k ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.l ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.m ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.n ? (byte) 1 : (byte) 0);
    }

    protected c(Parcel parcel) {
        super(parcel);
        this.f = -1;
        this.f4513a = parcel.createTypedArrayList(Image.CREATOR);
        if (parcel.readByte() != 0) {
            ArrayList<File> arrayList = new ArrayList<>();
            this.f4514b = arrayList;
            parcel.readList(arrayList, File.class.getClassLoader());
        }
        this.f4515c = parcel.readString();
        this.f4516d = parcel.readString();
        this.e = parcel.readString();
        this.f = parcel.readInt();
        this.g = parcel.readInt();
        this.h = parcel.readInt();
        this.i = parcel.readInt();
        this.j = parcel.readByte() != 0;
        this.k = parcel.readByte() != 0;
        this.l = parcel.readByte() != 0;
        this.m = parcel.readByte() != 0;
        this.n = parcel.readByte() != 0;
    }
}
