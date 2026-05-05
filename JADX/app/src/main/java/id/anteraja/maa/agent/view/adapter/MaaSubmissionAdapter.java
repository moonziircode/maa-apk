package id.anteraja.maa.agent.view.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.MaaSubmissionDetails;
import id.anteraja.maa.agent.viewmodel.MaaSubmissionListViewModel;
import id.anteraja.maa.common.app.CommonLib;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.w;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.am, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005./012B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J$\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0012J \u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u0018H\u0002J\b\u0010\u001f\u001a\u00020\u0014H\u0016J\u0010\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u0014H\u0016J\u0017\u0010\u001e\u001a\u00020\u00182\b\u0010\"\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0002\u0010$J\u0018\u0010%\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0014H\u0016J\u0018\u0010'\u001a\u00020\u00022\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0014H\u0016J\u0014\u0010+\u001a\u00020\u00122\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u0006\u0010-\u001a\u00020\u0012R\"\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaSubmissionAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/MaaSubmissionAdapter$ViewHolder;", "listener", "Lid/anteraja/maa/agent/view/adapter/MaaSubmissionAdapter$SubmissionListener;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaSubmissionListViewModel;", "(Lid/anteraja/maa/agent/view/adapter/MaaSubmissionAdapter$SubmissionListener;Lid/anteraja/maa/agent/viewmodel/MaaSubmissionListViewModel;)V", "list", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/MaaSubmissionDetails;", "getList", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "getListener", "()Lid/anteraja/maa/agent/view/adapter/MaaSubmissionAdapter$SubmissionListener;", "add", BuildConfig.FLAVOR, "lastSize", BuildConfig.FLAVOR, "newList", BuildConfig.FLAVOR, "isUpdate", BuildConfig.FLAVOR, "addLoading", "convertItemStatus", BuildConfig.FLAVOR, "state", "type", "isDateAfter", "getItemCount", "getItemViewType", "position", "finish", BuildConfig.FLAVOR, "(Ljava/lang/Long;)Z", "onBindViewHolder", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "refresh", "newOrder", "removeLoading", "Companion", "MaaListSubmissionItemHolder", "SubmissionListener", "ViewHolder", "ViewHolderLoading", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaSubmissionAdapter extends RecyclerView.a<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f12841a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<MaaSubmissionDetails> f12842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f12843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final MaaSubmissionListViewModel f12844d;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.am$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaSubmissionAdapter$SubmissionListener;", BuildConfig.FLAVOR, "onClickedListener", BuildConfig.FLAVOR, "submission", "Lid/anteraja/maa/agent/model/MaaSubmissionDetails;", "position", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface c {
        void a(MaaSubmissionDetails maaSubmissionDetails, int i);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final c getF12843c() {
        return this.f12843c;
    }

    public MaaSubmissionAdapter(c cVar, MaaSubmissionListViewModel maaSubmissionListViewModel) {
        j.c(cVar, "listener");
        j.c(maaSubmissionListViewModel, "viewModel");
        this.f12843c = cVar;
        this.f12844d = maaSubmissionListViewModel;
        this.f12842b = new ArrayList();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.am$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaSubmissionAdapter$Companion;", BuildConfig.FLAVOR, "()V", "VIEW_LOADING", BuildConfig.FLAVOR, "VIEW_SUBMISSION", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public d onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i == 0) {
            View viewInflate = layoutInflaterFrom.inflate(b.g.dS, viewGroup, false);
            j.a((Object) viewInflate, "layoutInflater.inflate(\n…lse\n                    )");
            return new b(this, viewInflate);
        }
        View viewInflate2 = layoutInflaterFrom.inflate(b.g.di, viewGroup, false);
        j.a((Object) viewInflate2, "layoutInflater.inflate(\n…lse\n                    )");
        return new e(this, viewInflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: getItemCount */
    public int getE() {
        return this.f12842b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemViewType(int position) {
        return this.f12842b.get(position) != null ? 0 : 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02f7  */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v85, types: [T, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r0v87, types: [T, java.lang.String] */
    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(id.anteraja.maa.agent.view.adapter.MaaSubmissionAdapter.d r19, int r20) {
        /*
            Method dump skipped, instruction units count: 862
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.adapter.MaaSubmissionAdapter.onBindViewHolder(id.anteraja.maa.agent.view.a.am$d, int):void");
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.am$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/MaaSubmissionAdapter$onBindViewHolder$1$1"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f12848b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f12849c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ s.a f12850d;
        final /* synthetic */ s.d e;
        final /* synthetic */ MaaSubmissionDetails f;
        final /* synthetic */ String g;
        final /* synthetic */ s.d h;
        final /* synthetic */ int i;

        f(d dVar, String str, s.a aVar, s.d dVar2, MaaSubmissionDetails maaSubmissionDetails, String str2, s.d dVar3, int i) {
            this.f12848b = dVar;
            this.f12849c = str;
            this.f12850d = aVar;
            this.e = dVar2;
            this.f = maaSubmissionDetails;
            this.g = str2;
            this.h = dVar3;
            this.i = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaSubmissionAdapter.this.getF12843c().a(this.f, this.i);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.am$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaSubmissionAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static class d extends RecyclerView.x {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(View view) {
            super(view);
            j.c(view, "itemView");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.am$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaSubmissionAdapter$ViewHolderLoading;", "Lid/anteraja/maa/agent/view/adapter/MaaSubmissionAdapter$ViewHolder;", "itemView", "Landroid/view/View;", "(Lid/anteraja/maa/agent/view/adapter/MaaSubmissionAdapter;Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class e extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaSubmissionAdapter f12846a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(MaaSubmissionAdapter maaSubmissionAdapter, View view) {
            super(view);
            j.c(view, "itemView");
            this.f12846a = maaSubmissionAdapter;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.am$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaSubmissionAdapter$MaaListSubmissionItemHolder;", "Lid/anteraja/maa/agent/view/adapter/MaaSubmissionAdapter$ViewHolder;", "itemView", "Landroid/view/View;", "(Lid/anteraja/maa/agent/view/adapter/MaaSubmissionAdapter;Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaSubmissionAdapter f12845a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(MaaSubmissionAdapter maaSubmissionAdapter, View view) {
            super(view);
            j.c(view, "itemView");
            this.f12845a = maaSubmissionAdapter;
        }
    }

    public final void a(int i, List<MaaSubmissionDetails> list, boolean z) {
        j.c(list, "newList");
        if (!z) {
            i = 0;
        }
        int size = list.size();
        while (i < size) {
            this.f12842b.add(list.get(i));
            List<MaaSubmissionDetails> listA = this.f12844d.e().a();
            if (listA != null) {
                listA.add(list.get(i));
            }
            notifyItemInserted(kotlin.collections.j.a((List) this.f12842b));
            i++;
        }
    }

    public final void a(List<MaaSubmissionDetails> list) {
        j.c(list, "newOrder");
        this.f12842b.clear();
        this.f12842b.addAll(list);
        List<MaaSubmissionDetails> listA = this.f12844d.e().a();
        if (listA != null) {
            listA.clear();
        }
        List<MaaSubmissionDetails> listA2 = this.f12844d.e().a();
        if (listA2 != null) {
            List<MaaSubmissionDetails> list2 = this.f12842b;
            if (list2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableList<id.anteraja.maa.agent.model.MaaSubmissionDetails>");
            }
            listA2.addAll(w.c(list2));
        }
        notifyDataSetChanged();
    }

    private final boolean a(Long l) {
        if (l == null) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        j.a((Object) calendar, "currentDate");
        Date time = calendar.getTime();
        j.a((Object) time, "currentDate.time");
        return time.getTime() > l.longValue();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final String a(String str, String str2, boolean z) {
        Context contextA;
        int i;
        Context contextA2;
        int i2;
        if (z) {
            String string = CommonLib.f16471b.a().getString(b.l.aI);
            j.a((Object) string, "CommonLib.mContext.getSt…(R.string.maa_label_done)");
            return string;
        }
        switch (str.hashCode()) {
            case -1159694117:
                if (!str.equals("SUBMITTED")) {
                    return str;
                }
                if (j.a((Object) str2, (Object) "AWB_ROLL")) {
                    contextA = CommonLib.f16471b.a();
                    i = b.l.bt;
                } else {
                    contextA = CommonLib.f16471b.a();
                    i = b.l.bs;
                }
                String string2 = contextA.getString(i);
                j.a((Object) string2, "if (type == \"AWB_ROLL\") …ved\n                    )");
                return string2;
            case -1031784143:
                if (!str.equals("CANCELLED")) {
                    return str;
                }
                String string3 = CommonLib.f16471b.a().getString(b.l.bp);
                j.a((Object) string3, "CommonLib.mContext.getSt…inate_contract_cancelled)");
                return string3;
            case 1383663147:
                if (!str.equals("COMPLETED")) {
                    return str;
                }
                String string4 = CommonLib.f16471b.a().getString(b.l.aI);
                j.a((Object) string4, "CommonLib.mContext.getSt…(R.string.maa_label_done)");
                return string4;
            case 1967871671:
                if (!str.equals("APPROVED")) {
                    return str;
                }
                if (j.a((Object) str2, (Object) "AWB_ROLL")) {
                    contextA2 = CommonLib.f16471b.a();
                    i2 = b.l.bt;
                } else {
                    contextA2 = CommonLib.f16471b.a();
                    i2 = b.l.bs;
                }
                String string5 = contextA2.getString(i2);
                j.a((Object) string5, "if (type == \"AWB_ROLL\") …ved\n                    )");
                return string5;
            default:
                return str;
        }
    }
}
