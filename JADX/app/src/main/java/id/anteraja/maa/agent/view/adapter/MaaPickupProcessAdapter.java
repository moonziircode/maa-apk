package id.anteraja.maa.agent.view.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.nq;
import id.anteraja.maa.agent.model.MaaPaket;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.af, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u001b\u001cB#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u001c\u0010\u0013\u001a\u00020\u00142\n\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0012H\u0016J\u001c\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0012H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaPickupProcessAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/MaaPickupProcessAdapter$MaaListItemHolder;", "context", "Landroid/content/Context;", "listPaket", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/MaaPaket;", "processListener", "Lid/anteraja/maa/agent/view/adapter/MaaPickupProcessAdapter$PickupProcessListener;", "(Landroid/content/Context;Ljava/util/List;Lid/anteraja/maa/agent/view/adapter/MaaPickupProcessAdapter$PickupProcessListener;)V", "getContext", "()Landroid/content/Context;", "getListPaket", "()Ljava/util/List;", "getProcessListener", "()Lid/anteraja/maa/agent/view/adapter/MaaPickupProcessAdapter$PickupProcessListener;", "getItemCount", BuildConfig.FLAVOR, "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "MaaListItemHolder", "PickupProcessListener", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaPickupProcessAdapter extends RecyclerView.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f12777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<MaaPaket> f12778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f12779c;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.af$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaPickupProcessAdapter$PickupProcessListener;", BuildConfig.FLAVOR, "onPrintAwbClickListener", BuildConfig.FLAVOR, "paket", "Lid/anteraja/maa/agent/model/MaaPaket;", "onRemarksClickListener", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface b {
        void a(MaaPaket maaPaket);

        void b(MaaPaket maaPaket);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final b getF12779c() {
        return this.f12779c;
    }

    public MaaPickupProcessAdapter(Context context, List<MaaPaket> list, b bVar) {
        j.c(context, "context");
        j.c(list, "listPaket");
        j.c(bVar, "processListener");
        this.f12777a = context;
        this.f12778b = list;
        this.f12779c = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        nq nqVarA = nq.a(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        j.a((Object) nqVarA, "MaaPickupProcessListItem…tInflater, parent, false)");
        return new a(this, nqVarA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f12778b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        j.c(aVar, "holder");
        MaaPaket maaPaket = this.f12778b.get(i);
        FontTextView fontTextView = aVar.getF12781b().h;
        j.a((Object) fontTextView, "binding.tvAwb");
        fontTextView.setText(this.f12777a.getString(b.l.aq, maaPaket.getAwb()));
        FontTextView fontTextView2 = aVar.getF12781b().j;
        j.a((Object) fontTextView2, "binding.tvItem");
        fontTextView2.setText(this.f12777a.getString(b.l.bk, maaPaket.getSender()));
        FontTextView fontTextView3 = aVar.getF12781b().l;
        j.a((Object) fontTextView3, "binding.tvService");
        fontTextView3.setText(this.f12777a.getString(b.l.ba, maaPaket.getType()));
        FontTextView fontTextView4 = aVar.getF12781b().k;
        j.a((Object) fontTextView4, "binding.tvPrice");
        fontTextView4.setText(this.f12777a.getString(b.l.bd, StringUtils.f16651a.d(String.valueOf((int) maaPaket.getPrice()))));
        FontTextView fontTextView5 = aVar.getF12781b().i;
        j.a((Object) fontTextView5, "binding.tvDimension");
        fontTextView5.setText(this.f12777a.getString(b.l.aF, "2", "2", "2", String.valueOf(maaPaket.getWeight())));
        aVar.getF12781b().f11948d.setOnClickListener(new c(maaPaket));
        aVar.getF12781b().f11947c.setOnClickListener(new d(maaPaket));
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.af$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/MaaPickupProcessAdapter$onBindViewHolder$1$1"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaaPaket f12783b;

        c(MaaPaket maaPaket) {
            this.f12783b = maaPaket;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaPickupProcessAdapter.this.getF12779c().a(this.f12783b);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.af$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/MaaPickupProcessAdapter$onBindViewHolder$1$2"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaaPaket f12785b;

        d(MaaPaket maaPaket) {
            this.f12785b = maaPaket;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaPickupProcessAdapter.this.getF12779c().b(this.f12785b);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.af$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaPickupProcessAdapter$MaaListItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/anteraja/maa/agent/databinding/MaaPickupProcessListItemBinding;", "(Lid/anteraja/maa/agent/view/adapter/MaaPickupProcessAdapter;Lid/anteraja/maa/agent/databinding/MaaPickupProcessListItemBinding;)V", "getBinding", "()Lid/anteraja/maa/agent/databinding/MaaPickupProcessListItemBinding;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class a extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaPickupProcessAdapter f12780a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final nq f12781b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MaaPickupProcessAdapter maaPickupProcessAdapter, nq nqVar) {
            super(nqVar.d());
            j.c(nqVar, "binding");
            this.f12780a = maaPickupProcessAdapter;
            this.f12781b = nqVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final nq getF12781b() {
            return this.f12781b;
        }
    }
}
