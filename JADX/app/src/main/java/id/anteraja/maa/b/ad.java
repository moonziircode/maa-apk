package id.anteraja.maa.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import id.anteraja.maa.R;

/* JADX INFO: loaded from: classes2.dex */
public final class ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RelativeLayout f16406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ProgressBar f16407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f16408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f16409d;
    public final TextView e;
    private final RelativeLayout f;

    private ad(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, ProgressBar progressBar, TextView textView, TextView textView2, TextView textView3) {
        this.f = relativeLayout;
        this.f16406a = relativeLayout2;
        this.f16407b = progressBar;
        this.f16408c = textView;
        this.f16409d = textView2;
        this.e = textView3;
    }

    public RelativeLayout a() {
        return this.f;
    }

    public static ad a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static ad a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_update_progress_dialog, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static ad a(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i = R.id.progressBar;
        ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.progressBar);
        if (progressBar != null) {
            i = R.id.tvLabel;
            TextView textView = (TextView) view.findViewById(R.id.tvLabel);
            if (textView != null) {
                i = R.id.tvLabelPercent;
                TextView textView2 = (TextView) view.findViewById(R.id.tvLabelPercent);
                if (textView2 != null) {
                    i = R.id.tvLabelSize;
                    TextView textView3 = (TextView) view.findViewById(R.id.tvLabelSize);
                    if (textView3 != null) {
                        return new ad(relativeLayout, relativeLayout, progressBar, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
