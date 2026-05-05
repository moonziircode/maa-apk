package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaDistrictViewModel;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class an extends am {
    private static final ViewDataBinding.b l = null;
    private static final SparseIntArray m;
    private final id.anteraja.maa.common.b.e n;
    private final ConstraintLayout o;
    private final FontTextView p;
    private long q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        m = sparseIntArray;
        sparseIntArray.put(b.f.nP, 4);
        sparseIntArray.put(b.f.ar, 5);
        sparseIntArray.put(b.f.ds, 6);
        sparseIntArray.put(b.f.fb, 7);
        sparseIntArray.put(b.f.et, 8);
        sparseIntArray.put(b.f.jP, 9);
        sparseIntArray.put(b.f.fT, 10);
    }

    public an(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 11, l, m));
    }

    private an(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 2, (AppCompatImageView) objArr[5], (ConstraintLayout) objArr[6], (ConstraintLayout) objArr[8], (CardView) objArr[7], (FontEditText) objArr[10], (ImageView) objArr[9], (RecyclerView) objArr[1], (ConstraintLayout) objArr[4]);
        this.q = -1L;
        this.n = objArr[3] != null ? id.anteraja.maa.common.b.e.a((View) objArr[3]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.o = constraintLayout;
        constraintLayout.setTag(null);
        FontTextView fontTextView = (FontTextView) objArr[2];
        this.p = fontTextView;
        fontTextView.setTag(null);
        this.i.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.q = 8L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.q != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.am
    public void a(MaaDistrictViewModel maaDistrictViewModel) {
        this.k = maaDistrictViewModel;
        synchronized (this) {
            this.q |= 4;
        }
        a(id.anteraja.maa.agent.a.f11178b);
        super.e();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        if (i == 0) {
            return a((androidx.lifecycle.w<Integer>) obj, i2);
        }
        if (i != 1) {
            return false;
        }
        return b((androidx.lifecycle.w<Integer>) obj, i2);
    }

    private boolean a(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.q |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.q |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        long j;
        androidx.lifecycle.w<Integer> wVarF;
        synchronized (this) {
            j = this.q;
            this.q = 0L;
        }
        MaaDistrictViewModel maaDistrictViewModel = this.k;
        if ((15 & j) != 0) {
            if ((j & 13) != 0) {
                wVarF = maaDistrictViewModel != null ? maaDistrictViewModel.f() : null;
                a(0, wVarF);
                if (wVarF != null) {
                    wVarF.a();
                }
            } else {
                wVarF = null;
            }
            if ((j & 14) != 0) {
                wVarG = maaDistrictViewModel != null ? maaDistrictViewModel.g() : null;
                a(1, wVarG);
                if (wVarG != null) {
                    wVarG.a();
                }
            }
        } else {
            wVarF = null;
        }
        if ((14 & j) != 0) {
            id.anteraja.maa.common.utils.binding.a.a(this.p, wVarG);
        }
        if ((j & 13) != 0) {
            id.anteraja.maa.common.utils.binding.a.a(this.i, wVarF);
        }
    }
}
