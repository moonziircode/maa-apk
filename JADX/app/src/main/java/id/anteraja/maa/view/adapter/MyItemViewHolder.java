package id.anteraja.maa.view.adapter;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.R;
import id.anteraja.maa.common.utils.ui.FontTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.view.a.e, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0017\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\u0019\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014¨\u0006\u001b"}, d2 = {"Lid/anteraja/maa/view/adapter/MyItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "clContentGrey", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getClContentGrey", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "clContentPink", "getClContentPink", "container", "getContainer", "ivUnmark", "Landroidx/appcompat/widget/AppCompatImageView;", "getIvUnmark", "()Landroidx/appcompat/widget/AppCompatImageView;", "tvMessageGrey", "Lid/anteraja/maa/common/utils/ui/FontTextView;", "getTvMessageGrey", "()Lid/anteraja/maa/common/utils/ui/FontTextView;", "tvMessagePink", "getTvMessagePink", "tvTimeGrey", "getTvTimeGrey", "tvTimePink", "getTvTimePink", "app_release"}, k = 1, mv = {1, 1, 15})
public final class MyItemViewHolder extends RecyclerView.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f16886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConstraintLayout f16887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FontTextView f16888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final FontTextView f16889d;
    private final ConstraintLayout e;
    private final FontTextView f;
    private final FontTextView g;
    private final AppCompatImageView h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyItemViewHolder(View view) {
        super(view);
        j.c(view, "view");
        View viewFindViewById = view.findViewById(R.id.clContainer);
        j.a((Object) viewFindViewById, "view.findViewById(R.id.clContainer)");
        this.f16886a = (ConstraintLayout) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.clContentGrey);
        j.a((Object) viewFindViewById2, "view.findViewById(R.id.clContentGrey)");
        this.f16887b = (ConstraintLayout) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.tvTimeGrey);
        j.a((Object) viewFindViewById3, "view.findViewById(R.id.tvTimeGrey)");
        this.f16888c = (FontTextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.tvMessageGrey);
        j.a((Object) viewFindViewById4, "view.findViewById(R.id.tvMessageGrey)");
        this.f16889d = (FontTextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.clContentPink);
        j.a((Object) viewFindViewById5, "view.findViewById(R.id.clContentPink)");
        this.e = (ConstraintLayout) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R.id.tvTimePink);
        j.a((Object) viewFindViewById6, "view.findViewById(R.id.tvTimePink)");
        this.f = (FontTextView) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R.id.tvMessagePink);
        j.a((Object) viewFindViewById7, "view.findViewById(R.id.tvMessagePink)");
        this.g = (FontTextView) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(R.id.ivUnmark);
        j.a((Object) viewFindViewById8, "view.findViewById(R.id.ivUnmark)");
        this.h = (AppCompatImageView) viewFindViewById8;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ConstraintLayout getF16886a() {
        return this.f16886a;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ConstraintLayout getF16887b() {
        return this.f16887b;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final FontTextView getF16888c() {
        return this.f16888c;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final FontTextView getF16889d() {
        return this.f16889d;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final ConstraintLayout getE() {
        return this.e;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final FontTextView getF() {
        return this.f;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final FontTextView getG() {
        return this.g;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final AppCompatImageView getH() {
        return this.h;
    }
}
