package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.SearchView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaTrackingViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class ee extends ed {
    private static final ViewDataBinding.b O = null;
    private static final SparseIntArray P;
    private final id.anteraja.maa.common.b.e Q;
    private final ConstraintLayout R;
    private final ConstraintLayout S;
    private long T;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(b.f.nP, 17);
        sparseIntArray.put(b.f.ar, 18);
        sparseIntArray.put(b.f.ec, 19);
        sparseIntArray.put(b.f.ri, 20);
        sparseIntArray.put(b.f.dd, 21);
        sparseIntArray.put(b.f.fS, 22);
        sparseIntArray.put(b.f.rl, 23);
        sparseIntArray.put(b.f.rh, 24);
        sparseIntArray.put(b.f.rg, 25);
        sparseIntArray.put(b.f.jn, 26);
        sparseIntArray.put(b.f.ue, 27);
        sparseIntArray.put(b.f.jQ, 28);
        sparseIntArray.put(b.f.up, 29);
        sparseIntArray.put(b.f.jN, 30);
        sparseIntArray.put(b.f.jy, 31);
        sparseIntArray.put(b.f.qg, 32);
        sparseIntArray.put(b.f.jz, 33);
        sparseIntArray.put(b.f.qh, 34);
        sparseIntArray.put(b.f.jS, 35);
        sparseIntArray.put(b.f.qt, 36);
        sparseIntArray.put(b.f.qk, 37);
        sparseIntArray.put(b.f.uk, 38);
        sparseIntArray.put(b.f.mr, 39);
    }

    public ee(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 40, O, P));
    }

    private ee(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 12, (AppCompatImageView) objArr[18], (ConstraintLayout) objArr[2], (ConstraintLayout) objArr[14], (ConstraintLayout) objArr[4], (ConstraintLayout) objArr[21], (ConstraintLayout) objArr[19], (ConstraintLayout) objArr[1], (SearchView) objArr[22], (ImageView) objArr[26], (ImageView) objArr[31], (ImageView) objArr[33], (ImageView) objArr[30], (ImageView) objArr[28], (ImageView) objArr[35], (RecyclerView) objArr[39], (ConstraintLayout) objArr[17], (FontTextView) objArr[5], (FontTextView) objArr[3], (FontTextView) objArr[11], (FontTextView) objArr[12], (FontTextView) objArr[32], (FontTextView) objArr[34], (FontTextView) objArr[37], (FontTextView) objArr[9], (FontTextView) objArr[6], (FontTextView) objArr[36], (FontTextView) objArr[25], (FontTextView) objArr[24], (FontTextView) objArr[20], (FontTextView) objArr[23], (FontTextView) objArr[10], (FontTextView) objArr[7], (FontTextView) objArr[8], (FontTextView) objArr[13], (View) objArr[27], (View) objArr[38], (View) objArr[29]);
        this.T = -1L;
        this.f11371d.setTag(null);
        this.e.setTag(null);
        this.f.setTag(null);
        this.i.setTag(null);
        this.Q = objArr[16] != null ? id.anteraja.maa.common.b.e.a((View) objArr[16]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.R = constraintLayout;
        constraintLayout.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArr[15];
        this.S = constraintLayout2;
        constraintLayout2.setTag(null);
        this.s.setTag(null);
        this.t.setTag(null);
        this.u.setTag(null);
        this.v.setTag(null);
        this.z.setTag(null);
        this.A.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.T = 8192L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.T != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.ed
    public void a(MaaTrackingViewModel maaTrackingViewModel) {
        this.N = maaTrackingViewModel;
        synchronized (this) {
            this.T |= 4096;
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
            default:
                return false;
        }
    }

    private boolean a(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.T |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.T |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.T |= 4;
        }
        return true;
    }

    private boolean d(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.T |= 8;
        }
        return true;
    }

    private boolean e(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.T |= 16;
        }
        return true;
    }

    private boolean f(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.T |= 32;
        }
        return true;
    }

    private boolean g(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.T |= 64;
        }
        return true;
    }

    private boolean h(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.T |= 128;
        }
        return true;
    }

    private boolean i(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.T |= 256;
        }
        return true;
    }

    private boolean j(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.T |= 512;
        }
        return true;
    }

    private boolean k(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.T |= 1024;
        }
        return true;
    }

    private boolean l(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.T |= 2048;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x013b  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            Method dump skipped, instruction units count: 585
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.ee.b():void");
    }
}
