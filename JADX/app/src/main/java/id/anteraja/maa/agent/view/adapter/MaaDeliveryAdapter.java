package id.anteraja.maa.agent.view.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.mk;
import id.anteraja.maa.agent.model.MaaPaket;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.p, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u001b\u001cB#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u001c\u0010\u0013\u001a\u00020\u00142\n\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0012H\u0016J\u001c\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0012H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaDeliveryAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/MaaDeliveryAdapter$MaaListItemHolder;", "context", "Landroid/content/Context;", "listPaket", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/MaaPaket;", "listener", "Lid/anteraja/maa/agent/view/adapter/MaaDeliveryAdapter$DeliveryListener;", "(Landroid/content/Context;Ljava/util/List;Lid/anteraja/maa/agent/view/adapter/MaaDeliveryAdapter$DeliveryListener;)V", "getContext", "()Landroid/content/Context;", "getListPaket", "()Ljava/util/List;", "getListener", "()Lid/anteraja/maa/agent/view/adapter/MaaDeliveryAdapter$DeliveryListener;", "getItemCount", BuildConfig.FLAVOR, "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "DeliveryListener", "MaaListItemHolder", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDeliveryAdapter extends RecyclerView.a<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f13126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<MaaPaket> f13127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f13128c;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.p$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaDeliveryAdapter$DeliveryListener;", BuildConfig.FLAVOR, "onClickedListener", BuildConfig.FLAVOR, "paket", "Lid/anteraja/maa/agent/model/MaaPaket;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface a {
        void a(MaaPaket maaPaket);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getF13128c() {
        return this.f13128c;
    }

    public MaaDeliveryAdapter(Context context, List<MaaPaket> list, a aVar) {
        j.c(context, "context");
        j.c(list, "listPaket");
        j.c(aVar, "listener");
        this.f13126a = context;
        this.f13127b = list;
        this.f13128c = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        mk mkVarA = mk.a(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        j.a((Object) mkVarA, "MaaDeliveryOrderListItem…tInflater, parent, false)");
        return new b(this, mkVarA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f13127b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i) {
        j.c(bVar, "holder");
        MaaPaket maaPaket = this.f13127b.get(i);
        FontTextView fontTextView = bVar.getF13130b().l;
        j.a((Object) fontTextView, "holder.binding.tvStatus");
        fontTextView.setText(maaPaket.getStatus());
        FontTextView fontTextView2 = bVar.getF13130b().j;
        j.a((Object) fontTextView2, "holder.binding.tvAwb");
        fontTextView2.setText(this.f13126a.getString(b.l.aq, maaPaket.getAwb()));
        FontTextView fontTextView3 = bVar.getF13130b().k;
        j.a((Object) fontTextView3, "holder.binding.tvSender");
        fontTextView3.setText(this.f13126a.getString(b.l.bk, maaPaket.getSender()));
        FontTextView fontTextView4 = bVar.getF13130b().i;
        j.a((Object) fontTextView4, "holder.binding.tvAddress");
        fontTextView4.setText(maaPaket.getSenderAddress());
        bVar.getF13130b().f.setOnClickListener(new c(bVar, maaPaket));
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.p$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/MaaDeliveryAdapter$onBindViewHolder$1$1"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f13132b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ MaaPaket f13133c;

        c(b bVar, MaaPaket maaPaket) {
            this.f13132b = bVar;
            this.f13133c = maaPaket;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaDeliveryAdapter.this.getF13128c().a(this.f13133c);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.p$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaDeliveryAdapter$MaaListItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/anteraja/maa/agent/databinding/MaaDeliveryOrderListItemBinding;", "(Lid/anteraja/maa/agent/view/adapter/MaaDeliveryAdapter;Lid/anteraja/maa/agent/databinding/MaaDeliveryOrderListItemBinding;)V", "getBinding", "()Lid/anteraja/maa/agent/databinding/MaaDeliveryOrderListItemBinding;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class b extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaDeliveryAdapter f13129a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final mk f13130b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(MaaDeliveryAdapter maaDeliveryAdapter, mk mkVar) {
            super(mkVar.d());
            j.c(mkVar, "binding");
            this.f13129a = maaDeliveryAdapter;
            this.f13130b = mkVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final mk getF13130b() {
            return this.f13130b;
        }
    }
}
