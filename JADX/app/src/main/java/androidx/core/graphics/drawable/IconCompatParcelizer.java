package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(androidx.versionedparcelable.b bVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f2130a = bVar.b(iconCompat.f2130a, 1);
        iconCompat.f2132c = bVar.b(iconCompat.f2132c, 2);
        iconCompat.f2133d = bVar.b(iconCompat.f2133d, 3);
        iconCompat.e = bVar.b(iconCompat.e, 4);
        iconCompat.f = bVar.b(iconCompat.f, 5);
        iconCompat.g = (ColorStateList) bVar.b(iconCompat.g, 6);
        iconCompat.j = bVar.b(iconCompat.j, 7);
        iconCompat.f();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, androidx.versionedparcelable.b bVar) {
        bVar.a(true, true);
        iconCompat.a(bVar.a());
        if (-1 != iconCompat.f2130a) {
            bVar.a(iconCompat.f2130a, 1);
        }
        if (iconCompat.f2132c != null) {
            bVar.a(iconCompat.f2132c, 2);
        }
        if (iconCompat.f2133d != null) {
            bVar.a(iconCompat.f2133d, 3);
        }
        if (iconCompat.e != 0) {
            bVar.a(iconCompat.e, 4);
        }
        if (iconCompat.f != 0) {
            bVar.a(iconCompat.f, 5);
        }
        if (iconCompat.g != null) {
            bVar.a(iconCompat.g, 6);
        }
        if (iconCompat.j != null) {
            bVar.a(iconCompat.j, 7);
        }
    }
}
