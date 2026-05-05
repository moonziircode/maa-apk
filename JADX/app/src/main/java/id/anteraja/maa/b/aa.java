package id.anteraja.maa.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.R;

/* JADX INFO: loaded from: classes2.dex */
public final class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f16400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f16401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f16402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RecyclerView f16403d;
    public final TextView e;
    public final TextView f;
    private final ConstraintLayout g;

    private aa(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, ImageView imageView2, RecyclerView recyclerView, TextView textView, TextView textView2) {
        this.g = constraintLayout;
        this.f16400a = imageView;
        this.f16401b = constraintLayout2;
        this.f16402c = imageView2;
        this.f16403d = recyclerView;
        this.e = textView;
        this.f = textView2;
    }

    public ConstraintLayout a() {
        return this.g;
    }

    public static aa a(LayoutInflater layoutInflater) {
        return a(layoutInflater, null, false);
    }

    public static aa a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_notification_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public static aa a(View view) {
        int i = R.id.btnBack;
        ImageView imageView = (ImageView) view.findViewById(R.id.btnBack);
        if (imageView != null) {
            i = R.id.clPriority;
            ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(R.id.clPriority);
            if (constraintLayout != null) {
                i = R.id.icWarning;
                ImageView imageView2 = (ImageView) view.findViewById(R.id.icWarning);
                if (imageView2 != null) {
                    i = R.id.rvNotif;
                    RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.rvNotif);
                    if (recyclerView != null) {
                        i = R.id.tvNotif;
                        TextView textView = (TextView) view.findViewById(R.id.tvNotif);
                        if (textView != null) {
                            i = R.id.tvPriorityMsg;
                            TextView textView2 = (TextView) view.findViewById(R.id.tvPriorityMsg);
                            if (textView2 != null) {
                                return new aa((ConstraintLayout) view, imageView, constraintLayout, imageView2, recyclerView, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
