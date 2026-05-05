package id.anteraja.maa.b;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import id.anteraja.maa.R;

/* JADX INFO: loaded from: classes2.dex */
public class j extends i {
    private static final ViewDataBinding.b f = null;
    private static final SparseIntArray g;
    private final CoordinatorLayout h;
    private long i;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean a(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        g = sparseIntArray;
        sparseIntArray.put(R.id.flContent, 1);
        sparseIntArray.put(R.id.bottomAppBar, 2);
        sparseIntArray.put(R.id.bottomNav, 3);
    }

    public j(androidx.databinding.d dVar, View view) {
        this(dVar, view, a(dVar, view, 4, f, g));
    }

    private j(androidx.databinding.d dVar, View view, Object[] objArr) {
        super(dVar, view, 0, (BottomAppBar) objArr[2], (BottomNavigationView) objArr[3], (FrameLayout) objArr[1]);
        this.i = -1L;
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArr[0];
        this.h = coordinatorLayout;
        coordinatorLayout.setTag(null);
        a(view);
        i();
    }

    public void i() {
        synchronized (this) {
            this.i = 1L;
        }
        e();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean c() {
        synchronized (this) {
            return this.i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void b() {
        synchronized (this) {
            this.i = 0L;
        }
    }
}
