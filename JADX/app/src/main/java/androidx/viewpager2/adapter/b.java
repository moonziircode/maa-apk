package androidx.viewpager2.adapter;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.g.v;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class b extends RecyclerView.x {
    private b(FrameLayout frameLayout) {
        super(frameLayout);
    }

    static b a(ViewGroup viewGroup) {
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setId(v.a());
        frameLayout.setSaveEnabled(false);
        return new b(frameLayout);
    }

    FrameLayout a() {
        return (FrameLayout) this.itemView;
    }
}
