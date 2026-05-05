package id.anteraja.maa.view.adapter;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import id.anteraja.maa.R;
import id.anteraja.maa.common.utils.ui.FontTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.view.a.d, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lid/anteraja/maa/view/adapter/MyHeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "tvNotifHeader", "Lid/anteraja/maa/common/utils/ui/FontTextView;", "getTvNotifHeader", "()Lid/anteraja/maa/common/utils/ui/FontTextView;", "app_release"}, k = 1, mv = {1, 1, 15})
public final class MyHeaderViewHolder extends RecyclerView.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FontTextView f16885a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyHeaderViewHolder(View view) {
        super(view);
        j.c(view, "view");
        View viewFindViewById = view.findViewById(R.id.tvNotifHeader);
        j.a((Object) viewFindViewById, "view.findViewById(R.id.tvNotifHeader)");
        this.f16885a = (FontTextView) viewFindViewById;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final FontTextView getF16885a() {
        return this.f16885a;
    }
}
