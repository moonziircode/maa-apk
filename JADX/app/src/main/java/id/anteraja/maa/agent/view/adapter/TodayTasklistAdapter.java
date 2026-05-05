package id.anteraja.maa.agent.view.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ag;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.gd;
import id.anteraja.maa.agent.model.DropoffTask;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ba, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002,-B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u001c\u0010\u001a\u001a\u00020\u001b2\n\u0010\u001c\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0019H\u0016J\u001c\u0010\u001e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0019H\u0016J\u0014\u0010\"\u001a\u00020\u001b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00100$J\u0018\u0010%\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0010H\u0002J\u0014\u0010)\u001a\u00020\u001b2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00100+R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR*\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006."}, d2 = {"Lid/anteraja/maa/agent/view/adapter/TodayTasklistAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/TodayTasklistAdapter$MaaListItemHolder;", "mContext", "Landroid/content/Context;", "viewOptions", BuildConfig.FLAVOR, "listener", "Lid/anteraja/maa/agent/view/adapter/TodayTasklistAdapter$ItemListListener;", "(Landroid/content/Context;ZLid/anteraja/maa/agent/view/adapter/TodayTasklistAdapter$ItemListListener;)V", "getListener", "()Lid/anteraja/maa/agent/view/adapter/TodayTasklistAdapter$ItemListListener;", "getMContext", "()Landroid/content/Context;", "mTaskList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/DropoffTask;", "Lkotlin/collections/ArrayList;", "getMTaskList", "()Ljava/util/ArrayList;", "setMTaskList", "(Ljava/util/ArrayList;)V", "getViewOptions", "()Z", "getItemCount", BuildConfig.FLAVOR, "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "refresh", "tasks", BuildConfig.FLAVOR, "showPopupMenu", "anchor", "Landroid/view/View;", "task", "updateListOrder", "newTask", BuildConfig.FLAVOR, "ItemListListener", "MaaListItemHolder", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class TodayTasklistAdapter extends RecyclerView.a<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<DropoffTask> f12990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f12991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f12992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f12993d;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ba$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\n"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/TodayTasklistAdapter$ItemListListener;", BuildConfig.FLAVOR, "onDelete", BuildConfig.FLAVOR, "task", "Lid/anteraja/maa/agent/model/DropoffTask;", "onDownloadPdf", "onPay", "onPrintAwb", "onSendEmail", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface a {
        void a(DropoffTask dropoffTask);

        void b(DropoffTask dropoffTask);

        void c(DropoffTask dropoffTask);

        void d(DropoffTask dropoffTask);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getF12993d() {
        return this.f12993d;
    }

    public TodayTasklistAdapter(Context context, boolean z, a aVar) {
        j.c(context, "mContext");
        j.c(aVar, "listener");
        this.f12991b = context;
        this.f12992c = z;
        this.f12993d = aVar;
        this.f12990a = new ArrayList<>();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        gd gdVarA = gd.a(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        j.a((Object) gdVarA, "DropoffTaskChildItemBind…tInflater, parent, false)");
        return new b(this, gdVarA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f12990a.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x009b  */
    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(id.anteraja.maa.agent.view.adapter.TodayTasklistAdapter.b r19, int r20) {
        /*
            Method dump skipped, instruction units count: 938
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.adapter.TodayTasklistAdapter.onBindViewHolder(id.anteraja.maa.agent.view.a.ba$b, int):void");
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ba$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "view", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/TodayTasklistAdapter$onBindViewHolder$1$3"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f12997b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DropoffTask f12998c;

        c(b bVar, DropoffTask dropoffTask) {
            this.f12997b = bVar;
            this.f12998c = dropoffTask;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TodayTasklistAdapter todayTasklistAdapter = TodayTasklistAdapter.this;
            j.a((Object) view, "view");
            todayTasklistAdapter.a(view, this.f12998c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(View view, DropoffTask dropoffTask) {
        ag agVar = new ag(view.getContext(), view, 0, 0, b.m.f11220b);
        agVar.a(b.h.f11210a);
        agVar.c();
        Menu menuA = agVar.a();
        j.a((Object) menuA, "popup.menu");
        boolean zA = j.a((Object) dropoffTask.getPaymentStatus(), (Object) "NOT_PAID");
        MenuItem menuItemFindItem = menuA.findItem(b.f.A);
        j.a((Object) menuItemFindItem, "menu.findItem(R.id.action_delete)");
        menuItemFindItem.setVisible(zA);
        MenuItem menuItemFindItem2 = menuA.findItem(b.f.O);
        j.a((Object) menuItemFindItem2, "menu.findItem(R.id.action_payment)");
        menuItemFindItem2.setVisible(zA);
        MenuItem menuItemFindItem3 = menuA.findItem(b.f.X);
        j.a((Object) menuItemFindItem3, "menu.findItem(R.id.action_print_pdf)");
        menuItemFindItem3.setVisible(!zA);
        MenuItem menuItemFindItem4 = menuA.findItem(b.f.W);
        j.a((Object) menuItemFindItem4, "menu.findItem(R.id.action_print_awb)");
        menuItemFindItem4.setVisible(!zA);
        agVar.a(new d(dropoffTask));
        agVar.c();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ba$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/MenuItem;", "kotlin.jvm.PlatformType", "onMenuItemClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements ag.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DropoffTask f13000b;

        d(DropoffTask dropoffTask) {
            this.f13000b = dropoffTask;
        }

        @Override // androidx.appcompat.widget.ag.b
        public final boolean a(MenuItem menuItem) {
            j.a((Object) menuItem, "it");
            int itemId = menuItem.getItemId();
            if (itemId == b.f.A) {
                TodayTasklistAdapter.this.getF12993d().a(this.f13000b);
                return true;
            }
            if (itemId == b.f.O) {
                TodayTasklistAdapter.this.getF12993d().b(this.f13000b);
                return true;
            }
            if (itemId == b.f.X) {
                TodayTasklistAdapter.this.getF12993d().c(this.f13000b);
                return true;
            }
            if (itemId != b.f.W) {
                return false;
            }
            TodayTasklistAdapter.this.getF12993d().d(this.f13000b);
            return true;
        }
    }

    public final void a(List<DropoffTask> list) {
        j.c(list, "tasks");
        this.f12990a.clear();
        this.f12990a.addAll(list);
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ba$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/TodayTasklistAdapter$MaaListItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/anteraja/maa/agent/databinding/DropoffTaskChildItemBinding;", "(Lid/anteraja/maa/agent/view/adapter/TodayTasklistAdapter;Lid/anteraja/maa/agent/databinding/DropoffTaskChildItemBinding;)V", "getBinding", "()Lid/anteraja/maa/agent/databinding/DropoffTaskChildItemBinding;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class b extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TodayTasklistAdapter f12994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final gd f12995b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(TodayTasklistAdapter todayTasklistAdapter, gd gdVar) {
            super(gdVar.a());
            j.c(gdVar, "binding");
            this.f12994a = todayTasklistAdapter;
            this.f12995b = gdVar;
        }
    }
}
