package id.anteraja.maa.agent.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b.os;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.printer.MaaPrinterDevice;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.as, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002$%B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u001c\u0010\u0018\u001a\u00020\u00192\n\u0010\u001a\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0017H\u0016J\u001c\u0010\u001c\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0017H\u0016J\u000e\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u0007J\u001e\u0010\"\u001a\u00020\u00192\u0016\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR*\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006&"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/PairedBtAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/PairedBtAdapter$MaaPairedBtItemHolder;", "listener", "Lid/anteraja/maa/agent/view/adapter/PairedBtAdapter$PairedBtListener;", "(Lid/anteraja/maa/agent/view/adapter/PairedBtAdapter$PairedBtListener;)V", "defPrinterAddress", BuildConfig.FLAVOR, "getDefPrinterAddress", "()Ljava/lang/String;", "setDefPrinterAddress", "(Ljava/lang/String;)V", "list", "Ljava/util/ArrayList;", "Lid/anteraja/printer/MaaPrinterDevice;", "Lkotlin/collections/ArrayList;", "getList", "()Ljava/util/ArrayList;", "setList", "(Ljava/util/ArrayList;)V", "getListener", "()Lid/anteraja/maa/agent/view/adapter/PairedBtAdapter$PairedBtListener;", "getItemCount", BuildConfig.FLAVOR, "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "setDefPrinter", "address", "update", "newList", "MaaPairedBtItemHolder", "PairedBtListener", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class PairedBtAdapter extends RecyclerView.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<MaaPrinterDevice> f12885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f12886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f12887c;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.as$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/PairedBtAdapter$PairedBtListener;", BuildConfig.FLAVOR, "onClickedListener", BuildConfig.FLAVOR, "device", "Lid/anteraja/printer/MaaPrinterDevice;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface b {
        void a(MaaPrinterDevice maaPrinterDevice);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final b getF12887c() {
        return this.f12887c;
    }

    public PairedBtAdapter(b bVar) {
        j.c(bVar, "listener");
        this.f12887c = bVar;
        this.f12885a = new ArrayList<>();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        os osVarA = os.a(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        j.a((Object) osVarA, "PrinterDevicesItemBindin…tInflater, parent, false)");
        return new a(this, osVarA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f12885a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        j.c(aVar, "holder");
        MaaPrinterDevice maaPrinterDevice = this.f12885a.get(i);
        j.a((Object) maaPrinterDevice, "list[position]");
        MaaPrinterDevice maaPrinterDevice2 = maaPrinterDevice;
        FontTextView fontTextView = aVar.getF12889b().e;
        j.a((Object) fontTextView, "binding.tvDeviceName");
        fontTextView.setText(maaPrinterDevice2.getAddress());
        FontTextView fontTextView2 = aVar.getF12889b().f;
        j.a((Object) fontTextView2, "binding.tvStatus");
        fontTextView2.setVisibility(0);
        if (j.a((Object) this.f12886b, (Object) maaPrinterDevice2.getAddress())) {
            FontTextView fontTextView3 = aVar.getF12889b().f11980d;
            j.a((Object) fontTextView3, "binding.tvAction");
            fontTextView3.setText("Putuskan");
            FontTextView fontTextView4 = aVar.getF12889b().f;
            j.a((Object) fontTextView4, "binding.tvStatus");
            fontTextView4.setText("Terhubung");
        } else {
            FontTextView fontTextView5 = aVar.getF12889b().f11980d;
            j.a((Object) fontTextView5, "binding.tvAction");
            fontTextView5.setText("Hubungkan");
            FontTextView fontTextView6 = aVar.getF12889b().f;
            j.a((Object) fontTextView6, "binding.tvStatus");
            fontTextView6.setText("Tidak Terhubung");
        }
        aVar.getF12889b().f11980d.setOnClickListener(new c(maaPrinterDevice2));
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.as$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/PairedBtAdapter$onBindViewHolder$1$1"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaaPrinterDevice f12891b;

        c(MaaPrinterDevice maaPrinterDevice) {
            this.f12891b = maaPrinterDevice;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PairedBtAdapter.this.getF12887c().a(this.f12891b);
        }
    }

    public final void a(String str) {
        j.c(str, "address");
        this.f12886b = str;
    }

    public final void a(ArrayList<MaaPrinterDevice> arrayList) {
        j.c(arrayList, "newList");
        this.f12885a.clear();
        this.f12885a.addAll(arrayList);
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.as$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/PairedBtAdapter$MaaPairedBtItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/anteraja/maa/agent/databinding/PrinterDevicesItemBinding;", "(Lid/anteraja/maa/agent/view/adapter/PairedBtAdapter;Lid/anteraja/maa/agent/databinding/PrinterDevicesItemBinding;)V", "getBinding", "()Lid/anteraja/maa/agent/databinding/PrinterDevicesItemBinding;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class a extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ PairedBtAdapter f12888a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final os f12889b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(PairedBtAdapter pairedBtAdapter, os osVar) {
            super(osVar.a());
            j.c(osVar, "binding");
            this.f12888a = pairedBtAdapter;
            this.f12889b = osVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final os getF12889b() {
            return this.f12889b;
        }
    }
}
