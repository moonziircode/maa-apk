package id.anteraja.maa.agent.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b.ns;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.printer.MaaPrinterDevice;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ab, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u001c\u001dB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u001c\u0010\u0012\u001a\u00020\u00132\n\u0010\u0014\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0011H\u0016J\u001c\u0010\u0016\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0011H\u0016J\u001e\u0010\u001a\u001a\u00020\u00132\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tR*\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001e"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaPairedBtAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/MaaPairedBtAdapter$MaaPairedBtItemHolder;", "listener", "Lid/anteraja/maa/agent/view/adapter/MaaPairedBtAdapter$PairedBtListener;", "(Lid/anteraja/maa/agent/view/adapter/MaaPairedBtAdapter$PairedBtListener;)V", "list", "Ljava/util/ArrayList;", "Lid/anteraja/printer/MaaPrinterDevice;", "Lkotlin/collections/ArrayList;", "getList", "()Ljava/util/ArrayList;", "setList", "(Ljava/util/ArrayList;)V", "getListener", "()Lid/anteraja/maa/agent/view/adapter/MaaPairedBtAdapter$PairedBtListener;", "getItemCount", BuildConfig.FLAVOR, "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "update", "newList", "MaaPairedBtItemHolder", "PairedBtListener", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaPairedBtAdapter extends RecyclerView.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<MaaPrinterDevice> f12745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f12746b;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ab$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaPairedBtAdapter$PairedBtListener;", BuildConfig.FLAVOR, "onClickedListener", BuildConfig.FLAVOR, "device", "Lid/anteraja/printer/MaaPrinterDevice;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface b {
        void a(MaaPrinterDevice maaPrinterDevice);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final b getF12746b() {
        return this.f12746b;
    }

    public MaaPairedBtAdapter(b bVar) {
        j.c(bVar, "listener");
        this.f12746b = bVar;
        this.f12745a = new ArrayList<>();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        ns nsVarA = ns.a(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        j.a((Object) nsVarA, "MaaPrinterDeviceListBind…tInflater, parent, false)");
        return new a(this, nsVarA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f12745a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        j.c(aVar, "holder");
        MaaPrinterDevice maaPrinterDevice = this.f12745a.get(i);
        j.a((Object) maaPrinterDevice, "list[position]");
        MaaPrinterDevice maaPrinterDevice2 = maaPrinterDevice;
        FontTextView fontTextView = aVar.getF12748b().f11950d;
        j.a((Object) fontTextView, "binding.tvDeviceName");
        fontTextView.setText(maaPrinterDevice2.getAddress());
        aVar.getF12748b().f11949c.setOnClickListener(new c(maaPrinterDevice2));
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ab$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/MaaPairedBtAdapter$onBindViewHolder$1$1"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaaPrinterDevice f12750b;

        c(MaaPrinterDevice maaPrinterDevice) {
            this.f12750b = maaPrinterDevice;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaPairedBtAdapter.this.getF12746b().a(this.f12750b);
        }
    }

    public final void a(ArrayList<MaaPrinterDevice> arrayList) {
        j.c(arrayList, "newList");
        this.f12745a.clear();
        this.f12745a.addAll(arrayList);
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ab$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaPairedBtAdapter$MaaPairedBtItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/anteraja/maa/agent/databinding/MaaPrinterDeviceListBinding;", "(Lid/anteraja/maa/agent/view/adapter/MaaPairedBtAdapter;Lid/anteraja/maa/agent/databinding/MaaPrinterDeviceListBinding;)V", "getBinding", "()Lid/anteraja/maa/agent/databinding/MaaPrinterDeviceListBinding;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class a extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaPairedBtAdapter f12747a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ns f12748b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MaaPairedBtAdapter maaPairedBtAdapter, ns nsVar) {
            super(nsVar.d());
            j.c(nsVar, "binding");
            this.f12747a = maaPairedBtAdapter;
            this.f12748b = nsVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ns getF12748b() {
            return this.f12748b;
        }
    }
}
