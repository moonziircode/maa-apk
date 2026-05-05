package id.anteraja.maa.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import id.anteraja.maa.R;

/* JADX INFO: loaded from: classes2.dex */
public final class ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f16414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f16415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f16416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ProgressBar f16417d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    private final ConstraintLayout h;

    private ai(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ImageView imageView, ProgressBar progressBar, TextView textView, TextView textView2, TextView textView3) {
        this.h = constraintLayout;
        this.f16414a = constraintLayout2;
        this.f16415b = constraintLayout3;
        this.f16416c = imageView;
        this.f16417d = progressBar;
        this.e = textView;
        this.f = textView2;
        this.g = textView3;
    }

    public ConstraintLayout a() {
        return this.h;
    }

    public static ai a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.notification_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static ai a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.clDesc;
        ConstraintLayout constraintLayout2 = (ConstraintLayout) view.findViewById(R.id.clDesc);
        if (constraintLayout2 != null) {
            i = R.id.ivHeader;
            ImageView imageView = (ImageView) view.findViewById(R.id.ivHeader);
            if (imageView != null) {
                i = R.id.loading;
                ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.loading);
                if (progressBar != null) {
                    i = R.id.tvDate;
                    TextView textView = (TextView) view.findViewById(R.id.tvDate);
                    if (textView != null) {
                        i = R.id.tvDesc;
                        TextView textView2 = (TextView) view.findViewById(R.id.tvDesc);
                        if (textView2 != null) {
                            i = R.id.tvTitle;
                            TextView textView3 = (TextView) view.findViewById(R.id.tvTitle);
                            if (textView3 != null) {
                                return new ai(constraintLayout, constraintLayout, constraintLayout2, imageView, progressBar, textView, textView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
