package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ScrollView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.MaaDropoffItem;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.viewmodel.MaaDropoffViewAndEditViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class ii extends ih {
    private static final ViewDataBinding.b W = null;
    private static final SparseIntArray X;
    private final ConstraintLayout Y;
    private final ScrollView Z;
    private androidx.databinding.f aa;
    private androidx.databinding.f ab;
    private androidx.databinding.f ac;
    private androidx.databinding.f ad;
    private androidx.databinding.f ae;
    private androidx.databinding.f af;
    private long ag;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        X = sparseIntArray;
        sparseIntArray.put(b.f.en, 25);
        sparseIntArray.put(b.f.oh, 26);
        sparseIntArray.put(b.f.jn, 27);
        sparseIntArray.put(b.f.ia, 28);
        sparseIntArray.put(b.f.ib, 29);
        sparseIntArray.put(b.f.ie, 30);
        sparseIntArray.put(b.f.pX, 31);
        sparseIntArray.put(b.f.pY, 32);
        sparseIntArray.put(b.f.qq, 33);
        sparseIntArray.put(b.f.qm, 34);
        sparseIntArray.put(b.f.pW, 35);
        sparseIntArray.put(b.f.qf, 36);
        sparseIntArray.put(b.f.pZ, 37);
        sparseIntArray.put(b.f.qd, 38);
        sparseIntArray.put(b.f.nn, 39);
        sparseIntArray.put(b.f.fI, 40);
        sparseIntArray.put(b.f.qc, 41);
        sparseIntArray.put(b.f.jp, 42);
        sparseIntArray.put(b.f.qx, 43);
        sparseIntArray.put(b.f.nB, 44);
        sparseIntArray.put(b.f.qw, 45);
        sparseIntArray.put(b.f.nA, 46);
    }

    public ii(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 47, W, X));
    }

    private ii(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 17, (ConstraintLayout) objArr[1], (ConstraintLayout) objArr[25], (TextInputEditText) objArr[22], (TextInputEditText) objArr[18], (TextInputEditText) objArr[40], (TextInputEditText) objArr[14], (TextInputEditText) objArr[24], (TextInputEditText) objArr[23], (TextInputEditText) objArr[20], (Guideline) objArr[28], (Guideline) objArr[29], (Guideline) objArr[30], (ImageView) objArr[27], (AppCompatImageView) objArr[42], (TextInputLayout) objArr[21], (TextInputLayout) objArr[17], (TextInputLayout) objArr[39], (TextInputLayout) objArr[13], (TextInputLayout) objArr[46], (TextInputLayout) objArr[44], (TextInputLayout) objArr[19], (FontTextView) objArr[11], (FontTextView) objArr[7], (FontTextView) objArr[26], (FontTextView) objArr[8], (FontTextView) objArr[15], (FontTextView) objArr[16], (FontTextView) objArr[12], (FontTextView) objArr[35], (FontTextView) objArr[31], (FontTextView) objArr[32], (FontTextView) objArr[37], (FontTextView) objArr[41], (FontTextView) objArr[38], (FontTextView) objArr[36], (FontTextView) objArr[34], (FontTextView) objArr[33], (FontTextView) objArr[45], (FontTextView) objArr[43], (FontTextView) objArr[10], (FontTextView) objArr[9], (FontTextView) objArr[2], (FontTextView) objArr[3], (FontTextView) objArr[4], (FontTextView) objArr[5]);
        this.aa = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ii.1
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ii.this.e);
                MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = ii.this.V;
                if (maaDropoffViewAndEditViewModel != null) {
                    androidx.lifecycle.w<String> wVarH = maaDropoffViewAndEditViewModel.H();
                    if (wVarH != null) {
                        wVarH.b(strA);
                    }
                }
            }
        };
        this.ab = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ii.2
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ii.this.f);
                MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = ii.this.V;
                if (maaDropoffViewAndEditViewModel != null) {
                    androidx.lifecycle.w<String> wVarI = maaDropoffViewAndEditViewModel.I();
                    if (wVarI != null) {
                        wVarI.b(strA);
                    }
                }
            }
        };
        this.ac = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ii.3
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ii.this.h);
                MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = ii.this.V;
                if (maaDropoffViewAndEditViewModel != null) {
                    androidx.lifecycle.w<String> wVarD = maaDropoffViewAndEditViewModel.D();
                    if (wVarD != null) {
                        wVarD.b(strA);
                    }
                }
            }
        };
        this.ad = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ii.4
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ii.this.i);
                MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = ii.this.V;
                if (maaDropoffViewAndEditViewModel != null) {
                    androidx.lifecycle.w<String> wVarP = maaDropoffViewAndEditViewModel.P();
                    if (wVarP != null) {
                        wVarP.b(strA);
                    }
                }
            }
        };
        this.ae = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ii.5
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ii.this.j);
                MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = ii.this.V;
                if (maaDropoffViewAndEditViewModel != null) {
                    androidx.lifecycle.w<String> wVarO = maaDropoffViewAndEditViewModel.O();
                    if (wVarO != null) {
                        wVarO.b(strA);
                    }
                }
            }
        };
        this.af = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ii.6
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ii.this.k);
                MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = ii.this.V;
                if (maaDropoffViewAndEditViewModel != null) {
                    androidx.lifecycle.w<String> wVarG = maaDropoffViewAndEditViewModel.G();
                    if (wVarG != null) {
                        wVarG.b(strA);
                    }
                }
            }
        };
        this.ag = -1L;
        this.f11606c.setTag(null);
        this.e.setTag(null);
        this.f.setTag(null);
        this.h.setTag(null);
        this.i.setTag(null);
        this.j.setTag(null);
        this.k.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.Y = constraintLayout;
        constraintLayout.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[6];
        this.Z = scrollView;
        scrollView.setTag(null);
        this.q.setTag(null);
        this.r.setTag(null);
        this.t.setTag(null);
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        this.A.setTag(null);
        this.B.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.P.setTag(null);
        this.Q.setTag(null);
        this.R.setTag(null);
        this.S.setTag(null);
        this.T.setTag(null);
        this.U.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.ag = 262144L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.ag != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.ih
    public void a(MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel) {
        this.V = maaDropoffViewAndEditViewModel;
        synchronized (this) {
            this.ag |= 131072;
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
                return b((androidx.lifecycle.w<Integer>) obj, i2);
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
            case 12:
                return m((androidx.lifecycle.w) obj, i2);
            case 13:
                return n((androidx.lifecycle.w) obj, i2);
            case 14:
                return o((androidx.lifecycle.w) obj, i2);
            case 15:
                return p((androidx.lifecycle.w) obj, i2);
            case 16:
                return q((androidx.lifecycle.w) obj, i2);
            default:
                return false;
        }
    }

    private boolean a(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ag |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ag |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ag |= 4;
        }
        return true;
    }

    private boolean d(androidx.lifecycle.w<MaaDropoffItem> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ag |= 8;
        }
        return true;
    }

    private boolean e(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ag |= 16;
        }
        return true;
    }

    private boolean f(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ag |= 32;
        }
        return true;
    }

    private boolean g(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ag |= 64;
        }
        return true;
    }

    private boolean h(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ag |= 128;
        }
        return true;
    }

    private boolean i(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ag |= 256;
        }
        return true;
    }

    private boolean j(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ag |= 512;
        }
        return true;
    }

    private boolean k(androidx.lifecycle.w<MaaTask> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ag |= 1024;
        }
        return true;
    }

    private boolean l(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ag |= 2048;
        }
        return true;
    }

    private boolean m(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ag |= 4096;
        }
        return true;
    }

    private boolean n(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ag |= 8192;
        }
        return true;
    }

    private boolean o(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ag |= 16384;
        }
        return true;
    }

    private boolean p(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ag |= 32768;
        }
        return true;
    }

    private boolean q(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.ag |= 65536;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0160  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            Method dump skipped, instruction units count: 1153
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.ii.b():void");
    }
}
