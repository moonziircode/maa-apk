package id.anteraja.maa.agent.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b.ms;
import id.anteraja.maa.agent.model.MaaDropoffItem;
import id.anteraja.maa.agent.model.request.MaaCreateBizaTaskReqBody;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.au, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u001c\u001dB\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\r\u001a\u00020\u000eH\u0016J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005J\u001c\u0010\u0012\u001a\u00020\u00132\n\u0010\u0014\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u000eH\u0016J\u001c\u0010\u0016\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eH\u0016J\u0014\u0010\u001a\u001a\u00020\u00132\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001e"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/PlatformCreateOrderListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/PlatformCreateOrderListAdapter$ItemHolder;", "tasksList", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/request/MaaCreateBizaTaskReqBody;", "listener", "Lid/anteraja/maa/agent/view/adapter/PlatformCreateOrderListAdapter$InformasiOrderListener;", "(Ljava/util/List;Lid/anteraja/maa/agent/view/adapter/PlatformCreateOrderListAdapter$InformasiOrderListener;)V", "getListener", "()Lid/anteraja/maa/agent/view/adapter/PlatformCreateOrderListAdapter$InformasiOrderListener;", "getTasksList", "()Ljava/util/List;", "getItemCount", BuildConfig.FLAVOR, "isDimensiNull", BuildConfig.FLAVOR, "item", "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "updateListOrder", "newOrder", "InformasiOrderListener", "ItemHolder", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class PlatformCreateOrderListAdapter extends RecyclerView.a<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<MaaCreateBizaTaskReqBody> f12907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f12908b;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.au$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/PlatformCreateOrderListAdapter$InformasiOrderListener;", BuildConfig.FLAVOR, "onDeleteListener", BuildConfig.FLAVOR, "position", BuildConfig.FLAVOR, "onEditListener", "task", "Lid/anteraja/maa/agent/model/request/MaaCreateBizaTaskReqBody;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface a {
        void a(int i);

        void a(int i, MaaCreateBizaTaskReqBody maaCreateBizaTaskReqBody);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getF12908b() {
        return this.f12908b;
    }

    public PlatformCreateOrderListAdapter(List<MaaCreateBizaTaskReqBody> list, a aVar) {
        j.c(list, "tasksList");
        j.c(aVar, "listener");
        this.f12907a = list;
        this.f12908b = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        ms msVarA = ms.a(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        j.a((Object) msVarA, "MaaDropoffListOrderItemB…tInflater, parent, false)");
        return new b(this, msVarA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: getItemCount */
    public int getE() {
        return this.f12907a.size();
    }

    public final void a(List<MaaCreateBizaTaskReqBody> list) {
        j.c(list, "newOrder");
        this.f12907a.clear();
        this.f12907a.addAll(list);
        notifyDataSetChanged();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x017f  */
    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(id.anteraja.maa.agent.view.adapter.PlatformCreateOrderListAdapter.b r13, int r14) {
        /*
            Method dump skipped, instruction units count: 745
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.adapter.PlatformCreateOrderListAdapter.onBindViewHolder(id.anteraja.maa.agent.view.a.au$b, int):void");
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.au$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/PlatformCreateOrderListAdapter$onBindViewHolder$1$1"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f12912b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ MaaCreateBizaTaskReqBody f12913c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ MaaDropoffItem f12914d;
        final /* synthetic */ int e;

        c(b bVar, MaaCreateBizaTaskReqBody maaCreateBizaTaskReqBody, MaaDropoffItem maaDropoffItem, int i) {
            this.f12912b = bVar;
            this.f12913c = maaCreateBizaTaskReqBody;
            this.f12914d = maaDropoffItem;
            this.e = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PlatformCreateOrderListAdapter.this.getF12908b().a(this.e);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.au$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/PlatformCreateOrderListAdapter$onBindViewHolder$1$2"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f12916b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ MaaCreateBizaTaskReqBody f12917c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ MaaDropoffItem f12918d;
        final /* synthetic */ int e;

        d(b bVar, MaaCreateBizaTaskReqBody maaCreateBizaTaskReqBody, MaaDropoffItem maaDropoffItem, int i) {
            this.f12916b = bVar;
            this.f12917c = maaCreateBizaTaskReqBody;
            this.f12918d = maaDropoffItem;
            this.e = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PlatformCreateOrderListAdapter.this.getF12908b().a(this.e, this.f12917c);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.au$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/PlatformCreateOrderListAdapter$ItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/anteraja/maa/agent/databinding/MaaDropoffListOrderItemBinding;", "(Lid/anteraja/maa/agent/view/adapter/PlatformCreateOrderListAdapter;Lid/anteraja/maa/agent/databinding/MaaDropoffListOrderItemBinding;)V", "getBinding", "()Lid/anteraja/maa/agent/databinding/MaaDropoffListOrderItemBinding;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class b extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ PlatformCreateOrderListAdapter f12909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ms f12910b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(PlatformCreateOrderListAdapter platformCreateOrderListAdapter, ms msVar) {
            super(msVar.d());
            j.c(msVar, "binding");
            this.f12909a = platformCreateOrderListAdapter;
            this.f12910b = msVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ms getF12910b() {
            return this.f12910b;
        }
    }

    public final boolean a(MaaCreateBizaTaskReqBody maaCreateBizaTaskReqBody) {
        j.c(maaCreateBizaTaskReqBody, "item");
        return maaCreateBizaTaskReqBody.getItems().get(0).getLength() == null || maaCreateBizaTaskReqBody.getItems().get(0).getWidth() == null || maaCreateBizaTaskReqBody.getItems().get(0).getHeight() == null;
    }
}
