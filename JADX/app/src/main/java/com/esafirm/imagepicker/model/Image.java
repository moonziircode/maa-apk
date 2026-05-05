package com.esafirm.imagepicker.model;

import android.content.ContentUris;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.MediaStore;
import com.esafirm.imagepicker.helper.c;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.n;

/* JADX INFO: renamed from: com.esafirm.imagepicker.c.b, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0096\u0002J\u0019\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/esafirm/imagepicker/model/Image;", "Landroid/os/Parcelable;", "id", BuildConfig.FLAVOR, "name", BuildConfig.FLAVOR, "path", "(JLjava/lang/String;Ljava/lang/String;)V", "getId", "()J", "getName", "()Ljava/lang/String;", "getPath", "uri", "Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "uriHolder", "getUriHolder$annotations", "()V", "describeContents", BuildConfig.FLAVOR, "equals", BuildConfig.FLAVOR, "o", BuildConfig.FLAVOR, "writeToParcel", BuildConfig.FLAVOR, "parcel", "Landroid/os/Parcel;", "flags", "imagepicker_release"}, k = 1, mv = {1, 4, 0})
public class Image implements Parcelable {
    public static final Parcelable.Creator CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Uri f4492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f4495d;

    /* JADX INFO: renamed from: com.esafirm.imagepicker.c.b$a */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    public static class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            j.d(parcel, "in");
            return new Image(parcel.readLong(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new Image[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        j.d(parcel, "parcel");
        parcel.writeLong(this.f4493b);
        parcel.writeString(this.f4494c);
        parcel.writeString(this.f4495d);
    }

    public Image(long j, String str, String str2) {
        j.d(str, "name");
        j.d(str2, "path");
        this.f4493b = j;
        this.f4494c = str;
        this.f4495d = str2;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getF4493b() {
        return this.f4493b;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getF4494c() {
        return this.f4494c;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getF4495d() {
        return this.f4495d;
    }

    public final Uri a() {
        Uri uri;
        Uri uri2 = this.f4492a;
        if (uri2 != null) {
            return uri2;
        }
        if (c.b(this)) {
            uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        } else {
            uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        }
        Uri uriWithAppendedId = ContentUris.withAppendedId(uri, this.f4493b);
        this.f4492a = uriWithAppendedId;
        j.b(uriWithAppendedId, "let {\n                va…          }\n            }");
        return uriWithAppendedId;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || (!j.a(getClass(), o.getClass()))) {
            return false;
        }
        return n.a(((Image) o).f4495d, this.f4495d, true);
    }
}
