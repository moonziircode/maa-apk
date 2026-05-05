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
import id.anteraja.maa.agent.model.MaaDropoffItem;
import id.anteraja.maa.agent.model.response.TaskBulkyDetail;
import id.anteraja.maa.agent.viewmodel.ClaimBulkyViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class gm extends gl {
    private static final ViewDataBinding.b P = null;
    private static final SparseIntArray Q;
    private final ConstraintLayout R;
    private androidx.databinding.f S;
    private androidx.databinding.f T;
    private androidx.databinding.f U;
    private androidx.databinding.f V;
    private androidx.databinding.f W;
    private androidx.databinding.f X;
    private long Y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(b.f.en, 19);
        sparseIntArray.put(b.f.ia, 20);
        sparseIntArray.put(b.f.ib, 21);
        sparseIntArray.put(b.f.ie, 22);
        sparseIntArray.put(b.f.pX, 23);
        sparseIntArray.put(b.f.pY, 24);
        sparseIntArray.put(b.f.qq, 25);
        sparseIntArray.put(b.f.qm, 26);
        sparseIntArray.put(b.f.pW, 27);
        sparseIntArray.put(b.f.qf, 28);
        sparseIntArray.put(b.f.pZ, 29);
        sparseIntArray.put(b.f.qd, 30);
        sparseIntArray.put(b.f.nn, 31);
        sparseIntArray.put(b.f.fI, 32);
        sparseIntArray.put(b.f.qc, 33);
        sparseIntArray.put(b.f.jp, 34);
        sparseIntArray.put(b.f.qx, 35);
        sparseIntArray.put(b.f.nB, 36);
        sparseIntArray.put(b.f.qw, 37);
        sparseIntArray.put(b.f.nA, 38);
    }

    public gm(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 39, P, Q));
    }

    private gm(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 12, (ConstraintLayout) objArr[19], (TextInputEditText) objArr[16], (TextInputEditText) objArr[12], (TextInputEditText) objArr[32], (TextInputEditText) objArr[8], (TextInputEditText) objArr[18], (TextInputEditText) objArr[17], (TextInputEditText) objArr[14], (Guideline) objArr[20], (Guideline) objArr[21], (Guideline) objArr[22], (AppCompatImageView) objArr[34], (TextInputLayout) objArr[15], (TextInputLayout) objArr[11], (TextInputLayout) objArr[31], (TextInputLayout) objArr[7], (TextInputLayout) objArr[38], (TextInputLayout) objArr[36], (TextInputLayout) objArr[13], (FontTextView) objArr[5], (FontTextView) objArr[1], (FontTextView) objArr[2], (FontTextView) objArr[9], (FontTextView) objArr[10], (FontTextView) objArr[6], (FontTextView) objArr[27], (FontTextView) objArr[23], (FontTextView) objArr[24], (FontTextView) objArr[29], (FontTextView) objArr[33], (FontTextView) objArr[30], (FontTextView) objArr[28], (FontTextView) objArr[26], (FontTextView) objArr[25], (FontTextView) objArr[37], (FontTextView) objArr[35], (FontTextView) objArr[4], (FontTextView) objArr[3]);
        this.S = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.gm.1
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(gm.this.f11477d);
                ClaimBulkyViewModel claimBulkyViewModel = gm.this.O;
                if (claimBulkyViewModel != null) {
                    androidx.lifecycle.w<String> wVarG = claimBulkyViewModel.g();
                    if (wVarG != null) {
                        wVarG.b(strA);
                    }
                }
            }
        };
        this.T = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.gm.2
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(gm.this.e);
                ClaimBulkyViewModel claimBulkyViewModel = gm.this.O;
                if (claimBulkyViewModel != null) {
                    androidx.lifecycle.w<String> wVarE = claimBulkyViewModel.e();
                    if (wVarE != null) {
                        wVarE.b(strA);
                    }
                }
            }
        };
        this.U = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.gm.3
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(gm.this.g);
                ClaimBulkyViewModel claimBulkyViewModel = gm.this.O;
                if (claimBulkyViewModel != null) {
                    androidx.lifecycle.w<String> wVarC = claimBulkyViewModel.c();
                    if (wVarC != null) {
                        wVarC.b(strA);
                    }
                }
            }
        };
        this.V = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.gm.4
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(gm.this.h);
                ClaimBulkyViewModel claimBulkyViewModel = gm.this.O;
                if (claimBulkyViewModel != null) {
                    androidx.lifecycle.w<String> wVarI = claimBulkyViewModel.i();
                    if (wVarI != null) {
                        wVarI.b(strA);
                    }
                }
            }
        };
        this.W = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.gm.5
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(gm.this.i);
                ClaimBulkyViewModel claimBulkyViewModel = gm.this.O;
                if (claimBulkyViewModel != null) {
                    androidx.lifecycle.w<String> wVarH = claimBulkyViewModel.h();
                    if (wVarH != null) {
                        wVarH.b(strA);
                    }
                }
            }
        };
        this.X = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.gm.6
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(gm.this.j);
                ClaimBulkyViewModel claimBulkyViewModel = gm.this.O;
                if (claimBulkyViewModel != null) {
                    androidx.lifecycle.w<String> wVarF = claimBulkyViewModel.f();
                    if (wVarF != null) {
                        wVarF.b(strA);
                    }
                }
            }
        };
        this.Y = -1L;
        this.f11477d.setTag(null);
        this.e.setTag(null);
        this.g.setTag(null);
        this.h.setTag(null);
        this.i.setTag(null);
        this.j.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.R = constraintLayout;
        constraintLayout.setTag(null);
        this.o.setTag(null);
        this.p.setTag(null);
        this.r.setTag(null);
        this.u.setTag(null);
        this.v.setTag(null);
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        this.A.setTag(null);
        this.M.setTag(null);
        this.N.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.Y = 8192L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.Y != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.gl
    public void a(ClaimBulkyViewModel claimBulkyViewModel) {
        this.O = claimBulkyViewModel;
        synchronized (this) {
            this.Y |= 4096;
        }
        a(id.anteraja.maa.agent.a.f11178b);
        super.e();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        switch (i) {
            case 0:
                return a((androidx.lifecycle.w<String>) obj, i2);
            case 1:
                return b((androidx.lifecycle.w<String>) obj, i2);
            case 2:
                return c((androidx.lifecycle.w) obj, i2);
            case 3:
                return d((androidx.lifecycle.w) obj, i2);
            case 4:
                return e((androidx.lifecycle.w) obj, i2);
            case 5:
                return f((androidx.lifecycle.w) obj, i2);
            case 6:
                return g((androidx.lifecycle.w) obj, i2);
            case 7:
                return h((androidx.lifecycle.w) obj, i2);
            case 8:
                return i((androidx.lifecycle.w) obj, i2);
            case 9:
                return j((androidx.lifecycle.w) obj, i2);
            case 10:
                return k((androidx.lifecycle.w) obj, i2);
            case 11:
                return l((androidx.lifecycle.w) obj, i2);
            default:
                return false;
        }
    }

    private boolean a(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.Y |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.Y |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.Y |= 4;
        }
        return true;
    }

    private boolean d(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.Y |= 8;
        }
        return true;
    }

    private boolean e(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.Y |= 16;
        }
        return true;
    }

    private boolean f(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.Y |= 32;
        }
        return true;
    }

    private boolean g(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.Y |= 64;
        }
        return true;
    }

    private boolean h(androidx.lifecycle.w<MaaDropoffItem> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.Y |= 128;
        }
        return true;
    }

    private boolean i(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.Y |= 256;
        }
        return true;
    }

    private boolean j(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.Y |= 512;
        }
        return true;
    }

    private boolean k(androidx.lifecycle.w<TaskBulkyDetail> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.Y |= 1024;
        }
        return true;
    }

    private boolean l(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.Y |= 2048;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0169  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            Method dump skipped, instruction units count: 880
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.gm.b():void");
    }
}
