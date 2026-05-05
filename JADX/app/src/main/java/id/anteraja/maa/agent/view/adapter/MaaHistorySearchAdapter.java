package id.anteraja.maa.agent.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b.mu;
import id.anteraja.maa.agent.model.MaaPaket;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.z, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u001a\u001bB\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\r\u001a\u00020\u000eH\u0016J\u001c\u0010\u000f\u001a\u00020\u00102\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000eH\u0016J\u001c\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000eH\u0016J\u0014\u0010\u0017\u001a\u00020\u00102\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001c"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaHistorySearchAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/MaaHistorySearchAdapter$MaaListItemHolder;", "listPaket", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/MaaPaket;", "listener", "Lid/anteraja/maa/agent/view/adapter/MaaHistorySearchAdapter$ItemListener;", "(Ljava/util/List;Lid/anteraja/maa/agent/view/adapter/MaaHistorySearchAdapter$ItemListener;)V", "getListPaket", "()Ljava/util/List;", "getListener", "()Lid/anteraja/maa/agent/view/adapter/MaaHistorySearchAdapter$ItemListener;", "getItemCount", BuildConfig.FLAVOR, "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "update", "newList", BuildConfig.FLAVOR, "ItemListener", "MaaListItemHolder", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaHistorySearchAdapter extends RecyclerView.a<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<MaaPaket> f13217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f13218b;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.z$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaHistorySearchAdapter$ItemListener;", BuildConfig.FLAVOR, "onClickedListener", BuildConfig.FLAVOR, "paket", "Lid/anteraja/maa/agent/model/MaaPaket;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface a {
        void a(MaaPaket maaPaket);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getF13218b() {
        return this.f13218b;
    }

    public MaaHistorySearchAdapter(List<MaaPaket> list, a aVar) {
        j.c(list, "listPaket");
        j.c(aVar, "listener");
        this.f13217a = list;
        this.f13218b = aVar;
    }

    public final void a(List<MaaPaket> list) {
        j.c(list, "newList");
        this.f13217a.clear();
        this.f13217a.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        mu muVarA = mu.a(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        j.a((Object) muVarA, "MaaDropoffTaskListItemBi…outInflater,parent,false)");
        return new b(this, muVarA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f13217a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i) {
        j.c(bVar, "holder");
        MaaPaket maaPaket = this.f13217a.get(i);
        FontTextView fontTextView = bVar.getF13220b().l;
        j.a((Object) fontTextView, "holder.binding.tvStatus");
        fontTextView.setText(maaPaket.getStatus());
        FontTextView fontTextView2 = bVar.getF13220b().h;
        j.a((Object) fontTextView2, "holder.binding.tvAwb");
        fontTextView2.setText(maaPaket.getAwb());
        FontTextView fontTextView3 = bVar.getF13220b().j;
        j.a((Object) fontTextView3, "holder.binding.tvRecipient");
        fontTextView3.setText(maaPaket.getRecipient());
        FontTextView fontTextView4 = bVar.getF13220b().k;
        j.a((Object) fontTextView4, "holder.binding.tvRecipientPhone");
        fontTextView4.setText(maaPaket.getRecipientAddress());
        bVar.getF13220b().e.setOnClickListener(new c(bVar, maaPaket));
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.z$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/MaaHistorySearchAdapter$onBindViewHolder$1$1"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f13222b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ MaaPaket f13223c;

        c(b bVar, MaaPaket maaPaket) {
            this.f13222b = bVar;
            this.f13223c = maaPaket;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaHistorySearchAdapter.this.getF13218b().a(this.f13223c);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.z$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaHistorySearchAdapter$MaaListItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/anteraja/maa/agent/databinding/MaaDropoffTaskListItemBinding;", "(Lid/anteraja/maa/agent/view/adapter/MaaHistorySearchAdapter;Lid/anteraja/maa/agent/databinding/MaaDropoffTaskListItemBinding;)V", "getBinding", "()Lid/anteraja/maa/agent/databinding/MaaDropoffTaskListItemBinding;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class b extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaHistorySearchAdapter f13219a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final mu f13220b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(MaaHistorySearchAdapter maaHistorySearchAdapter, mu muVar) {
            super(muVar.d());
            j.c(muVar, "binding");
            this.f13219a = maaHistorySearchAdapter;
            this.f13220b = muVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final mu getF13220b() {
            return this.f13220b;
        }
    }
}
