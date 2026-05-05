package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ScrollView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class eg extends ef {
    private static final ViewDataBinding.b S = null;
    private static final SparseIntArray T;
    private final id.anteraja.maa.common.b.e U;
    private final ConstraintLayout V;
    private long W;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        T = sparseIntArray;
        sparseIntArray.put(b.f.nP, 12);
        sparseIntArray.put(b.f.ar, 13);
        sparseIntArray.put(b.f.eA, 14);
        sparseIntArray.put(b.f.px, 15);
        sparseIntArray.put(b.f.kw, 16);
        sparseIntArray.put(b.f.mO, 17);
        sparseIntArray.put(b.f.ev, 18);
        sparseIntArray.put(b.f.te, 19);
        sparseIntArray.put(b.f.oH, 20);
        sparseIntArray.put(b.f.ky, 21);
        sparseIntArray.put(b.f.ru, 22);
        sparseIntArray.put(b.f.oh, 23);
        sparseIntArray.put(b.f.sT, 24);
        sparseIntArray.put(b.f.sS, 25);
        sparseIntArray.put(b.f.kz, 26);
        sparseIntArray.put(b.f.su, 27);
        sparseIntArray.put(b.f.tI, 28);
        sparseIntArray.put(b.f.kA, 29);
        sparseIntArray.put(b.f.ew, 30);
        sparseIntArray.put(b.f.tf, 31);
        sparseIntArray.put(b.f.sL, 32);
        sparseIntArray.put(b.f.rp, 33);
        sparseIntArray.put(b.f.pE, 34);
        sparseIntArray.put(b.f.rQ, 35);
        sparseIntArray.put(b.f.kB, 36);
        sparseIntArray.put(b.f.kC, 37);
        sparseIntArray.put(b.f.tm, 38);
        sparseIntArray.put(b.f.ia, 39);
        sparseIntArray.put(b.f.bs, 40);
        sparseIntArray.put(b.f.aG, 41);
        sparseIntArray.put(b.f.bD, 42);
    }

    public eg(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 43, S, T));
    }

    private eg(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 9, (AppCompatImageView) objArr[13], (FontButton) objArr[41], (FontButton) objArr[40], (FontButton) objArr[42], (ConstraintLayout) objArr[18], (ConstraintLayout) objArr[30], (ConstraintLayout) objArr[14], (Guideline) objArr[39], (View) objArr[16], (View) objArr[21], (View) objArr[26], (View) objArr[29], (View) objArr[36], (View) objArr[37], (ScrollView) objArr[17], (ConstraintLayout) objArr[12], (FontTextView) objArr[3], (FontTextView) objArr[23], (FontTextView) objArr[20], (FontTextView) objArr[1], (FontTextView) objArr[15], (FontTextView) objArr[8], (FontTextView) objArr[34], (FontTextView) objArr[7], (FontTextView) objArr[33], (FontTextView) objArr[2], (FontTextView) objArr[22], (FontTextView) objArr[9], (FontTextView) objArr[35], (FontTextView) objArr[4], (FontTextView) objArr[27], (FontTextView) objArr[32], (FontTextView) objArr[6], (FontTextView) objArr[25], (FontTextView) objArr[24], (FontTextView) objArr[19], (FontTextView) objArr[31], (FontTextView) objArr[10], (FontTextView) objArr[38], (FontTextView) objArr[5], (FontTextView) objArr[28]);
        this.W = -1L;
        this.U = objArr[11] != null ? id.anteraja.maa.common.b.e.a((View) objArr[11]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.V = constraintLayout;
        constraintLayout.setTag(null);
        this.s.setTag(null);
        this.v.setTag(null);
        this.x.setTag(null);
        this.z.setTag(null);
        this.B.setTag(null);
        this.D.setTag(null);
        this.F.setTag(null);
        this.I.setTag(null);
        this.N.setTag(null);
        this.P.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.W = 1024L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.W != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        switch (i) {
            case 0:
                return a((androidx.lifecycle.w<MaaTask>) obj, i2);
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
            default:
                return false;
        }
    }

    private boolean a(androidx.lifecycle.w<MaaTask> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.W |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.W |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.W |= 4;
        }
        return true;
    }

    private boolean d(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.W |= 8;
        }
        return true;
    }

    private boolean e(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.W |= 16;
        }
        return true;
    }

    private boolean f(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.W |= 32;
        }
        return true;
    }

    private boolean g(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.W |= 64;
        }
        return true;
    }

    private boolean h(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.W |= 128;
        }
        return true;
    }

    private boolean i(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.W |= 256;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x013a  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            Method dump skipped, instruction units count: 464
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.eg.b():void");
    }
}
