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
public class ad extends ac {
    private static final ViewDataBinding.b w = null;
    private static final SparseIntArray x;
    private androidx.databinding.f A;
    private androidx.databinding.f B;
    private androidx.databinding.f C;
    private androidx.databinding.f D;
    private androidx.databinding.f E;
    private androidx.databinding.f F;
    private long G;
    private final id.anteraja.maa.common.b.e y;
    private final ConstraintLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(b.f.nP, 13);
        sparseIntArray.put(b.f.ar, 14);
        sparseIntArray.put(b.f.ey, 15);
        sparseIntArray.put(b.f.dM, 16);
        sparseIntArray.put(b.f.iW, 17);
        sparseIntArray.put(b.f.hZ, 18);
        sparseIntArray.put(b.f.dz, 19);
        sparseIntArray.put(b.f.aM, 20);
    }

    public ad(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 21, w, x));
    }

    private ad(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 11, (AppCompatImageView) objArr[14], (FontButton) objArr[20], (ConstraintLayout) objArr[19], (ConstraintLayout) objArr[16], (ConstraintLayout) objArr[15], (TextInputEditText) objArr[7], (TextInputEditText) objArr[9], (TextInputEditText) objArr[11], (TextInputEditText) objArr[3], (TextInputEditText) objArr[5], (Guideline) objArr[18], (ImageView) objArr[17], (TextInputLayout) objArr[6], (TextInputLayout) objArr[8], (TextInputLayout) objArr[10], (TextInputLayout) objArr[2], (TextInputLayout) objArr[4], (ConstraintLayout) objArr[13], (FontTextView) objArr[1]);
        this.A = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ad.1
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ad.this.h);
                MaaAddAddressBookViewModel maaAddAddressBookViewModel = ad.this.v;
                if (maaAddAddressBookViewModel != null) {
                    androidx.lifecycle.w<String> wVarS = maaAddAddressBookViewModel.s();
                    if (wVarS != null) {
                        wVarS.b(strA);
                    }
                }
            }
        };
        this.B = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ad.2
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ad.this.i);
                MaaAddAddressBookViewModel maaAddAddressBookViewModel = ad.this.v;
                if (maaAddAddressBookViewModel != null) {
                    androidx.lifecycle.w<String> wVarT = maaAddAddressBookViewModel.t();
                    if (wVarT != null) {
                        wVarT.b(strA);
                    }
                }
            }
        };
        this.C = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ad.3
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ad.this.j);
                MaaAddAddressBookViewModel maaAddAddressBookViewModel = ad.this.v;
                if (maaAddAddressBookViewModel != null) {
                    androidx.lifecycle.w<String> wVarV = maaAddAddressBookViewModel.v();
                    if (wVarV != null) {
                        wVarV.b(strA);
                    }
                }
            }
        };
        this.D = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ad.4
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ad.this.k);
                MaaAddAddressBookViewModel maaAddAddressBookViewModel = ad.this.v;
                if (maaAddAddressBookViewModel != null) {
                    androidx.lifecycle.w<String> wVarQ = maaAddAddressBookViewModel.q();
                    if (wVarQ != null) {
                        wVarQ.b(strA);
                    }
                }
            }
        };
        this.E = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ad.5
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ad.this.l);
                MaaAddAddressBookViewModel maaAddAddressBookViewModel = ad.this.v;
                if (maaAddAddressBookViewModel != null) {
                    androidx.lifecycle.w<String> wVarR = maaAddAddressBookViewModel.r();
                    if (wVarR != null) {
                        wVarR.b(strA);
                    }
                }
            }
        };
        this.F = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.ad.6
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(ad.this.u);
                MaaAddAddressBookViewModel maaAddAddressBookViewModel = ad.this.v;
                if (maaAddAddressBookViewModel != null) {
                    androidx.lifecycle.w<String> wVarW = maaAddAddressBookViewModel.w();
                    if (wVarW != null) {
                        wVarW.b(strA);
                    }
                }
            }
        };
        this.G = -1L;
        this.h.setTag(null);
        this.i.setTag(null);
        this.j.setTag(null);
        this.k.setTag(null);
        this.l.setTag(null);
        this.y = objArr[12] != null ? id.anteraja.maa.common.b.e.a((View) objArr[12]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.z = constraintLayout;
        constraintLayout.setTag(null);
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
            this.G = 4096L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.G != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.ac
    public void a(MaaAddAddressBookViewModel maaAddAddressBookViewModel) {
        this.v = maaAddAddressBookViewModel;
        synchronized (this) {
            this.G |= 2048;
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

    private boolean d(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.G |= 8;
        }
        return true;
    }

    private boolean e(androidx.lifecycle.w<String> wVar, int i) {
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

    private boolean g(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.G |= 64;
        }
        return true;
    }

    private boolean h(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.G |= 128;
        }
        return true;
    }

    private boolean i(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.G |= 256;
        }
        return true;
    }

    private boolean j(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.G |= 512;
        }
        return true;
    }

    private boolean k(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.G |= 1024;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0178  */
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
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0157  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            Method dump skipped, instruction units count: 599
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.ad.b():void");
    }
}
