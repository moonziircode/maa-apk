package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaPaymentRevampViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class ji extends jh {
    private static final ViewDataBinding.b u = null;
    private static final SparseIntArray v;
    private long A;
    private final id.anteraja.maa.common.b.e w;
    private final ConstraintLayout x;
    private final EditText y;
    private androidx.databinding.f z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        v = sparseIntArray;
        sparseIntArray.put(b.f.nP, 8);
        sparseIntArray.put(b.f.ar, 9);
        sparseIntArray.put(b.f.de, 10);
        sparseIntArray.put(b.f.dd, 11);
        sparseIntArray.put(b.f.eZ, 12);
        sparseIntArray.put(b.f.tp, 13);
        sparseIntArray.put(b.f.oS, 14);
        sparseIntArray.put(b.f.hr, 15);
        sparseIntArray.put(b.f.hy, 16);
        sparseIntArray.put(b.f.hx, 17);
        sparseIntArray.put(b.f.bM, 18);
        sparseIntArray.put(b.f.dz, 19);
    }

    public ji(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 20, u, v));
    }

    private ji(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 5, (AppCompatImageView) objArr[9], (FontButton) objArr[6], (FontTextView) objArr[18], (ConstraintLayout) objArr[11], (ConstraintLayout) objArr[10], (ConstraintLayout) objArr[19], (CardView) objArr[12], (CardView) objArr[3], (CardView) objArr[5], (FontTextView) objArr[15], (FontTextView) objArr[17], (FontTextView) objArr[16], (FontTextView) objArr[1], (ConstraintLayout) objArr[8], (FontTextView) objArr[14], (FontTextView) objArr[2], (FontTextView) objArr[13]);
        this.z = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ji.1
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ji.this.y);
                MaaPaymentRevampViewModel maaPaymentRevampViewModel = ji.this.t;
                if (maaPaymentRevampViewModel != null) {
                    androidx.lifecycle.w<String> wVarJ = maaPaymentRevampViewModel.j();
                    if (wVarJ != null) {
                        wVarJ.b(strA);
                    }
                }
            }
        };
        this.A = -1L;
        this.f11673d.setTag(null);
        this.j.setTag(null);
        this.k.setTag(null);
        this.o.setTag(null);
        this.w = objArr[7] != null ? id.anteraja.maa.common.b.e.a((View) objArr[7]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.x = constraintLayout;
        constraintLayout.setTag(null);
        EditText editText = (EditText) objArr[4];
        this.y = editText;
        editText.setTag(null);
        this.r.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.A = 64L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.A != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        if (i == 0) {
            return a((androidx.lifecycle.w<String>) obj, i2);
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
        if (i != 4) {
            return false;
        }
        return e((androidx.lifecycle.w) obj, i2);
    }

    private boolean a(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.A |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.A |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.A |= 4;
        }
        return true;
    }

    private boolean d(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.A |= 8;
        }
        return true;
    }

    private boolean e(androidx.lifecycle.w<Boolean> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.A |= 16;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bf  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            Method dump skipped, instruction units count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.ji.b():void");
    }
}
