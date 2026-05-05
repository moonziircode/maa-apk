package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;

/* JADX INFO: loaded from: classes.dex */
public class h extends RecyclerView.t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected PointF f3224c;
    private final DisplayMetrics f;
    private float h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final LinearInterpolator f3222a = new LinearInterpolator();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final DecelerateInterpolator f3223b = new DecelerateInterpolator();
    private boolean g = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f3225d = 0;
    protected int e = 0;

    private int b(int i, int i2) {
        int i3 = i - i2;
        if (i * i3 <= 0) {
            return 0;
        }
        return i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    protected void a() {
    }

    public h(Context context) {
        this.f = context.getResources().getDisplayMetrics();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    protected void a(View view, RecyclerView.u uVar, RecyclerView.t.a aVar) {
        int iB = b(view, c());
        int iA = a(view, d());
        int iA2 = a((int) Math.sqrt((iB * iB) + (iA * iA)));
        if (iA2 > 0) {
            aVar.a(-iB, -iA, iA2, this.f3223b);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    protected void a(int i, int i2, RecyclerView.u uVar, RecyclerView.t.a aVar) {
        if (j() == 0) {
            f();
            return;
        }
        this.f3225d = b(this.f3225d, i);
        int iB = b(this.e, i2);
        this.e = iB;
        if (this.f3225d == 0 && iB == 0) {
            a(aVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    protected void b() {
        this.e = 0;
        this.f3225d = 0;
        this.f3224c = null;
    }

    protected float a(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    private float k() {
        if (!this.g) {
            this.h = a(this.f);
            this.g = true;
        }
        return this.h;
    }

    protected int a(int i) {
        return (int) Math.ceil(((double) b(i)) / 0.3356d);
    }

    protected int b(int i) {
        return (int) Math.ceil(Math.abs(i) * k());
    }

    protected int c() {
        PointF pointF = this.f3224c;
        if (pointF == null || pointF.x == 0.0f) {
            return 0;
        }
        return this.f3224c.x > 0.0f ? 1 : -1;
    }

    protected int d() {
        PointF pointF = this.f3224c;
        if (pointF == null || pointF.y == 0.0f) {
            return 0;
        }
        return this.f3224c.y > 0.0f ? 1 : -1;
    }

    protected void a(RecyclerView.t.a aVar) {
        PointF pointFD = d(i());
        if (pointFD == null || (pointFD.x == 0.0f && pointFD.y == 0.0f)) {
            aVar.a(i());
            f();
            return;
        }
        a(pointFD);
        this.f3224c = pointFD;
        this.f3225d = (int) (pointFD.x * 10000.0f);
        this.e = (int) (pointFD.y * 10000.0f);
        aVar.a((int) (this.f3225d * 1.2f), (int) (this.e * 1.2f), (int) (b(ModuleDescriptor.MODULE_VERSION) * 1.2f), this.f3222a);
    }

    public int a(int i, int i2, int i3, int i4, int i5) {
        if (i5 == -1) {
            return i3 - i;
        }
        if (i5 != 0) {
            if (i5 == 1) {
                return i4 - i2;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i6 = i3 - i;
        if (i6 > 0) {
            return i6;
        }
        int i7 = i4 - i2;
        if (i7 < 0) {
            return i7;
        }
        return 0;
    }

    public int a(View view, int i) {
        RecyclerView.i iVarE = e();
        if (iVarE == null || !iVarE.g()) {
            return 0;
        }
        RecyclerView.j jVar = (RecyclerView.j) view.getLayoutParams();
        return a(iVarE.i(view) - jVar.topMargin, iVarE.k(view) + jVar.bottomMargin, iVarE.E(), iVarE.C() - iVarE.G(), i);
    }

    public int b(View view, int i) {
        RecyclerView.i iVarE = e();
        if (iVarE == null || !iVarE.f()) {
            return 0;
        }
        RecyclerView.j jVar = (RecyclerView.j) view.getLayoutParams();
        return a(iVarE.h(view) - jVar.leftMargin, iVarE.j(view) + jVar.rightMargin, iVarE.D(), iVarE.B() - iVarE.F(), i);
    }
}
