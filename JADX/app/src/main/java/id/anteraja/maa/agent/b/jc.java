package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class jc extends jb {
    private static final ViewDataBinding.b C = null;
    private static final SparseIntArray D;
    private final id.anteraja.maa.common.b.e E;
    private final ConstraintLayout F;
    private long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(b.f.nP, 7);
        sparseIntArray.put(b.f.ar, 8);
        sparseIntArray.put(b.f.de, 9);
        sparseIntArray.put(b.f.ia, 10);
        sparseIntArray.put(b.f.f11203id, 11);
        sparseIntArray.put(b.f.ig, 12);
        sparseIntArray.put(b.f.dL, 13);
        sparseIntArray.put(b.f.fQ, 14);
        sparseIntArray.put(b.f.lu, 15);
        sparseIntArray.put(b.f.aO, 16);
        sparseIntArray.put(b.f.bq, 17);
        sparseIntArray.put(b.f.kn, 18);
        sparseIntArray.put(b.f.mb, 19);
        sparseIntArray.put(b.f.eJ, 20);
        sparseIntArray.put(b.f.ko, 21);
        sparseIntArray.put(b.f.dW, 22);
        sparseIntArray.put(b.f.on, 23);
        sparseIntArray.put(b.f.dz, 24);
        sparseIntArray.put(b.f.kq, 25);
        sparseIntArray.put(b.f.bv, 26);
    }

    public jc(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 27, C, D));
    }

    private jc(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 6, (AppCompatImageView) objArr[8], (Button) objArr[1], (FontButton) objArr[16], (LinearLayout) objArr[17], (FontEditText) objArr[26], (ConstraintLayout) objArr[9], (ConstraintLayout) objArr[24], (ConstraintLayout) objArr[13], (ConstraintLayout) objArr[22], (ConstraintLayout) objArr[20], (FrameLayout) objArr[14], (FontTextView) objArr[5], (Guideline) objArr[10], (Guideline) objArr[11], (Guideline) objArr[12], (FontTextView) objArr[18], (FontTextView) objArr[21], (FontTextView) objArr[25], (EditText) objArr[15], (RecyclerView) objArr[19], (ConstraintLayout) objArr[7], (FontTextView) objArr[23], (FontTextView) objArr[3], (FontTextView) objArr[4], (FontTextView) objArr[2]);
        this.G = -1L;
        this.f11667d.setTag(null);
        this.n.setTag(null);
        this.E = objArr[6] != null ? id.anteraja.maa.common.b.e.a((View) objArr[6]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.F = constraintLayout;
        constraintLayout.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        this.A.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.G = 128L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.G != 0;
        }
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

    private boolean a(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.G |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.G |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.G |= 4;
        }
        return true;
    }

    private boolean d(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.G |= 8;
        }
        return true;
    }

    private boolean e(androidx.lifecycle.w<Integer> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.G |= 16;
        }
        return true;
    }

    private boolean f(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.G |= 32;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00dc  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            Method dump skipped, instruction units count: 303
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.jc.b():void");
    }
}
