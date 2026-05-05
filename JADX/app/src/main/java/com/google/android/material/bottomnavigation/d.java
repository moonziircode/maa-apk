package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.r;
import com.google.android.material.internal.f;

/* JADX INFO: loaded from: classes.dex */
public class d implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g f8366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f8367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f8368c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f8369d;

    @Override // androidx.appcompat.view.menu.m
    public void a(g gVar, boolean z) {
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(m.a aVar) {
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean a(g gVar, i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean a(r rVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean b() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean b(g gVar, i iVar) {
        return false;
    }

    public void a(c cVar) {
        this.f8367b = cVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(Context context, g gVar) {
        this.f8366a = gVar;
        this.f8367b.a(gVar);
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(boolean z) {
        if (this.f8368c) {
            return;
        }
        if (z) {
            this.f8367b.b();
        } else {
            this.f8367b.c();
        }
    }

    public void a(int i) {
        this.f8369d = i;
    }

    @Override // androidx.appcompat.view.menu.m
    public int c() {
        return this.f8369d;
    }

    @Override // androidx.appcompat.view.menu.m
    public Parcelable f() {
        a aVar = new a();
        aVar.f8370a = this.f8367b.getSelectedItemId();
        aVar.f8371b = com.google.android.material.b.b.a(this.f8367b.getBadgeDrawables());
        return aVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(Parcelable parcelable) {
        if (parcelable instanceof a) {
            a aVar = (a) parcelable;
            this.f8367b.b(aVar.f8370a);
            this.f8367b.setBadgeDrawables(com.google.android.material.b.b.a(this.f8367b.getContext(), aVar.f8371b));
        }
    }

    public void b(boolean z) {
        this.f8368c = z;
    }

    static class a implements Parcelable {
        public static final Parcelable.Creator<a> CREATOR = new Parcelable.Creator<a>() { // from class: com.google.android.material.bottomnavigation.d.a.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public a[] newArray(int i) {
                return new a[i];
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8370a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        f f8371b;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        a() {
        }

        a(Parcel parcel) {
            this.f8370a = parcel.readInt();
            this.f8371b = (f) parcel.readParcelable(getClass().getClassLoader());
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f8370a);
            parcel.writeParcelable(this.f8371b, 0);
        }
    }
}
