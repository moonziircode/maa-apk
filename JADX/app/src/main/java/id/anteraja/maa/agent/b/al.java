package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaCommisionViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class al extends ak {
    private static final ViewDataBinding.b v = null;
    private static final SparseIntArray w;
    private final FontTextView A;
    private final FontTextView B;
    private long C;
    private final id.anteraja.maa.common.b.e x;
    private final ConstraintLayout y;
    private final FontTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        w = sparseIntArray;
        sparseIntArray.put(b.f.nP, 8);
        sparseIntArray.put(b.f.ar, 9);
        sparseIntArray.put(b.f.dd, 10);
        sparseIntArray.put(b.f.dB, 11);
        sparseIntArray.put(b.f.dK, 12);
        sparseIntArray.put(b.f.ks, 13);
        sparseIntArray.put(b.f.ia, 14);
        sparseIntArray.put(b.f.ku, 15);
        sparseIntArray.put(b.f.f11203id, 16);
        sparseIntArray.put(b.f.kt, 17);
        sparseIntArray.put(b.f.uc, 18);
        sparseIntArray.put(b.f.sj, 19);
        sparseIntArray.put(b.f.mD, 20);
        sparseIntArray.put(b.f.lO, 21);
        sparseIntArray.put(b.f.ls, 22);
    }

    public al(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 23, v, w));
    }

    private al(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 6, (AppCompatImageView) objArr[9], (AppCompatImageView) objArr[2], (AppCompatImageView) objArr[1], (ConstraintLayout) objArr[10], (ConstraintLayout) objArr[11], (ConstraintLayout) objArr[12], (Guideline) objArr[14], (Guideline) objArr[16], (FontTextView) objArr[13], (FontTextView) objArr[17], (FontTextView) objArr[15], (ProgressBar) objArr[22], (RecyclerView) objArr[21], (SwipeRefreshLayout) objArr[20], (ConstraintLayout) objArr[8], (FontTextView) objArr[3], (FontTextView) objArr[19], (View) objArr[18]);
        this.C = -1L;
        this.f11242d.setTag(null);
        this.e.setTag(null);
        this.x = objArr[7] != null ? id.anteraja.maa.common.b.e.a((View) objArr[7]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.y = constraintLayout;
        constraintLayout.setTag(null);
        FontTextView fontTextView = (FontTextView) objArr[4];
        this.z = fontTextView;
        fontTextView.setTag(null);
        FontTextView fontTextView2 = (FontTextView) objArr[5];
        this.A = fontTextView2;
        fontTextView2.setTag(null);
        FontTextView fontTextView3 = (FontTextView) objArr[6];
        this.B = fontTextView3;
        fontTextView3.setTag(null);
        this.r.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.C = 128L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.C != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.ak
    public void a(MaaCommisionViewModel maaCommisionViewModel) {
        this.u = maaCommisionViewModel;
        synchronized (this) {
            this.C |= 64;
        }
        a(id.anteraja.maa.agent.a.f11178b);
        super.e();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        if (i == 0) {
            return a((androidx.lifecycle.w<Double>) obj, i2);
        }
        if (i == 1) {
            return b((androidx.lifecycle.w<Integer>) obj, i2);
        }
        if (i == 2) {
            return c((androidx.lifecycle.w) obj, i2);
        }
        if (i == 3) {
            return d((androidx.lifecycle.w) obj, i2);
        }
        if (i == 4) {
            return e((androidx.lifecycle.w) obj, i2);
        }
        if (i != 5) {
            return false;
        }
        return f((androidx.lifecycle.w) obj, i2);
    }

    private boolean a(androidx.lifecycle.w<Double> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.C |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.C |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.C |= 4;
        }
        return true;
    }

    private boolean d(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.C |= 8;
        }
        return true;
    }

    private boolean e(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.C |= 16;
        }
        return true;
    }

    private boolean f(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.C |= 32;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ed  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            Method dump skipped, instruction units count: 319
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.al.b():void");
    }
}
