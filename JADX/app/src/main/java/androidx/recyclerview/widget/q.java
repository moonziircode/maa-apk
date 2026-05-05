package androidx.recyclerview.widget;

import android.view.View;
import com.karumi.dexter.R;

/* JADX INFO: loaded from: classes.dex */
class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f3243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f3244b = new a();

    interface b {
        int a();

        int a(View view);

        View a(int i);

        int b();

        int b(View view);
    }

    q(b bVar) {
        this.f3243a = bVar;
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f3245a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f3246b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f3247c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f3248d;
        int e;

        int a(int i, int i2) {
            if (i > i2) {
                return 1;
            }
            return i == i2 ? 2 : 4;
        }

        a() {
        }

        void a(int i, int i2, int i3, int i4) {
            this.f3246b = i;
            this.f3247c = i2;
            this.f3248d = i3;
            this.e = i4;
        }

        void a(int i) {
            this.f3245a = i | this.f3245a;
        }

        void a() {
            this.f3245a = 0;
        }

        boolean b() {
            int i = this.f3245a;
            if ((i & 7) != 0 && (i & (a(this.f3248d, this.f3246b) << 0)) == 0) {
                return false;
            }
            int i2 = this.f3245a;
            if ((i2 & R.styleable.AppCompatTheme_tooltipForegroundColor) != 0 && (i2 & (a(this.f3248d, this.f3247c) << 4)) == 0) {
                return false;
            }
            int i3 = this.f3245a;
            if ((i3 & 1792) != 0 && (i3 & (a(this.e, this.f3246b) << 8)) == 0) {
                return false;
            }
            int i4 = this.f3245a;
            return (i4 & 28672) == 0 || (i4 & (a(this.e, this.f3247c) << 12)) != 0;
        }
    }

    View a(int i, int i2, int i3, int i4) {
        int iA = this.f3243a.a();
        int iB = this.f3243a.b();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View viewA = this.f3243a.a(i);
            this.f3244b.a(iA, iB, this.f3243a.a(viewA), this.f3243a.b(viewA));
            if (i3 != 0) {
                this.f3244b.a();
                this.f3244b.a(i3);
                if (this.f3244b.b()) {
                    return viewA;
                }
            }
            if (i4 != 0) {
                this.f3244b.a();
                this.f3244b.a(i4);
                if (this.f3244b.b()) {
                    view = viewA;
                }
            }
            i += i5;
        }
        return view;
    }

    boolean a(View view, int i) {
        this.f3244b.a(this.f3243a.a(), this.f3243a.b(), this.f3243a.a(view), this.f3243a.b(view));
        if (i == 0) {
            return false;
        }
        this.f3244b.a();
        this.f3244b.a(i);
        return this.f3244b.b();
    }
}
