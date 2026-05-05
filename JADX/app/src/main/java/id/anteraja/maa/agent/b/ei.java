package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ScrollView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.viewmodel.MaaDropoffViewAndEditViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class ei extends eh {
    private static final ViewDataBinding.b N = null;
    private static final SparseIntArray O;
    private final id.anteraja.maa.common.b.e P;
    private final ConstraintLayout Q;
    private long R;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        O = sparseIntArray;
        sparseIntArray.put(b.f.nP, 13);
        sparseIntArray.put(b.f.ar, 14);
        sparseIntArray.put(b.f.eA, 15);
        sparseIntArray.put(b.f.mO, 16);
        sparseIntArray.put(b.f.nV, 17);
        sparseIntArray.put(b.f.jd, 18);
        sparseIntArray.put(b.f.ev, 19);
        sparseIntArray.put(b.f.te, 20);
        sparseIntArray.put(b.f.oH, 21);
        sparseIntArray.put(b.f.ru, 22);
        sparseIntArray.put(b.f.oh, 23);
        sparseIntArray.put(b.f.jn, 24);
        sparseIntArray.put(b.f.sT, 25);
        sparseIntArray.put(b.f.sS, 26);
        sparseIntArray.put(b.f.su, 27);
        sparseIntArray.put(b.f.tI, 28);
        sparseIntArray.put(b.f.tf, 29);
        sparseIntArray.put(b.f.sL, 30);
        sparseIntArray.put(b.f.rp, 31);
        sparseIntArray.put(b.f.pE, 32);
        sparseIntArray.put(b.f.rQ, 33);
        sparseIntArray.put(b.f.tm, 34);
        sparseIntArray.put(b.f.ia, 35);
        sparseIntArray.put(b.f.bs, 36);
        sparseIntArray.put(b.f.aG, 37);
    }

    public ei(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 38, N, O));
    }

    private ei(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 9, (AppCompatImageView) objArr[14], (FontButton) objArr[37], (FontButton) objArr[36], (FontButton) objArr[11], (ConstraintLayout) objArr[19], (ConstraintLayout) objArr[15], (Guideline) objArr[35], (AppCompatImageView) objArr[18], (ImageView) objArr[24], (ScrollView) objArr[16], (ConstraintLayout) objArr[13], (FontTextView) objArr[17], (FontTextView) objArr[3], (FontTextView) objArr[23], (FontTextView) objArr[21], (FontTextView) objArr[1], (FontTextView) objArr[8], (FontTextView) objArr[32], (FontTextView) objArr[7], (FontTextView) objArr[31], (FontTextView) objArr[2], (FontTextView) objArr[22], (FontTextView) objArr[9], (FontTextView) objArr[33], (FontTextView) objArr[4], (FontTextView) objArr[27], (FontTextView) objArr[30], (FontTextView) objArr[6], (FontTextView) objArr[26], (FontTextView) objArr[25], (FontTextView) objArr[20], (FontTextView) objArr[29], (FontTextView) objArr[10], (FontTextView) objArr[34], (FontTextView) objArr[5], (FontTextView) objArr[28]);
        this.R = -1L;
        this.f.setTag(null);
        this.P = objArr[12] != null ? id.anteraja.maa.common.b.e.a((View) objArr[12]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.Q = constraintLayout;
        constraintLayout.setTag(null);
        this.o.setTag(null);
        this.r.setTag(null);
        this.s.setTag(null);
        this.u.setTag(null);
        this.w.setTag(null);
        this.y.setTag(null);
        this.A.setTag(null);
        this.D.setTag(null);
        this.I.setTag(null);
        this.K.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.R = 1024L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.R != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.eh
    public void a(MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel) {
        this.M = maaDropoffViewAndEditViewModel;
        synchronized (this) {
            this.R |= 512;
        }
        a(id.anteraja.maa.agent.a.f11178b);
        super.e();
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
            this.R |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.R |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.R |= 4;
        }
        return true;
    }

    private boolean d(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.R |= 8;
        }
        return true;
    }

    private boolean e(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.R |= 16;
        }
        return true;
    }

    private boolean f(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.R |= 32;
        }
        return true;
    }

    private boolean g(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.R |= 64;
        }
        return true;
    }

    private boolean h(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.R |= 128;
        }
        return true;
    }

    private boolean i(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.R |= 256;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0138  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            Method dump skipped, instruction units count: 487
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.ei.b():void");
    }
}
