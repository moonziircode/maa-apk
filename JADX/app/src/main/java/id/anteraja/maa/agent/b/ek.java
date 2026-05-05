package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaTutupTokoFormViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class ek extends ej {
    private static final ViewDataBinding.b v = null;
    private static final SparseIntArray w;
    private androidx.databinding.f A;
    private androidx.databinding.f B;
    private long C;
    private final id.anteraja.maa.common.b.e x;
    private final ConstraintLayout y;
    private androidx.databinding.f z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        w = sparseIntArray;
        sparseIntArray.put(b.f.nP, 6);
        sparseIntArray.put(b.f.ar, 7);
        sparseIntArray.put(b.f.en, 8);
        sparseIntArray.put(b.f.ia, 9);
        sparseIntArray.put(b.f.ib, 10);
        sparseIntArray.put(b.f.ie, 11);
        sparseIntArray.put(b.f.oH, 12);
        sparseIntArray.put(b.f.po, 13);
        sparseIntArray.put(b.f.ny, 14);
        sparseIntArray.put(b.f.sC, 15);
        sparseIntArray.put(b.f.ng, 16);
        sparseIntArray.put(b.f.qu, 17);
        sparseIntArray.put(b.f.qp, 18);
        sparseIntArray.put(b.f.bP, 19);
    }

    public ek(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 20, v, w));
    }

    private ek(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 4, (AppCompatImageView) objArr[7], (FontButton) objArr[19], (ConstraintLayout) objArr[8], (TextInputEditText) objArr[2], (TextInputEditText) objArr[4], (Guideline) objArr[9], (Guideline) objArr[10], (Guideline) objArr[11], (TextInputEditText) objArr[1], (TextInputLayout) objArr[3], (TextInputLayout) objArr[16], (TextInputLayout) objArr[14], (ConstraintLayout) objArr[6], (FontTextView) objArr[12], (FontTextView) objArr[13], (FontTextView) objArr[18], (FontTextView) objArr[17], (FontTextView) objArr[15]);
        this.z = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ek.1
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ek.this.f);
                MaaTutupTokoFormViewModel maaTutupTokoFormViewModel = ek.this.u;
                if (maaTutupTokoFormViewModel != null) {
                    androidx.lifecycle.w<String> wVarF = maaTutupTokoFormViewModel.f();
                    if (wVarF != null) {
                        wVarF.b(strA);
                    }
                }
            }
        };
        this.A = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ek.2
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ek.this.g);
                MaaTutupTokoFormViewModel maaTutupTokoFormViewModel = ek.this.u;
                if (maaTutupTokoFormViewModel != null) {
                    androidx.lifecycle.w<String> wVarC = maaTutupTokoFormViewModel.c();
                    if (wVarC != null) {
                        wVarC.b(strA);
                    }
                }
            }
        };
        this.B = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ek.3
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ek.this.k);
                MaaTutupTokoFormViewModel maaTutupTokoFormViewModel = ek.this.u;
                if (maaTutupTokoFormViewModel != null) {
                    androidx.lifecycle.w<String> wVarE = maaTutupTokoFormViewModel.e();
                    if (wVarE != null) {
                        wVarE.b(strA);
                    }
                }
            }
        };
        this.C = -1L;
        this.f.setTag(null);
        this.g.setTag(null);
        this.x = objArr[5] != null ? id.anteraja.maa.common.b.e.a((View) objArr[5]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.y = constraintLayout;
        constraintLayout.setTag(null);
        this.k.setTag(null);
        this.l.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.C = 32L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.C != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.ej
    public void a(MaaTutupTokoFormViewModel maaTutupTokoFormViewModel) {
        this.u = maaTutupTokoFormViewModel;
        synchronized (this) {
            this.C |= 16;
        }
        a(id.anteraja.maa.agent.a.f11178b);
        super.e();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        if (i == 0) {
            return a((androidx.lifecycle.w<String>) obj, i2);
        }
        if (i == 1) {
            return b((androidx.lifecycle.w<String>) obj, i2);
        }
        if (i == 2) {
            return c((androidx.lifecycle.w) obj, i2);
        }
        if (i != 3) {
            return false;
        }
        return d((androidx.lifecycle.w) obj, i2);
    }

    private boolean a(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.C |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.C |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.C |= 4;
        }
        return true;
    }

    private boolean d(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.C |= 8;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0093  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            Method dump skipped, instruction units count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.ek.b():void");
    }
}
