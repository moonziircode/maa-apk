package id.anteraja.maa.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import id.anteraja.maa.R;

/* JADX INFO: loaded from: classes2.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f16442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f16443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f16444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f16445d;
    public final TextView e;
    private final ConstraintLayout f;

    private z(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, TextView textView3) {
        this.f = constraintLayout;
        this.f16442a = imageView;
        this.f16443b = imageView2;
        this.f16444c = textView;
        this.f16445d = textView2;
        this.e = textView3;
    }

    public ConstraintLayout a() {
        return this.f;
    }

    public static z a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static z a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_notification_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static z a(View view) {
        int i = R.id.btnBack;
        ImageView imageView = (ImageView) view.findViewById(R.id.btnBack);
        if (imageView != null) {
            i = R.id.ivHeader;
            ImageView imageView2 = (ImageView) view.findViewById(R.id.ivHeader);
            if (imageView2 != null) {
                i = R.id.tvDate;
                TextView textView = (TextView) view.findViewById(R.id.tvDate);
                if (textView != null) {
                    i = R.id.tvDesc;
                    TextView textView2 = (TextView) view.findViewById(R.id.tvDesc);
                    if (textView2 != null) {
                        i = R.id.tvTitle;
                        TextView textView3 = (TextView) view.findViewById(R.id.tvTitle);
                        if (textView3 != null) {
                            return new z((ConstraintLayout) view, imageView, imageView2, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
