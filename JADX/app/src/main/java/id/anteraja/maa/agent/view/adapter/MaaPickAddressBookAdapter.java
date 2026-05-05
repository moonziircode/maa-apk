package id.anteraja.maa.agent.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.MaaAddress;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ac, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005*+,-.B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0011J\b\u0010\u0019\u001a\u00020\u0013H\u0016J\u0010\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u0013H\u0016J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0018\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0013H\u0016J\u0018\u0010\"\u001a\u00020\u00022\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0013H\u0016J\u0014\u0010&\u001a\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0015J\u0010\u0010'\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u0013H\u0002J\u0006\u0010)\u001a\u00020\u0011R.\u0010\u0006\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007j\n\u0012\u0006\u0012\u0004\u0018\u00010\b`\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006/"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaPickAddressBookAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/MaaPickAddressBookAdapter$ViewHolder;", "listener", "Lid/anteraja/maa/agent/view/adapter/MaaPickAddressBookAdapter$AddressListener;", "(Lid/anteraja/maa/agent/view/adapter/MaaPickAddressBookAdapter$AddressListener;)V", "listAddress", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaAddress;", "Lkotlin/collections/ArrayList;", "getListAddress", "()Ljava/util/ArrayList;", "setListAddress", "(Ljava/util/ArrayList;)V", "getListener", "()Lid/anteraja/maa/agent/view/adapter/MaaPickAddressBookAdapter$AddressListener;", "add", BuildConfig.FLAVOR, "lastSize", BuildConfig.FLAVOR, "newList", BuildConfig.FLAVOR, "isUpdate", BuildConfig.FLAVOR, "addLoading", "getItemCount", "getItemViewType", "position", "getOrderNo", BuildConfig.FLAVOR, "paket", "Lid/anteraja/maa/agent/model/MaaTask;", "onBindViewHolder", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "refresh", "remove", "size", "removeLoading", "AddressListener", "Companion", "LoadingViewHolder", "MaaListItemHolder", "ViewHolder", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaPickAddressBookAdapter extends RecyclerView.a<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f12751a = new b(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<MaaAddress> f12752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f12753c;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ac$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\b"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaPickAddressBookAdapter$AddressListener;", BuildConfig.FLAVOR, "onClickedListener", BuildConfig.FLAVOR, "paket", "Lid/anteraja/maa/agent/model/MaaAddress;", "onDeleteListener", "onEditListener", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface a {
        void a(MaaAddress maaAddress);

        void b(MaaAddress maaAddress);

        void c(MaaAddress maaAddress);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final a getF12753c() {
        return this.f12753c;
    }

    public MaaPickAddressBookAdapter(a aVar) {
        j.c(aVar, "listener");
        this.f12753c = aVar;
        this.f12752b = new ArrayList<>();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ac$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaPickAddressBookAdapter$Companion;", BuildConfig.FLAVOR, "()V", "VIEW_LOADING", BuildConfig.FLAVOR, "VIEW_TASKLIST", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i == 0) {
            View viewInflate = layoutInflaterFrom.inflate(b.g.dn, viewGroup, false);
            j.a((Object) viewInflate, "layoutInflater.inflate(\n…lse\n                    )");
            return new d(this, viewInflate);
        }
        View viewInflate2 = layoutInflaterFrom.inflate(b.g.di, viewGroup, false);
        j.a((Object) viewInflate2, "layoutInflater.inflate(\n…lse\n                    )");
        return new c(this, viewInflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f12752b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemViewType(int position) {
        return this.f12752b.get(position) != null ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(e eVar, int i) {
        j.c(eVar, "holder");
        MaaAddress maaAddress = this.f12752b.get(i);
        if (maaAddress != null) {
            View view = eVar.itemView;
            j.a((Object) view, "holder.itemView");
            ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(b.f.df);
            j.a((Object) constraintLayout, "holder.itemView.clBottomMenu");
            constraintLayout.setVisibility(8);
            View view2 = eVar.itemView;
            j.a((Object) view2, "holder.itemView");
            FontTextView fontTextView = (FontTextView) view2.findViewById(b.f.qJ);
            j.a((Object) fontTextView, "holder.itemView.tvName");
            fontTextView.setText(maaAddress.getName());
            View view3 = eVar.itemView;
            j.a((Object) view3, "holder.itemView");
            FontTextView fontTextView2 = (FontTextView) view3.findViewById(b.f.ry);
            j.a((Object) fontTextView2, "holder.itemView.tvPhone");
            fontTextView2.setText(maaAddress.getPhone());
            View view4 = eVar.itemView;
            j.a((Object) view4, "holder.itemView");
            FontTextView fontTextView3 = (FontTextView) view4.findViewById(b.f.oc);
            j.a((Object) fontTextView3, "holder.itemView.tvAddress");
            fontTextView3.setText(maaAddress.getAddressInfo().getAddress());
            View view5 = eVar.itemView;
            j.a((Object) view5, "holder.itemView");
            ((ConstraintLayout) view5.findViewById(b.f.dW)).setOnClickListener(new f(maaAddress, eVar));
            View view6 = eVar.itemView;
            j.a((Object) view6, "holder.itemView");
            ((FontTextView) view6.findViewById(b.f.pl)).setOnClickListener(new g(maaAddress, eVar));
            View view7 = eVar.itemView;
            j.a((Object) view7, "holder.itemView");
            ((AppCompatImageView) view7.findViewById(b.f.jo)).setOnClickListener(new h(maaAddress, eVar));
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ac$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/MaaPickAddressBookAdapter$onBindViewHolder$1$1$1", "id/anteraja/maa/agent/view/adapter/MaaPickAddressBookAdapter$$special$$inlined$let$lambda$1"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaaAddress f12757b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e f12758c;

        f(MaaAddress maaAddress, e eVar) {
            this.f12757b = maaAddress;
            this.f12758c = eVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaPickAddressBookAdapter.this.getF12753c().a(this.f12757b);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ac$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/MaaPickAddressBookAdapter$onBindViewHolder$1$1$2", "id/anteraja/maa/agent/view/adapter/MaaPickAddressBookAdapter$$special$$inlined$let$lambda$2"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaaAddress f12760b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e f12761c;

        g(MaaAddress maaAddress, e eVar) {
            this.f12760b = maaAddress;
            this.f12761c = eVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaPickAddressBookAdapter.this.getF12753c().b(this.f12760b);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ac$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/MaaPickAddressBookAdapter$onBindViewHolder$1$1$3", "id/anteraja/maa/agent/view/adapter/MaaPickAddressBookAdapter$$special$$inlined$let$lambda$3"}, k = 3, mv = {1, 1, 15})
    static final class h implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaaAddress f12763b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e f12764c;

        h(MaaAddress maaAddress, e eVar) {
            this.f12763b = maaAddress;
            this.f12764c = eVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaPickAddressBookAdapter.this.getF12753c().c(this.f12763b);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ac$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaPickAddressBookAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Landroid/view/View;", "(Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static class e extends RecyclerView.x {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(View view) {
            super(view);
            j.c(view, "binding");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ac$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaPickAddressBookAdapter$MaaListItemHolder;", "Lid/anteraja/maa/agent/view/adapter/MaaPickAddressBookAdapter$ViewHolder;", "itemView", "Landroid/view/View;", "(Lid/anteraja/maa/agent/view/adapter/MaaPickAddressBookAdapter;Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class d extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaPickAddressBookAdapter f12755a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(MaaPickAddressBookAdapter maaPickAddressBookAdapter, View view) {
            super(view);
            j.c(view, "itemView");
            this.f12755a = maaPickAddressBookAdapter;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ac$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaPickAddressBookAdapter$LoadingViewHolder;", "Lid/anteraja/maa/agent/view/adapter/MaaPickAddressBookAdapter$ViewHolder;", "itemView", "Landroid/view/View;", "(Lid/anteraja/maa/agent/view/adapter/MaaPickAddressBookAdapter;Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class c extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaPickAddressBookAdapter f12754a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(MaaPickAddressBookAdapter maaPickAddressBookAdapter, View view) {
            super(view);
            j.c(view, "itemView");
            this.f12754a = maaPickAddressBookAdapter;
        }
    }

    public final void a() {
        this.f12752b.add(null);
        notifyItemInserted(kotlin.collections.j.a((List) this.f12752b));
    }

    public final void a(int i, List<MaaAddress> list, boolean z) {
        j.c(list, "newList");
        if (!z) {
            i = 0;
        }
        int size = list.size();
        while (i < size) {
            this.f12752b.add(list.get(i));
            notifyItemInserted(kotlin.collections.j.a((List) this.f12752b));
            i++;
        }
    }

    public final void b() {
        if (this.f12752b.size() > 0) {
            ArrayList<MaaAddress> arrayList = this.f12752b;
            if (arrayList.get(kotlin.collections.j.a((List) arrayList)) == null) {
                this.f12752b.remove((Object) null);
                notifyItemRemoved(kotlin.collections.j.a((List) this.f12752b));
            }
        }
    }

    public final void a(List<MaaAddress> list) {
        j.c(list, "newList");
        this.f12752b.clear();
        this.f12752b.addAll(list);
        notifyDataSetChanged();
    }
}
