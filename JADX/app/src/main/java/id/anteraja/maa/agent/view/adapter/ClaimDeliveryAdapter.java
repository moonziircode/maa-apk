package id.anteraja.maa.agent.view.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.ft;
import id.anteraja.maa.agent.model.request.ValidateDeliveryReq;
import id.anteraja.maa.agent.view.adapter.TitipTaskAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.d, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001bB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u001c\u0010\u0010\u001a\u00020\u00112\n\u0010\u0012\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u000fH\u0016J\u001c\u0010\u0014\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000fH\u0016J\u0014\u0010\u0018\u001a\u00020\u00112\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u001aR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R%\u0010\b\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\n0\tj\n\u0012\u0006\u0012\u0004\u0018\u00010\n`\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001c"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/ClaimDeliveryAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/ClaimDeliveryAdapter$ItemHolder;", "listener", "Lid/anteraja/maa/agent/view/adapter/TitipTaskAdapter$ItemListener;", "(Lid/anteraja/maa/agent/view/adapter/TitipTaskAdapter$ItemListener;)V", "getListener", "()Lid/anteraja/maa/agent/view/adapter/TitipTaskAdapter$ItemListener;", "mTaskList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/request/ValidateDeliveryReq;", "Lkotlin/collections/ArrayList;", "getMTaskList", "()Ljava/util/ArrayList;", "getItemCount", BuildConfig.FLAVOR, "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "refresh", "newOrder", BuildConfig.FLAVOR, "ItemHolder", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class ClaimDeliveryAdapter extends RecyclerView.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<ValidateDeliveryReq> f13024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TitipTaskAdapter.b f13025b;

    public ClaimDeliveryAdapter(TitipTaskAdapter.b bVar) {
        j.c(bVar, "listener");
        this.f13025b = bVar;
        this.f13024a = new ArrayList<>();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        ViewDataBinding viewDataBindingA = e.a(LayoutInflater.from(viewGroup.getContext()), b.g.aW, viewGroup, false);
        j.a((Object) viewDataBindingA, "DataBindingUtil.inflate(…      false\n            )");
        return new a(this, (ft) viewDataBindingA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        j.c(aVar, "holder");
        TextView textView = aVar.getF13027b().f11438c;
        j.a((Object) textView, "binding.tvAwb");
        StringBuilder sb = new StringBuilder();
        sb.append(": ");
        ValidateDeliveryReq validateDeliveryReq = this.f13024a.get(i);
        sb.append(validateDeliveryReq != null ? validateDeliveryReq.getWaybillNo() : null);
        textView.setText(sb.toString());
        TextView textView2 = aVar.getF13027b().e;
        j.a((Object) textView2, "binding.tvBookingId");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(": ");
        ValidateDeliveryReq validateDeliveryReq2 = this.f13024a.get(i);
        sb2.append(validateDeliveryReq2 != null ? validateDeliveryReq2.getBookingId() : null);
        textView2.setText(sb2.toString());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f13024a.size();
    }

    public final void a(List<ValidateDeliveryReq> list) {
        j.c(list, "newOrder");
        this.f13024a.clear();
        this.f13024a.addAll(list);
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.d$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/ClaimDeliveryAdapter$ItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/anteraja/maa/agent/databinding/ClaimDeliveryItemBinding;", "(Lid/anteraja/maa/agent/view/adapter/ClaimDeliveryAdapter;Lid/anteraja/maa/agent/databinding/ClaimDeliveryItemBinding;)V", "getBinding", "()Lid/anteraja/maa/agent/databinding/ClaimDeliveryItemBinding;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class a extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ClaimDeliveryAdapter f13026a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ft f13027b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ClaimDeliveryAdapter claimDeliveryAdapter, ft ftVar) {
            super(ftVar.d());
            j.c(ftVar, "binding");
            this.f13026a = claimDeliveryAdapter;
            this.f13027b = ftVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ft getF13027b() {
            return this.f13027b;
        }
    }
}
