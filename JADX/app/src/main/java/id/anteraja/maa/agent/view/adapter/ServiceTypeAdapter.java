package id.anteraja.maa.agent.view.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.MaaTariff;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ay, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005\u001f !\"#B/\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\b\u0010\u0014\u001a\u00020\u000fH\u0016J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u000fH\u0016J\u0018\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000fH\u0016J\u001e\u0010\u001d\u001a\u00020\u00162\u0016\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006$"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/ServiceTypeAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/ServiceTypeAdapter$ViewHolder;", "context", "Landroid/content/Context;", "services", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTariff;", "Lkotlin/collections/ArrayList;", "listener", "Lid/anteraja/maa/agent/view/adapter/ServiceTypeAdapter$ServiceListener;", "(Landroid/content/Context;Ljava/util/ArrayList;Lid/anteraja/maa/agent/view/adapter/ServiceTypeAdapter$ServiceListener;)V", "getContext", "()Landroid/content/Context;", "selectedPosition", BuildConfig.FLAVOR, "getServices", "()Ljava/util/ArrayList;", "setServices", "(Ljava/util/ArrayList;)V", "getItemCount", "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "updateRates", "rates", "Companion", "ServiceListener", "ServiceTypeItemHolder", "ViewHolder", "ViewHolderLoading", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class ServiceTypeAdapter extends RecyclerView.a<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f12960a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f12961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f12962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayList<MaaTariff> f12963d;
    private final b e;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ay$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/ServiceTypeAdapter$ServiceListener;", BuildConfig.FLAVOR, "onSelectDisableDuration", BuildConfig.FLAVOR, "onSelectDuration", "rate", "Lid/anteraja/maa/agent/model/MaaTariff;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface b {
        void a();

        void a(MaaTariff maaTariff);
    }

    public ServiceTypeAdapter(Context context, ArrayList<MaaTariff> arrayList, b bVar) {
        j.c(context, "context");
        j.c(arrayList, "services");
        this.f12962c = context;
        this.f12963d = arrayList;
        this.e = bVar;
        this.f12961b = -1;
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ay$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/ServiceTypeAdapter$Companion;", BuildConfig.FLAVOR, "()V", "VIEW_LOADING", BuildConfig.FLAVOR, "VIEW_SERVICE", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f12963d.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0104  */
    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(id.anteraja.maa.agent.view.adapter.ServiceTypeAdapter.d r11, int r12) {
        /*
            Method dump skipped, instruction units count: 586
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.adapter.ServiceTypeAdapter.onBindViewHolder(id.anteraja.maa.agent.view.a.ay$d, int):void");
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ay$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/ServiceTypeAdapter$onBindViewHolder$1$1"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f12967b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ MaaTariff f12968c;

        f(d dVar, MaaTariff maaTariff) {
            this.f12967b = dVar;
            this.f12968c = maaTariff;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            b bVar = ServiceTypeAdapter.this.e;
            if (bVar != null) {
                bVar.a();
            }
            ServiceTypeAdapter serviceTypeAdapter = ServiceTypeAdapter.this;
            serviceTypeAdapter.notifyItemChanged(serviceTypeAdapter.f12961b);
            ServiceTypeAdapter serviceTypeAdapter2 = ServiceTypeAdapter.this;
            serviceTypeAdapter2.notifyItemChanged(serviceTypeAdapter2.f12961b);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ay$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/ServiceTypeAdapter$onBindViewHolder$1$2"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f12970b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ MaaTariff f12971c;

        g(d dVar, MaaTariff maaTariff) {
            this.f12970b = dVar;
            this.f12971c = maaTariff;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            b bVar = ServiceTypeAdapter.this.e;
            if (bVar != null) {
                bVar.a();
            }
            ServiceTypeAdapter serviceTypeAdapter = ServiceTypeAdapter.this;
            serviceTypeAdapter.notifyItemChanged(serviceTypeAdapter.f12961b);
            ServiceTypeAdapter serviceTypeAdapter2 = ServiceTypeAdapter.this;
            serviceTypeAdapter2.notifyItemChanged(serviceTypeAdapter2.f12961b);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ay$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/ServiceTypeAdapter$onBindViewHolder$1$3"}, k = 3, mv = {1, 1, 15})
    static final class h implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f12972a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ServiceTypeAdapter f12973b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d f12974c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ MaaTariff f12975d;

        h(c cVar, ServiceTypeAdapter serviceTypeAdapter, d dVar, MaaTariff maaTariff) {
            this.f12972a = cVar;
            this.f12973b = serviceTypeAdapter;
            this.f12974c = dVar;
            this.f12975d = maaTariff;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            b bVar = this.f12973b.e;
            if (bVar != null) {
                bVar.a(this.f12975d);
            }
            ServiceTypeAdapter serviceTypeAdapter = this.f12973b;
            serviceTypeAdapter.notifyItemChanged(serviceTypeAdapter.f12961b);
            this.f12973b.f12961b = this.f12972a.getAdapterPosition();
            ServiceTypeAdapter serviceTypeAdapter2 = this.f12973b;
            serviceTypeAdapter2.notifyItemChanged(serviceTypeAdapter2.f12961b);
        }
    }

    public final void a(ArrayList<MaaTariff> arrayList) {
        j.c(arrayList, "rates");
        this.f12963d.clear();
        this.f12963d.addAll(arrayList);
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ay$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/ServiceTypeAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static class d extends RecyclerView.x {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(View view) {
            super(view);
            j.c(view, "itemView");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ay$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/ServiceTypeAdapter$ViewHolderLoading;", "Lid/anteraja/maa/agent/view/adapter/ServiceTypeAdapter$ViewHolder;", "itemView", "Landroid/view/View;", "(Lid/anteraja/maa/agent/view/adapter/ServiceTypeAdapter;Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class e extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ServiceTypeAdapter f12965a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ServiceTypeAdapter serviceTypeAdapter, View view) {
            super(view);
            j.c(view, "itemView");
            this.f12965a = serviceTypeAdapter;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ay$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/ServiceTypeAdapter$ServiceTypeItemHolder;", "Lid/anteraja/maa/agent/view/adapter/ServiceTypeAdapter$ViewHolder;", "itemView", "Landroid/view/View;", "(Lid/anteraja/maa/agent/view/adapter/ServiceTypeAdapter;Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class c extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ServiceTypeAdapter f12964a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ServiceTypeAdapter serviceTypeAdapter, View view) {
            super(view);
            j.c(view, "itemView");
            this.f12964a = serviceTypeAdapter;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public d onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i == 0) {
            View viewInflate = layoutInflaterFrom.inflate(b.g.ee, viewGroup, false);
            j.a((Object) viewInflate, "layoutInflater.inflate(R…type_item, parent, false)");
            return new c(this, viewInflate);
        }
        View viewInflate2 = layoutInflaterFrom.inflate(b.g.di, viewGroup, false);
        j.a((Object) viewInflate2, "layoutInflater.inflate(\n…lse\n                    )");
        return new e(this, viewInflate2);
    }
}
