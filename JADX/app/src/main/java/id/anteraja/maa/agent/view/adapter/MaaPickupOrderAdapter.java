package id.anteraja.maa.agent.view.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.no;
import id.anteraja.maa.agent.view.ui.MaaPickupOrderActivity;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ae, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u001b\u001cB#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u001c\u0010\u0013\u001a\u00020\u00142\n\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0012H\u0016J\u001c\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0012H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaPickupOrderAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/MaaPickupOrderAdapter$MaaListItemHolder;", "context", "Landroid/content/Context;", "listPaket", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/view/ui/MaaPickupOrderActivity$MaaPaketCollection;", "orderListener", "Lid/anteraja/maa/agent/view/adapter/MaaPickupOrderAdapter$PickupOrderListener;", "(Landroid/content/Context;Ljava/util/List;Lid/anteraja/maa/agent/view/adapter/MaaPickupOrderAdapter$PickupOrderListener;)V", "getContext", "()Landroid/content/Context;", "getListPaket", "()Ljava/util/List;", "getOrderListener", "()Lid/anteraja/maa/agent/view/adapter/MaaPickupOrderAdapter$PickupOrderListener;", "getItemCount", BuildConfig.FLAVOR, "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "MaaListItemHolder", "PickupOrderListener", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaPickupOrderAdapter extends RecyclerView.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f12769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<MaaPickupOrderActivity.MaaPaketCollection> f12770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f12771c;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ae$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaPickupOrderAdapter$PickupOrderListener;", BuildConfig.FLAVOR, "onClickedListener", BuildConfig.FLAVOR, "paket", "Lid/anteraja/maa/agent/view/ui/MaaPickupOrderActivity$MaaPaketCollection;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface b {
        void a(MaaPickupOrderActivity.MaaPaketCollection maaPaketCollection);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final b getF12771c() {
        return this.f12771c;
    }

    public MaaPickupOrderAdapter(Context context, List<MaaPickupOrderActivity.MaaPaketCollection> list, b bVar) {
        j.c(context, "context");
        j.c(list, "listPaket");
        j.c(bVar, "orderListener");
        this.f12769a = context;
        this.f12770b = list;
        this.f12771c = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        no noVarA = no.a(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        j.a((Object) noVarA, "MaaPickupOrderListItemBi…tInflater, parent, false)");
        return new a(this, noVarA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f12770b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        j.c(aVar, "holder");
        MaaPickupOrderActivity.MaaPaketCollection maaPaketCollection = this.f12770b.get(i);
        FontTextView fontTextView = aVar.getF12773b().k;
        j.a((Object) fontTextView, "holder.binding.tvStatus");
        fontTextView.setText(maaPaketCollection.getStatus());
        FontTextView fontTextView2 = aVar.getF12773b().j;
        j.a((Object) fontTextView2, "holder.binding.tvSender");
        fontTextView2.setText(this.f12769a.getString(b.l.bk, maaPaketCollection.getSender()));
        FontTextView fontTextView3 = aVar.getF12773b().i;
        j.a((Object) fontTextView3, "holder.binding.tvAddress");
        fontTextView3.setText(maaPaketCollection.getSenderAddress());
        FontTextView fontTextView4 = aVar.getF12773b().l;
        j.a((Object) fontTextView4, "holder.binding.tvTotalPacket");
        fontTextView4.setText(this.f12769a.getString(b.l.bq, Integer.valueOf(maaPaketCollection.getCount())));
        aVar.getF12773b().f.setOnClickListener(new c(aVar, maaPaketCollection));
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ae$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/MaaPickupOrderAdapter$onBindViewHolder$1$1"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f12775b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ MaaPickupOrderActivity.MaaPaketCollection f12776c;

        c(a aVar, MaaPickupOrderActivity.MaaPaketCollection maaPaketCollection) {
            this.f12775b = aVar;
            this.f12776c = maaPaketCollection;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaPickupOrderAdapter.this.getF12771c().a(this.f12776c);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ae$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaPickupOrderAdapter$MaaListItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/anteraja/maa/agent/databinding/MaaPickupOrderListItemBinding;", "(Lid/anteraja/maa/agent/view/adapter/MaaPickupOrderAdapter;Lid/anteraja/maa/agent/databinding/MaaPickupOrderListItemBinding;)V", "getBinding", "()Lid/anteraja/maa/agent/databinding/MaaPickupOrderListItemBinding;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class a extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaPickupOrderAdapter f12772a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final no f12773b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MaaPickupOrderAdapter maaPickupOrderAdapter, no noVar) {
            super(noVar.d());
            j.c(noVar, "binding");
            this.f12772a = maaPickupOrderAdapter;
            this.f12773b = noVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final no getF12773b() {
            return this.f12773b;
        }
    }
}
