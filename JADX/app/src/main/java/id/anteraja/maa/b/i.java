package id.anteraja.maa.b;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.bottomnavigation.BottomNavigationView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i extends ViewDataBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BottomAppBar f16424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BottomNavigationView f16425d;
    public final FrameLayout e;

    protected i(Object obj, View view, int i, BottomAppBar bottomAppBar, BottomNavigationView bottomNavigationView, FrameLayout frameLayout) {
        super(obj, view, i);
        this.f16424c = bottomAppBar;
        this.f16425d = bottomNavigationView;
        this.e = frameLayout;
    }
}
