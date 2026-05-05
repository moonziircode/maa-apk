package id.anteraja.maa.agent.view.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b.ow;
import id.anteraja.maa.agent.model.RecipientOrderDetail;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.aw, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002 !B#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0007J\u001c\u0010\u0016\u001a\u00020\u00172\n\u0010\u0018\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0012H\u0016J\u001c\u0010\u001a\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0012H\u0016J\u0014\u0010\u001e\u001a\u00020\u00172\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\""}, d2 = {"Lid/anteraja/maa/agent/view/adapter/RecipientRecycleViewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/RecipientRecycleViewAdapter$ItemHolder;", "context", "Landroid/content/Context;", "list", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/RecipientOrderDetail;", "listener", "Lid/anteraja/maa/agent/view/adapter/RecipientRecycleViewAdapter$ItemListener;", "(Landroid/content/Context;Ljava/util/List;Lid/anteraja/maa/agent/view/adapter/RecipientRecycleViewAdapter$ItemListener;)V", "getContext", "()Landroid/content/Context;", "getList", "()Ljava/util/List;", "getListener", "()Lid/anteraja/maa/agent/view/adapter/RecipientRecycleViewAdapter$ItemListener;", "getItemCount", BuildConfig.FLAVOR, "isPrevDataValid", BuildConfig.FLAVOR, "data", "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "updateListOrder", "newOrder", "ItemHolder", "ItemListener", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class RecipientRecycleViewAdapter extends RecyclerView.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f12926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<RecipientOrderDetail> f12927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f12928c;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.aw$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000e"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/RecipientRecycleViewAdapter$ItemListener;", BuildConfig.FLAVOR, "onDeleteClickedListener", BuildConfig.FLAVOR, "itemList", "Lid/anteraja/maa/agent/model/RecipientOrderDetail;", "position", BuildConfig.FLAVOR, "onItemClickedListener", "onRecipientClickedListener", "onServiceClickedListener", "onWeightChargeClickedListener", "view", "Landroid/view/View;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface b {
        void a(View view);

        void a(RecipientOrderDetail recipientOrderDetail, int i);

        void b(RecipientOrderDetail recipientOrderDetail, int i);

        void c(RecipientOrderDetail recipientOrderDetail, int i);

        void d(RecipientOrderDetail recipientOrderDetail, int i);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final b getF12928c() {
        return this.f12928c;
    }

    public RecipientRecycleViewAdapter(Context context, List<RecipientOrderDetail> list, b bVar) {
        j.c(context, "context");
        j.c(list, "list");
        j.c(bVar, "listener");
        this.f12926a = context;
        this.f12927b = list;
        this.f12928c = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        ow owVarA = ow.a(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        j.a((Object) owVarA, "RecipientItemBinding.inf…tInflater, parent, false)");
        return new a(this, owVarA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: getItemCount */
    public int getE() {
        return this.f12927b.size();
    }

    public final void a(List<RecipientOrderDetail> list) {
        j.c(list, "newOrder");
        this.f12927b.clear();
        this.f12927b.addAll(list);
        notifyDataSetChanged();
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0456  */
    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(id.anteraja.maa.agent.view.adapter.RecipientRecycleViewAdapter.a r25, int r26) {
        /*
            Method dump skipped, instruction units count: 1713
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.adapter.RecipientRecycleViewAdapter.onBindViewHolder(id.anteraja.maa.agent.view.a.aw$a, int):void");
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.aw$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/RecipientRecycleViewAdapter$onBindViewHolder$1$1"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RecipientOrderDetail f12932b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f12933c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f12934d;

        c(RecipientOrderDetail recipientOrderDetail, a aVar, int i) {
            this.f12932b = recipientOrderDetail;
            this.f12933c = aVar;
            this.f12934d = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RecipientRecycleViewAdapter.this.getF12928c().b(this.f12932b, this.f12934d);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.aw$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/RecipientRecycleViewAdapter$onBindViewHolder$1$2"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RecipientOrderDetail f12936b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f12937c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f12938d;

        d(RecipientOrderDetail recipientOrderDetail, a aVar, int i) {
            this.f12936b = recipientOrderDetail;
            this.f12937c = aVar;
            this.f12938d = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RecipientRecycleViewAdapter.this.getF12928c().a(this.f12936b, this.f12938d);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.aw$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/RecipientRecycleViewAdapter$onBindViewHolder$1$3"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RecipientOrderDetail f12940b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f12941c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f12942d;

        e(RecipientOrderDetail recipientOrderDetail, a aVar, int i) {
            this.f12940b = recipientOrderDetail;
            this.f12941c = aVar;
            this.f12942d = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RecipientRecycleViewAdapter.this.getF12928c().b(this.f12940b, this.f12942d);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.aw$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/RecipientRecycleViewAdapter$onBindViewHolder$1$4"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RecipientOrderDetail f12944b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f12945c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f12946d;

        f(RecipientOrderDetail recipientOrderDetail, a aVar, int i) {
            this.f12944b = recipientOrderDetail;
            this.f12945c = aVar;
            this.f12946d = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RecipientRecycleViewAdapter.this.getF12928c().c(this.f12944b, this.f12946d);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.aw$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/RecipientRecycleViewAdapter$onBindViewHolder$1$5"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RecipientOrderDetail f12948b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f12949c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f12950d;

        g(RecipientOrderDetail recipientOrderDetail, a aVar, int i) {
            this.f12948b = recipientOrderDetail;
            this.f12949c = aVar;
            this.f12950d = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RecipientRecycleViewAdapter.this.getF12928c().d(this.f12948b, this.f12950d);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.aw$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/RecipientRecycleViewAdapter$onBindViewHolder$1$6"}, k = 3, mv = {1, 1, 15})
    static final class h implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RecipientOrderDetail f12952b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f12953c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f12954d;

        h(RecipientOrderDetail recipientOrderDetail, a aVar, int i) {
            this.f12952b = recipientOrderDetail;
            this.f12953c = aVar;
            this.f12954d = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            b f12928c = RecipientRecycleViewAdapter.this.getF12928c();
            j.a((Object) view, "it");
            f12928c.a(view);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.aw$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/RecipientRecycleViewAdapter$ItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/anteraja/maa/agent/databinding/RecipientItemBinding;", "(Lid/anteraja/maa/agent/view/adapter/RecipientRecycleViewAdapter;Lid/anteraja/maa/agent/databinding/RecipientItemBinding;)V", "getBinding", "()Lid/anteraja/maa/agent/databinding/RecipientItemBinding;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class a extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecipientRecycleViewAdapter f12929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ow f12930b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(RecipientRecycleViewAdapter recipientRecycleViewAdapter, ow owVar) {
            super(owVar.a());
            j.c(owVar, "binding");
            this.f12929a = recipientRecycleViewAdapter;
            this.f12930b = owVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ow getF12930b() {
            return this.f12930b;
        }
    }
}
