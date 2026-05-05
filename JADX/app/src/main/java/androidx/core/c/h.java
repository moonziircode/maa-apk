package androidx.core.c;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
final class h implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LocaleList f1924a;

    h(LocaleList localeList) {
        this.f1924a = localeList;
    }

    @Override // androidx.core.c.g
    public Object a() {
        return this.f1924a;
    }

    @Override // androidx.core.c.g
    public Locale a(int i) {
        return this.f1924a.get(i);
    }

    @Override // androidx.core.c.g
    public int b() {
        return this.f1924a.size();
    }

    public boolean equals(Object obj) {
        return this.f1924a.equals(((g) obj).a());
    }

    public int hashCode() {
        return this.f1924a.hashCode();
    }

    public String toString() {
        return this.f1924a.toString();
    }
}
