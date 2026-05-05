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
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.h, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002 !B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\bJ\u0006\u0010\u0013\u001a\u00020\u0011J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u001c\u0010\u0016\u001a\u00020\u00112\n\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0015H\u0016J\u001c\u0010\u0019\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0015H\u0016J\u000e\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001fR*\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\""}, d2 = {"Lid/anteraja/maa/agent/view/adapter/DiscoveredBtAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/DiscoveredBtAdapter$DiscoveredBtItemHolder;", "listener", "Lid/anteraja/maa/agent/view/adapter/DiscoveredBtAdapter$DiscoveredBtListener;", "(Lid/anteraja/maa/agent/view/adapter/DiscoveredBtAdapter$DiscoveredBtListener;)V", "list", "Ljava/util/ArrayList;", "Lid/anteraja/printer/MaaPrinterDevice;", "Lkotlin/collections/ArrayList;", "getList", "()Ljava/util/ArrayList;", "setList", "(Ljava/util/ArrayList;)V", "getListener", "()Lid/anteraja/maa/agent/view/adapter/DiscoveredBtAdapter$DiscoveredBtListener;", "add", BuildConfig.FLAVOR, "newItem", "clear", "getItemCount", BuildConfig.FLAVOR, "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "remove", "deviceAddress", BuildConfig.FLAVOR, "DiscoveredBtItemHolder", "DiscoveredBtListener", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class DiscoveredBtAdapter extends RecyclerView.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<MaaPrinterDevice> f13055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f13056b;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.h$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/DiscoveredBtAdapter$DiscoveredBtListener;", BuildConfig.FLAVOR, "onClickedListener", BuildConfig.FLAVOR, "device", "Lid/anteraja/printer/MaaPrinterDevice;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface b {
        void a(MaaPrinterDevice maaPrinterDevice);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final b getF13056b() {
        return this.f13056b;
    }

    public DiscoveredBtAdapter(b bVar) {
        j.c(bVar, "listener");
        this.f13056b = bVar;
        this.f13055a = new ArrayList<>();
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
        return this.f13055a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        j.c(aVar, "holder");
        MaaPrinterDevice maaPrinterDevice = this.f13055a.get(i);
        j.a((Object) maaPrinterDevice, "list[position]");
        MaaPrinterDevice maaPrinterDevice2 = maaPrinterDevice;
        FontTextView fontTextView = aVar.getF13058b().e;
        j.a((Object) fontTextView, "binding.tvDeviceName");
        fontTextView.setText(maaPrinterDevice2.getAddress());
        FontTextView fontTextView2 = aVar.getF13058b().f11980d;
        j.a((Object) fontTextView2, "binding.tvAction");
        fontTextView2.setText("Hubungkan");
        FontTextView fontTextView3 = aVar.getF13058b().f;
        j.a((Object) fontTextView3, "binding.tvStatus");
        fontTextView3.setVisibility(8);
        aVar.getF13058b().f11980d.setOnClickListener(new c(maaPrinterDevice2));
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.h$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/DiscoveredBtAdapter$onBindViewHolder$1$1"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaaPrinterDevice f13060b;

        c(MaaPrinterDevice maaPrinterDevice) {
            this.f13060b = maaPrinterDevice;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            DiscoveredBtAdapter.this.getF13056b().a(this.f13060b);
        }
    }

    public final void a(MaaPrinterDevice maaPrinterDevice) {
        j.c(maaPrinterDevice, "newItem");
        Iterator<MaaPrinterDevice> it = this.f13055a.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (j.a((Object) it.next().getAddress(), (Object) maaPrinterDevice.getAddress())) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            this.f13055a.add(maaPrinterDevice);
            notifyItemInserted(kotlin.collections.j.a((List) this.f13055a));
        }
    }

    public final void a(String str) {
        j.c(str, "deviceAddress");
        Iterator<MaaPrinterDevice> it = this.f13055a.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (j.a((Object) it.next().getAddress(), (Object) str)) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            this.f13055a.remove(i);
            notifyItemRemoved(i);
        }
    }

    public final void a() {
        this.f13055a.clear();
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.h$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/DiscoveredBtAdapter$DiscoveredBtItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/anteraja/maa/agent/databinding/PrinterDevicesItemBinding;", "(Lid/anteraja/maa/agent/view/adapter/DiscoveredBtAdapter;Lid/anteraja/maa/agent/databinding/PrinterDevicesItemBinding;)V", "getBinding", "()Lid/anteraja/maa/agent/databinding/PrinterDevicesItemBinding;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class a extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DiscoveredBtAdapter f13057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final os f13058b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(DiscoveredBtAdapter discoveredBtAdapter, os osVar) {
            super(osVar.a());
            j.c(osVar, "binding");
            this.f13057a = discoveredBtAdapter;
            this.f13058b = osVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final os getF13058b() {
            return this.f13058b;
        }
    }
}
