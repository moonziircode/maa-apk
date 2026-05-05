package id.anteraja.maa.agent.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.FontTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class kb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f11708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FontTextView f11709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RecyclerView f11710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f11711d;
    public final FontTextView e;
    private final ConstraintLayout f;

    private kb(ConstraintLayout constraintLayout, ImageView imageView, FontTextView fontTextView, RecyclerView recyclerView, ConstraintLayout constraintLayout2, FontTextView fontTextView2) {
        this.f = constraintLayout;
        this.f11708a = imageView;
        this.f11709b = fontTextView;
        this.f11710c = recyclerView;
        this.f11711d = constraintLayout2;
        this.e = fontTextView2;
    }

    public ConstraintLayout a() {
        return this.f;
    }

    public static kb a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static kb a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b.g.cs, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static kb a(View view) {
        int i = b.f.aA;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = b.f.bf;
            FontTextView fontTextView = (FontTextView) view.findViewById(i);
            if (fontTextView != null) {
                i = b.f.mm;
                RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
                if (recyclerView != null) {
                    i = b.f.nF;
                    ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
                    if (constraintLayout != null) {
                        i = b.f.nR;
                        FontTextView fontTextView2 = (FontTextView) view.findViewById(i);
                        if (fontTextView2 != null) {
                            return new kb((ConstraintLayout) view, imageView, fontTextView, recyclerView, constraintLayout, fontTextView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
