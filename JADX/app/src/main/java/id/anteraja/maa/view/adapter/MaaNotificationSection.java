package id.anteraja.maa.view.adapter;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.R;
import id.anteraja.maa.model.MaaNotificationMessage;
import io.a.a.a.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.view.a.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0013H\u0016J\u0018\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u0011H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lid/anteraja/maa/view/adapter/MaaNotificationSection;", "Lio/github/luizgrp/sectionedrecyclerviewadapter/Section;", "date", BuildConfig.FLAVOR, "messageList", BuildConfig.FLAVOR, "Lid/anteraja/maa/model/MaaNotificationMessage;", "listener", "Lid/anteraja/maa/view/adapter/MaaNotificationListener;", "(Ljava/lang/String;Ljava/util/List;Lid/anteraja/maa/view/adapter/MaaNotificationListener;)V", "getDate", "()Ljava/lang/String;", "getListener", "()Lid/anteraja/maa/view/adapter/MaaNotificationListener;", "getMessageList", "()Ljava/util/List;", "getContentItemsTotal", BuildConfig.FLAVOR, "getHeaderViewHolder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "getItemViewHolder", "onBindHeaderViewHolder", BuildConfig.FLAVOR, "holder", "onBindItemViewHolder", "position", "app_release"}, k = 1, mv = {1, 1, 15})
public final class MaaNotificationSection extends io.a.a.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<MaaNotificationMessage> f16881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MaaNotificationListener f16882c;

    /* JADX INFO: renamed from: b, reason: from getter */
    public final MaaNotificationListener getF16882c() {
        return this.f16882c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaaNotificationSection(String str, List<MaaNotificationMessage> list, MaaNotificationListener maaNotificationListener) {
        super(c.a().a(R.layout.maa_notification_list_item).b(R.layout.maa_notification_list_header).a());
        j.c(str, "date");
        j.c(list, "messageList");
        j.c(maaNotificationListener, "listener");
        this.f16880a = str;
        this.f16881b = list;
        this.f16882c = maaNotificationListener;
    }

    @Override // io.a.a.a.a
    public int a() {
        return this.f16881b.size();
    }

    @Override // io.a.a.a.a
    public void a(RecyclerView.x xVar, int i) {
        j.c(xVar, "holder");
        MaaNotificationMessage maaNotificationMessage = this.f16881b.get(i);
        MyItemViewHolder myItemViewHolder = (MyItemViewHolder) xVar;
        if (maaNotificationMessage.getUnread()) {
            myItemViewHolder.getF16887b().setVisibility(8);
            myItemViewHolder.getE().setVisibility(0);
            myItemViewHolder.getF().setText(maaNotificationMessage.getTime());
            myItemViewHolder.getG().setText(maaNotificationMessage.getBody());
            myItemViewHolder.getH().setVisibility(0);
        } else {
            myItemViewHolder.getE().setVisibility(8);
            myItemViewHolder.getF16887b().setVisibility(0);
            myItemViewHolder.getF16888c().setText(maaNotificationMessage.getTime());
            myItemViewHolder.getF16889d().setText(maaNotificationMessage.getBody());
            myItemViewHolder.getH().setVisibility(8);
        }
        myItemViewHolder.getF16886a().setOnClickListener(new a(maaNotificationMessage));
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.a.c$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/view/adapter/MaaNotificationSection$onBindItemViewHolder$1$1"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaaNotificationMessage f16884b;

        a(MaaNotificationMessage maaNotificationMessage) {
            this.f16884b = maaNotificationMessage;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaNotificationSection.this.getF16882c().a(this.f16884b);
        }
    }

    @Override // io.a.a.a.a
    public RecyclerView.x a(View view) {
        j.c(view, "view");
        return new MyItemViewHolder(view);
    }

    @Override // io.a.a.a.a
    public void a(RecyclerView.x xVar) {
        j.c(xVar, "holder");
        ((MyHeaderViewHolder) xVar).getF16885a().setText(this.f16880a);
    }

    @Override // io.a.a.a.a
    public RecyclerView.x b(View view) {
        j.c(view, "view");
        return new MyHeaderViewHolder(view);
    }
}
