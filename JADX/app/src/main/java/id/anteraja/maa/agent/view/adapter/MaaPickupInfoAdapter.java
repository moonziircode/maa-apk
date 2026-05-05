package id.anteraja.maa.agent.view.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.nm;
import id.anteraja.maa.agent.model.MaaPaket;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ad, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0017B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\b\u0010\r\u001a\u00020\u000eH\u0016J\u001c\u0010\u000f\u001a\u00020\u00102\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000eH\u0016J\u001c\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000eH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaPickupInfoAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/MaaPickupInfoAdapter$MaaListItemHolder;", "context", "Landroid/content/Context;", "listPaket", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/MaaPaket;", "(Landroid/content/Context;Ljava/util/List;)V", "getContext", "()Landroid/content/Context;", "getListPaket", "()Ljava/util/List;", "getItemCount", BuildConfig.FLAVOR, "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "MaaListItemHolder", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaPickupInfoAdapter extends RecyclerView.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f12765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<MaaPaket> f12766b;

    public MaaPickupInfoAdapter(Context context, List<MaaPaket> list) {
        j.c(context, "context");
        j.c(list, "listPaket");
        this.f12765a = context;
        this.f12766b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        nm nmVarA = nm.a(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        j.a((Object) nmVarA, "MaaPickupInfoListItemBin…tInflater, parent, false)");
        return new a(this, nmVarA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f12766b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        j.c(aVar, "holder");
        MaaPaket maaPaket = this.f12766b.get(i);
        FontTextView fontTextView = aVar.getF12768b().f;
        j.a((Object) fontTextView, "binding.tvAwb");
        fontTextView.setText(this.f12765a.getString(b.l.aq, maaPaket.getAwb()));
        FontTextView fontTextView2 = aVar.getF12768b().h;
        j.a((Object) fontTextView2, "binding.tvItem");
        fontTextView2.setText(this.f12765a.getString(b.l.bk, maaPaket.getSender()));
        FontTextView fontTextView3 = aVar.getF12768b().j;
        j.a((Object) fontTextView3, "binding.tvService");
        fontTextView3.setText(this.f12765a.getString(b.l.ba, maaPaket.getType()));
        FontTextView fontTextView4 = aVar.getF12768b().i;
        j.a((Object) fontTextView4, "binding.tvPrice");
        fontTextView4.setText(this.f12765a.getString(b.l.bd, StringUtils.f16651a.d(String.valueOf((int) maaPaket.getPrice()))));
        FontTextView fontTextView5 = aVar.getF12768b().g;
        j.a((Object) fontTextView5, "binding.tvDimension");
        fontTextView5.setText(this.f12765a.getString(b.l.aF, "2", "2", "2", String.valueOf(maaPaket.getWeight())));
        View view = aVar.getF12768b().e;
        j.a((Object) view, "binding.line");
        view.setVisibility(i == kotlin.collections.j.a((List) this.f12766b) ? 8 : 0);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ad$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaPickupInfoAdapter$MaaListItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/anteraja/maa/agent/databinding/MaaPickupInfoListItemBinding;", "(Lid/anteraja/maa/agent/view/adapter/MaaPickupInfoAdapter;Lid/anteraja/maa/agent/databinding/MaaPickupInfoListItemBinding;)V", "getBinding", "()Lid/anteraja/maa/agent/databinding/MaaPickupInfoListItemBinding;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class a extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaPickupInfoAdapter f12767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final nm f12768b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MaaPickupInfoAdapter maaPickupInfoAdapter, nm nmVar) {
            super(nmVar.d());
            j.c(nmVar, "binding");
            this.f12767a = maaPickupInfoAdapter;
            this.f12768b = nmVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final nm getF12768b() {
            return this.f12768b;
        }
    }
}
