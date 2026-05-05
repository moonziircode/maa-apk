package id.anteraja.maa.agent.view.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.pd;
import id.anteraja.maa.agent.model.response.PickupAwb;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.az, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u001e\u001fB\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u001c\u0010\u0013\u001a\u00020\u00142\n\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0012H\u0016J\u001c\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0012H\u0016J\u0016\u0010\u001b\u001a\u00020\u00142\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u001dR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR%\u0010\u000b\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\r0\fj\n\u0012\u0006\u0012\u0004\u0018\u00010\r`\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006 "}, d2 = {"Lid/anteraja/maa/agent/view/adapter/TitipTaskAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/TitipTaskAdapter$ItemHolder;", "listener", "Lid/anteraja/maa/agent/view/adapter/TitipTaskAdapter$ItemListener;", "isPostClaim", BuildConfig.FLAVOR, "(Lid/anteraja/maa/agent/view/adapter/TitipTaskAdapter$ItemListener;Z)V", "()Z", "getListener", "()Lid/anteraja/maa/agent/view/adapter/TitipTaskAdapter$ItemListener;", "mTaskList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/response/PickupAwb;", "Lkotlin/collections/ArrayList;", "getMTaskList", "()Ljava/util/ArrayList;", "getItemCount", BuildConfig.FLAVOR, "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "updateListOrder", "newTask", BuildConfig.FLAVOR, "ItemHolder", "ItemListener", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class TitipTaskAdapter extends RecyclerView.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<PickupAwb> f12976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f12977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f12978c;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.az$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/TitipTaskAdapter$ItemListener;", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface b {
    }

    public TitipTaskAdapter(b bVar, boolean z) {
        j.c(bVar, "listener");
        this.f12977b = bVar;
        this.f12978c = z;
        this.f12976a = new ArrayList<>();
    }

    public final void a(List<PickupAwb> list) {
        this.f12976a.clear();
        if (list != null) {
            this.f12976a.addAll(list);
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        ViewDataBinding viewDataBindingA = e.a(LayoutInflater.from(viewGroup.getContext()), b.g.ei, viewGroup, false);
        j.a((Object) viewDataBindingA, "DataBindingUtil.inflate(…      false\n            )");
        return new a(this, (pd) viewDataBindingA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        j.c(aVar, "holder");
        FontTextView fontTextView = aVar.getF12980b().f11999c;
        j.a((Object) fontTextView, "binding.tvAwb");
        PickupAwb pickupAwb = this.f12976a.get(i);
        fontTextView.setText(pickupAwb != null ? pickupAwb.getWaybillNo() : null);
        if (this.f12978c) {
            FontTextView fontTextView2 = aVar.getF12980b().f;
            j.a((Object) fontTextView2, "binding.tvMsgLabel");
            fontTextView2.setVisibility(0);
            FontTextView fontTextView3 = aVar.getF12980b().e;
            j.a((Object) fontTextView3, "binding.tvMsg");
            fontTextView3.setVisibility(0);
            FontTextView fontTextView4 = aVar.getF12980b().e;
            j.a((Object) fontTextView4, "binding.tvMsg");
            PickupAwb pickupAwb2 = this.f12976a.get(i);
            fontTextView4.setText(pickupAwb2 != null ? pickupAwb2.getErrorMessage() : null);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f12976a.size();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.az$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/TitipTaskAdapter$ItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/anteraja/maa/agent/databinding/TitipTaskItemBinding;", "(Lid/anteraja/maa/agent/view/adapter/TitipTaskAdapter;Lid/anteraja/maa/agent/databinding/TitipTaskItemBinding;)V", "getBinding", "()Lid/anteraja/maa/agent/databinding/TitipTaskItemBinding;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class a extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TitipTaskAdapter f12979a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final pd f12980b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(TitipTaskAdapter titipTaskAdapter, pd pdVar) {
            super(pdVar.d());
            j.c(pdVar, "binding");
            this.f12979a = titipTaskAdapter;
            this.f12980b = pdVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final pd getF12980b() {
            return this.f12980b;
        }
    }
}
