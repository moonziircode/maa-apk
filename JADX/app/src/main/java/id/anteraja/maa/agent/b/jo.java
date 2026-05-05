package id.anteraja.maa.agent.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.SearchView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaRemarksViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public class jo extends jn {
    private static final ViewDataBinding.b t = null;
    private static final SparseIntArray u;
    private final id.anteraja.maa.common.b.e v;
    private final ConstraintLayout w;
    private androidx.databinding.f x;
    private long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        u = sparseIntArray;
        sparseIntArray.put(b.f.dB, 3);
        sparseIntArray.put(b.f.ar, 4);
        sparseIntArray.put(b.f.dd, 5);
        sparseIntArray.put(b.f.fc, 6);
        sparseIntArray.put(b.f.mR, 7);
        sparseIntArray.put(b.f.eL, 8);
        sparseIntArray.put(b.f.mI, 9);
        sparseIntArray.put(b.f.lY, 10);
        sparseIntArray.put(b.f.sj, 11);
        sparseIntArray.put(b.f.ls, 12);
        sparseIntArray.put(b.f.ug, 13);
        sparseIntArray.put(b.f.dz, 14);
        sparseIntArray.put(b.f.ns, 15);
        sparseIntArray.put(b.f.iX, 16);
        sparseIntArray.put(b.f.aM, 17);
    }

    public jo(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 18, t, u));
    }

    private jo(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 1, (AppCompatImageView) objArr[4], (FontButton) objArr[17], (ConstraintLayout) objArr[5], (ConstraintLayout) objArr[14], (ConstraintLayout) objArr[3], (ConstraintLayout) objArr[8], (CardView) objArr[6], (TextInputEditText) objArr[1], (ImageView) objArr[16], (ProgressBar) objArr[12], (RecyclerView) objArr[10], (SwipeRefreshLayout) objArr[9], (SearchView) objArr[7], (TextInputLayout) objArr[15], (FontTextView) objArr[11], (View) objArr[13]);
        this.x = new androidx.databinding.f() { // from class: id.anteraja.maa.agent.b.jo.1
            @Override // androidx.databinding.f
            public void a() {
                String strA = androidx.databinding.a.c.a(jo.this.j);
                MaaRemarksViewModel maaRemarksViewModel = jo.this.s;
                if (maaRemarksViewModel != null) {
                    androidx.lifecycle.w<String> wVarJ = maaRemarksViewModel.j();
                    if (wVarJ != null) {
                        wVarJ.b(strA);
                    }
                }
            }
        };
        this.y = -1L;
        this.j.setTag(null);
        this.v = objArr[2] != null ? id.anteraja.maa.common.b.e.a((View) objArr[2]) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.w = constraintLayout;
        constraintLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.y = 4L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.y != 0;
        }
    }

    @Override // id.anteraja.maa.agent.b.jn
    public void a(MaaRemarksViewModel maaRemarksViewModel) {
        this.s = maaRemarksViewModel;
        synchronized (this) {
            this.y |= 2;
        }
        a(id.anteraja.maa.agent.a.f11178b);
        super.e();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        if (i != 0) {
            return false;
        }
        return a((androidx.lifecycle.w<String>) obj, i2);
    }

    private boolean a(androidx.lifecycle.w<String> wVar, int i) {
        if (i != id.anteraja.maa.agent.a.f11177a) {
            return false;
        }
        synchronized (this) {
            this.y |= 1;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void b() {
        /*
            r9 = this;
            monitor-enter(r9)
            long r0 = r9.y     // Catch: java.lang.Throwable -> L46
            r2 = 0
            r9.y = r2     // Catch: java.lang.Throwable -> L46
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L46
            id.anteraja.maa.agent.f.bu r4 = r9.s
            r5 = 7
            long r5 = r5 & r0
            r7 = 0
            int r8 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r8 == 0) goto L27
            if (r4 == 0) goto L19
            androidx.lifecycle.w r4 = r4.j()
            goto L1a
        L19:
            r4 = r7
        L1a:
            r5 = 0
            r9.a(r5, r4)
            if (r4 == 0) goto L27
            java.lang.Object r4 = r4.a()
            java.lang.String r4 = (java.lang.String) r4
            goto L28
        L27:
            r4 = r7
        L28:
            if (r8 == 0) goto L2f
            com.google.android.material.textfield.TextInputEditText r5 = r9.j
            androidx.databinding.a.c.a(r5, r4)
        L2f:
            r4 = 4
            long r0 = r0 & r4
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L45
            com.google.android.material.textfield.TextInputEditText r0 = r9.j
            r1 = r7
            androidx.databinding.a.c$b r1 = (androidx.databinding.a.c.b) r1
            r2 = r7
            androidx.databinding.a.c$c r2 = (androidx.databinding.a.c.InterfaceC0051c) r2
            androidx.databinding.a.c$a r7 = (androidx.databinding.a.c.a) r7
            androidx.databinding.f r3 = r9.x
            androidx.databinding.a.c.a(r0, r1, r2, r7, r3)
        L45:
            return
        L46:
            r0 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L46
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.b.jo.b():void");
    }
}
