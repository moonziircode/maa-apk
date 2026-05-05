package id.anteraja.maa.agent.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.ox;
import id.anteraja.maa.agent.model.response.DlvExcpRemark;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.i, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u001b\u001cB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u001c\u0010\u0010\u001a\u00020\u00112\n\u0010\u0012\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u000fH\u0016J\u001c\u0010\u0014\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000fH\u0016J\u0014\u0010\u0018\u001a\u00020\u00112\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u001aR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R!\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001d"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/DlvExcpRemarkAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/DlvExcpRemarkAdapter$ItemHolder;", "listener", "Lid/anteraja/maa/agent/view/adapter/DlvExcpRemarkAdapter$RemarksListener;", "(Lid/anteraja/maa/agent/view/adapter/DlvExcpRemarkAdapter$RemarksListener;)V", "getListener", "()Lid/anteraja/maa/agent/view/adapter/DlvExcpRemarkAdapter$RemarksListener;", "mTaskList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/response/DlvExcpRemark;", "Lkotlin/collections/ArrayList;", "getMTaskList", "()Ljava/util/ArrayList;", "getItemCount", BuildConfig.FLAVOR, "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "refresh", "newOrder", BuildConfig.FLAVOR, "ItemHolder", "RemarksListener", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class DlvExcpRemarkAdapter extends RecyclerView.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<DlvExcpRemark> f13061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f13062b;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.i$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/DlvExcpRemarkAdapter$RemarksListener;", BuildConfig.FLAVOR, "onRemarkSelected", BuildConfig.FLAVOR, "remark", "Lid/anteraja/maa/agent/model/response/DlvExcpRemark;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface b {
        void a(DlvExcpRemark dlvExcpRemark);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final b getF13062b() {
        return this.f13062b;
    }

    public DlvExcpRemarkAdapter(b bVar) {
        j.c(bVar, "listener");
        this.f13062b = bVar;
        this.f13061a = new ArrayList<>();
    }

    public final ArrayList<DlvExcpRemark> a() {
        return this.f13061a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        ViewDataBinding viewDataBindingA = e.a(LayoutInflater.from(viewGroup.getContext()), b.g.ed, viewGroup, false);
        j.a((Object) viewDataBindingA, "DataBindingUtil.inflate(…      false\n            )");
        return new a(this, (ox) viewDataBindingA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        j.c(aVar, "holder");
        View view = aVar.itemView;
        j.a((Object) view, "itemView");
        FontTextView fontTextView = (FontTextView) view.findViewById(b.f.pC);
        j.a((Object) fontTextView, "itemView.tvInfo");
        fontTextView.setText(this.f13061a.get(i).getRemarkCode() + " - " + this.f13061a.get(i).getRemarkText());
        View view2 = aVar.itemView;
        j.a((Object) view2, "itemView");
        ((FontTextView) view2.findViewById(b.f.pC)).setOnClickListener(new c(i));
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.i$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/DlvExcpRemarkAdapter$onBindViewHolder$1$1"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f13066b;

        c(int i) {
            this.f13066b = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            b f13062b = DlvExcpRemarkAdapter.this.getF13062b();
            DlvExcpRemark dlvExcpRemark = DlvExcpRemarkAdapter.this.a().get(this.f13066b);
            j.a((Object) dlvExcpRemark, "mTaskList[position]");
            f13062b.a(dlvExcpRemark);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f13061a.size();
    }

    public final void a(List<DlvExcpRemark> list) {
        j.c(list, "newOrder");
        this.f13061a.clear();
        this.f13061a.addAll(list);
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.i$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/DlvExcpRemarkAdapter$ItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/anteraja/maa/agent/databinding/RemarkItemBinding;", "(Lid/anteraja/maa/agent/view/adapter/DlvExcpRemarkAdapter;Lid/anteraja/maa/agent/databinding/RemarkItemBinding;)V", "getBinding", "()Lid/anteraja/maa/agent/databinding/RemarkItemBinding;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class a extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DlvExcpRemarkAdapter f13063a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ox f13064b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(DlvExcpRemarkAdapter dlvExcpRemarkAdapter, ox oxVar) {
            super(oxVar.d());
            j.c(oxVar, "binding");
            this.f13063a = dlvExcpRemarkAdapter;
            this.f13064b = oxVar;
        }
    }
}
