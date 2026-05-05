package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.MaaDropoffItem;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.model.SenderRecipient;
import id.anteraja.maa.agent.viewmodel.MaaDropoffViewAndEditViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class az extends ay {
    private static final ViewDataBinding.b Q = null;
    private static final SparseIntArray R;
    private final id.anteraja.maa.common.b.e S;
    private final ConstraintLayout T;
    private long U;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        R = sparseIntArray;
        sparseIntArray.put(b.f.nP, 19);
        sparseIntArray.put(b.f.ar, 20);
        sparseIntArray.put(b.f.en, 21);
        sparseIntArray.put(b.f.ia, 22);
        sparseIntArray.put(b.f.pX, 23);
        sparseIntArray.put(b.f.qq, 24);
        sparseIntArray.put(b.f.qm, 25);
        sparseIntArray.put(b.f.pW, 26);
        sparseIntArray.put(b.f.qf, 27);
        sparseIntArray.put(b.f.qv, 28);
        sparseIntArray.put(b.f.pZ, 29);
        sparseIntArray.put(b.f.qc, 30);
        sparseIntArray.put(b.f.qd, 31);
        sparseIntArray.put(b.f.qi, 32);
        sparseIntArray.put(b.f.qI, 33);
        sparseIntArray.put(b.f.qj, 34);
        sparseIntArray.put(b.f.uf, 35);
        sparseIntArray.put(b.f.dz, 36);
        sparseIntArray.put(b.f.ij, 37);
        sparseIntArray.put(b.f.qn, 38);
        sparseIntArray.put(b.f.bs, 39);
        sparseIntArray.put(b.f.aM, 40);
    }

    public az(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 41, Q, R));
    }

    private az(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 13, (AppCompatImageView) objArr[20], (FontButton) objArr[40], (FontButton) objArr[39], (ConstraintLayout) objArr[36], (ConstraintLayout) objArr[21], (Guideline) objArr[22], (Guideline) objArr[37], (ConstraintLayout) objArr[19], (FontTextView) objArr[4], (FontTextView) objArr[1], (FontTextView) objArr[7], (FontTextView) objArr[8], (FontTextView) objArr[9], (FontTextView) objArr[13], (FontTextView) objArr[5], (FontTextView) objArr[11], (FontTextView) objArr[26], (FontTextView) objArr[23], (FontTextView) objArr[29], (FontTextView) objArr[30], (FontTextView) objArr[31], (FontTextView) objArr[12], (FontTextView) objArr[27], (FontTextView) objArr[10], (FontTextView) objArr[32], (FontTextView) objArr[34], (FontTextView) objArr[14], (FontTextView) objArr[25], (FontTextView) objArr[38], (FontTextView) objArr[24], (FontTextView) objArr[28], (FontTextView) objArr[33], (FontTextView) objArr[16], (FontTextView) objArr[15], (FontTextView) objArr[3], (FontTextView) objArr[17], (FontTextView) objArr[2], (FontTextView) objArr[6], (View) objArr[35]);
        this.U = -1L;
        this.S = objArr[18] != null ? id.anteraja.maa.common.b.e.a((View) objArr[18]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.T = constraintLayout;
        constraintLayout.setTag(null);
        this.k.setTag(null);
        this.l.setTag(null);
        this.m.setTag(null);
        this.n.setTag(null);
        this.o.setTag(null);
        this.p.setTag(null);
        this.q.setTag(null);
        this.r.setTag(null);
        this.x.setTag(null);
        this.z.setTag(null);
        this.C.setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        this.K.setTag(null);
        this.L.setTag(null);
        this.M.setTag(null);
        this.N.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.U = 16384L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.U != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.ay
    public void a(MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel) {
        this.P = maaDropoffViewAndEditViewModel;
        synchronized (this) {
            this.U |= 8192;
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
            case 9:
                return j((androidx.lifecycle.w) obj, i2);
            case 10:
                return k((androidx.lifecycle.w) obj, i2);
            case 11:
                return l((androidx.lifecycle.w) obj, i2);
            case 12:
                return m((androidx.lifecycle.w) obj, i2);
            default:
                return false;
        }
    }

    private boolean a(androidx.lifecycle.w<MaaTask> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.U |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.U |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<SenderRecipient> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.U |= 4;
        }
        return true;
    }

    private boolean d(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.U |= 8;
        }
        return true;
    }

    private boolean e(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.U |= 16;
        }
        return true;
    }

    private boolean f(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.U |= 32;
        }
        return true;
    }

    private boolean g(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.U |= 64;
        }
        return true;
    }

    private boolean h(androidx.lifecycle.w<MaaDropoffItem> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.U |= 128;
        }
        return true;
    }

    private boolean i(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.U |= 256;
        }
        return true;
    }

    private boolean j(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.U |= 512;
        }
        return true;
    }

    private boolean k(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.U |= 1024;
        }
        return true;
    }

    private boolean l(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.U |= 2048;
        }
        return true;
    }

    private boolean m(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.U |= 4096;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x010e  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            Method dump skipped, instruction units count: 790
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.az.b():void");
    }
}
