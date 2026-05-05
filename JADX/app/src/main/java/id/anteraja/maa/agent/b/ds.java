package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaAddAddressBookViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class ds extends dr {
    private static final ViewDataBinding.b w = null;
    private static final SparseIntArray x;
    private final FontTextView A;
    private androidx.databinding.f B;
    private androidx.databinding.f C;
    private androidx.databinding.f D;
    private androidx.databinding.f E;
    private androidx.databinding.f F;
    private androidx.databinding.f G;
    private long H;
    private final id.anteraja.maa.common.b.e y;
    private final ConstraintLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(b.f.nP, 14);
        sparseIntArray.put(b.f.ar, 15);
        sparseIntArray.put(b.f.ey, 16);
        sparseIntArray.put(b.f.dM, 17);
        sparseIntArray.put(b.f.iW, 18);
        sparseIntArray.put(b.f.hZ, 19);
        sparseIntArray.put(b.f.dz, 20);
        sparseIntArray.put(b.f.aM, 21);
    }

    public ds(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 22, w, x));
    }

    private ds(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 11, (AppCompatImageView) objArr[15], (FontButton) objArr[21], (ConstraintLayout) objArr[20], (ConstraintLayout) objArr[17], (ConstraintLayout) objArr[16], (TextInputEditText) objArr[8], (TextInputEditText) objArr[10], (TextInputEditText) objArr[12], (TextInputEditText) objArr[4], (TextInputEditText) objArr[6], (Guideline) objArr[19], (ImageView) objArr[18], (TextInputLayout) objArr[7], (TextInputLayout) objArr[9], (TextInputLayout) objArr[11], (TextInputLayout) objArr[3], (TextInputLayout) objArr[5], (ConstraintLayout) objArr[14], (FontTextView) objArr[2]);
        this.B = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ds.1
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ds.this.h);
                MaaAddAddressBookViewModel maaAddAddressBookViewModel = ds.this.v;
                if (maaAddAddressBookViewModel != null) {
                    androidx.lifecycle.w<String> wVarI = maaAddAddressBookViewModel.i();
                    if (wVarI != null) {
                        wVarI.b(strA);
                    }
                }
            }
        };
        this.C = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ds.2
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ds.this.i);
                MaaAddAddressBookViewModel maaAddAddressBookViewModel = ds.this.v;
                if (maaAddAddressBookViewModel != null) {
                    androidx.lifecycle.w<String> wVarJ = maaAddAddressBookViewModel.j();
                    if (wVarJ != null) {
                        wVarJ.b(strA);
                    }
                }
            }
        };
        this.D = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ds.3
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ds.this.j);
                MaaAddAddressBookViewModel maaAddAddressBookViewModel = ds.this.v;
                if (maaAddAddressBookViewModel != null) {
                    androidx.lifecycle.w<String> wVarL = maaAddAddressBookViewModel.l();
                    if (wVarL != null) {
                        wVarL.b(strA);
                    }
                }
            }
        };
        this.E = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ds.4
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ds.this.k);
                MaaAddAddressBookViewModel maaAddAddressBookViewModel = ds.this.v;
                if (maaAddAddressBookViewModel != null) {
                    androidx.lifecycle.w<String> wVarG = maaAddAddressBookViewModel.g();
                    if (wVarG != null) {
                        wVarG.b(strA);
                    }
                }
            }
        };
        this.F = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ds.5
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ds.this.l);
                MaaAddAddressBookViewModel maaAddAddressBookViewModel = ds.this.v;
                if (maaAddAddressBookViewModel != null) {
                    androidx.lifecycle.w<String> wVarH = maaAddAddressBookViewModel.h();
                    if (wVarH != null) {
                        wVarH.b(strA);
                    }
                }
            }
        };
        this.G = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ds.6
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ds.this.u);
                MaaAddAddressBookViewModel maaAddAddressBookViewModel = ds.this.v;
                if (maaAddAddressBookViewModel != null) {
                    androidx.lifecycle.w<String> wVarM = maaAddAddressBookViewModel.m();
                    if (wVarM != null) {
                        wVarM.b(strA);
                    }
                }
            }
        };
        this.H = -1L;
        this.h.setTag(null);
        this.i.setTag(null);
        this.j.setTag(null);
        this.k.setTag(null);
        this.l.setTag(null);
        this.y = objArr[13] != null ? id.anteraja.maa.common.b.e.a((View) objArr[13]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.z = constraintLayout;
        constraintLayout.setTag(null);
        FontTextView fontTextView = (FontTextView) objArr[1];
        this.A = fontTextView;
        fontTextView.setTag(null);
        this.o.setTag(null);
        this.p.setTag(null);
        this.q.setTag(null);
        this.r.setTag(null);
        this.s.setTag(null);
        this.u.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.H = 4096L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.H != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.dr
    public void a(MaaAddAddressBookViewModel maaAddAddressBookViewModel) {
        this.v = maaAddAddressBookViewModel;
        synchronized (this) {
            this.H |= 2048;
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
            default:
                return false;
        }
    }

    private boolean a(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.H |= 1;
        }
        return true;
    }

    private boolean b(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.H |= 2;
        }
        return true;
    }

    private boolean c(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.H |= 4;
        }
        return true;
    }

    private boolean d(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.H |= 8;
        }
        return true;
    }

    private boolean e(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.H |= 16;
        }
        return true;
    }

    private boolean f(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.H |= 32;
        }
        return true;
    }

    private boolean g(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.H |= 64;
        }
        return true;
    }

    private boolean h(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.H |= 128;
        }
        return true;
    }

    private boolean i(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.H |= 256;
        }
        return true;
    }

    private boolean j(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.H |= 512;
        }
        return true;
    }

    private boolean k(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.H |= 1024;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0155  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            Method dump skipped, instruction units count: 638
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.ds.b():void");
    }
}
