package id.anteraja.maa.agent.view.adapter;

import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.MaaDropoffItem;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.v, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005/0123B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u001e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0013J\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tJ\u001a\u0010\u001c\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000ej\n\u0012\u0006\u0012\u0004\u0018\u00010\n`\u000fJ\b\u0010\u001d\u001a\u00020\u0015H\u0016J\u0010\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u0015H\u0016J\u000e\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"J\u0018\u0010#\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0015H\u0016J\u0018\u0010%\u001a\u00020\u00022\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0015H\u0016J\u000e\u0010)\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010*\u001a\u00020\u00132\u0006\u0010+\u001a\u00020\u0015H\u0002J\u0006\u0010,\u001a\u00020\u0013J\u001e\u0010-\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u0015J\u000e\u0010.\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR%\u0010\r\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000ej\n\u0012\u0006\u0012\u0004\u0018\u00010\n`\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u00064"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaDropoffInformasiOrderAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/MaaDropoffInformasiOrderAdapter$ViewHolder;", "listener", "Lid/anteraja/maa/agent/view/adapter/MaaDropoffInformasiOrderAdapter$InformasiOrderListener;", "(Lid/anteraja/maa/agent/view/adapter/MaaDropoffInformasiOrderAdapter$InformasiOrderListener;)V", "checkedList", "Landroid/util/SparseBooleanArray;", "listTask", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/MaaTask;", "getListener", "()Lid/anteraja/maa/agent/view/adapter/MaaDropoffInformasiOrderAdapter$InformasiOrderListener;", "tasks", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getTasks", "()Ljava/util/ArrayList;", "add", BuildConfig.FLAVOR, "lastSize", BuildConfig.FLAVOR, "newOrder", "Lid/anteraja/maa/agent/model/MaaTaskList;", "isUpdate", BuildConfig.FLAVOR, "addLoading", "getArrayList", "getCheckedList", "getItemCount", "getItemViewType", "position", "isDimensiNull", "item", "Lid/anteraja/maa/agent/model/MaaDropoffItem;", "onBindViewHolder", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "refresh", "remove", "size", "removeLoading", "setupMode", "updateListOrder", "Companion", "InformasiOrderListener", "ItemViewHolder", "LoadingViewHolder", "ViewHolder", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDropoffInformasiOrderAdapter extends RecyclerView.a<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f13167a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<MaaTask> f13168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<MaaTask> f13169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SparseBooleanArray f13170d;
    private final b e;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.v$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\b"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaDropoffInformasiOrderAdapter$InformasiOrderListener;", BuildConfig.FLAVOR, "onCheckItem", BuildConfig.FLAVOR, "position", BuildConfig.FLAVOR, "onEditListener", "onPrintAwbListener", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface b {
        void a(int i);

        void b(int i);

        void c(int i);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.v$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f13173a = new f();

        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.v$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class h implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f13176a = new h();

        h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.v$i */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class i implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f13177a = new i();

        i() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.v$j */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class j implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f13178a = new j();

        j() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.v$k */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class k implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f13179a = new k();

        k() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.v$m */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class m implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final m f13182a = new m();

        m() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final b getE() {
        return this.e;
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.v$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaDropoffInformasiOrderAdapter$Companion;", BuildConfig.FLAVOR, "()V", "VIEW_LOADING", BuildConfig.FLAVOR, "VIEW_TASKLIST", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e onCreateViewHolder(ViewGroup viewGroup, int i2) {
        kotlin.jvm.internal.j.c(viewGroup, "parent");
        this.f13169c.addAll(this.f13168b);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i2 == 0) {
            View viewInflate = layoutInflaterFrom.inflate(b.g.dt, viewGroup, false);
            kotlin.jvm.internal.j.a((Object) viewInflate, "layoutInflater.inflate(\n…lse\n                    )");
            return new c(this, viewInflate);
        }
        View viewInflate2 = layoutInflaterFrom.inflate(b.g.di, viewGroup, false);
        kotlin.jvm.internal.j.a((Object) viewInflate2, "layoutInflater.inflate(\n…lse\n                    )");
        return new d(this, viewInflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemViewType(int position) {
        return this.f13169c.get(position) != null ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: getItemCount */
    public int getE() {
        return this.f13169c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(e eVar, int i2) {
        kotlin.jvm.internal.j.c(eVar, "holder");
        if (eVar instanceof c) {
            MaaTask maaTask = this.f13169c.get(i2);
            if (maaTask != null) {
                MaaDropoffItem maaDropoffItem = maaTask.getItems().get(0);
                kotlin.jvm.internal.j.a((Object) maaDropoffItem, "task.items[0]");
                MaaDropoffItem maaDropoffItem2 = maaDropoffItem;
                a(eVar, maaTask, i2);
                View view = eVar.itemView;
                kotlin.jvm.internal.j.a((Object) view, "holder.itemView");
                FontTextView fontTextView = (FontTextView) view.findViewById(b.f.pG);
                kotlin.jvm.internal.j.a((Object) fontTextView, "holder.itemView.tvItem");
                fontTextView.setText(CommonLib.f16471b.a().getString(b.l.aO, maaDropoffItem2.getItemName()));
                View view2 = eVar.itemView;
                kotlin.jvm.internal.j.a((Object) view2, "holder.itemView");
                FontTextView fontTextView2 = (FontTextView) view2.findViewById(b.f.st);
                kotlin.jvm.internal.j.a((Object) fontTextView2, "holder.itemView.tvService");
                fontTextView2.setText(CommonLib.f16471b.a().getString(b.l.ba, maaTask.getProductCode()));
                if (a(maaDropoffItem2)) {
                    View view3 = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view3, "holder.itemView");
                    FontTextView fontTextView3 = (FontTextView) view3.findViewById(b.f.oW);
                    kotlin.jvm.internal.j.a((Object) fontTextView3, "holder.itemView.tvDimensi");
                    fontTextView3.setText(CommonLib.f16471b.a().getString(b.l.at, String.valueOf(maaTask.getParcelTotalWeight())));
                } else {
                    View view4 = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view4, "holder.itemView");
                    FontTextView fontTextView4 = (FontTextView) view4.findViewById(b.f.oW);
                    kotlin.jvm.internal.j.a((Object) fontTextView4, "holder.itemView.tvDimensi");
                    fontTextView4.setText(CommonLib.f16471b.a().getString(b.l.aF, String.valueOf(maaDropoffItem2.getLength()), String.valueOf(maaDropoffItem2.getWidth()), String.valueOf(maaDropoffItem2.getHeight()), String.valueOf(maaTask.getParcelTotalWeight())));
                }
                View view5 = eVar.itemView;
                kotlin.jvm.internal.j.a((Object) view5, "holder.itemView");
                FontTextView fontTextView5 = (FontTextView) view5.findViewById(b.f.pw);
                kotlin.jvm.internal.j.a((Object) fontTextView5, "holder.itemView.tvHarga");
                fontTextView5.setText(CommonLib.f16471b.a().getString(b.l.bd, StringUtils.f16651a.d(String.valueOf(maaTask.getDeliveryPrice()))));
                View view6 = eVar.itemView;
                kotlin.jvm.internal.j.a((Object) view6, "holder.itemView");
                CheckBox checkBox = (CheckBox) view6.findViewById(b.f.cd);
                kotlin.jvm.internal.j.a((Object) checkBox, "holder.itemView.cbPayItem");
                checkBox.setChecked(this.f13170d.get(i2, false));
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.v$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaDropoffInformasiOrderAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Landroid/view/View;", "(Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static class e extends RecyclerView.x {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(View view) {
            super(view);
            kotlin.jvm.internal.j.c(view, "binding");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.v$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaDropoffInformasiOrderAdapter$LoadingViewHolder;", "Lid/anteraja/maa/agent/view/adapter/MaaDropoffInformasiOrderAdapter$ViewHolder;", "itemView", "Landroid/view/View;", "(Lid/anteraja/maa/agent/view/adapter/MaaDropoffInformasiOrderAdapter;Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class d extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaDropoffInformasiOrderAdapter f13172a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(MaaDropoffInformasiOrderAdapter maaDropoffInformasiOrderAdapter, View view) {
            super(view);
            kotlin.jvm.internal.j.c(view, "itemView");
            this.f13172a = maaDropoffInformasiOrderAdapter;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.v$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaDropoffInformasiOrderAdapter$ItemViewHolder;", "Lid/anteraja/maa/agent/view/adapter/MaaDropoffInformasiOrderAdapter$ViewHolder;", "itemView", "Landroid/view/View;", "(Lid/anteraja/maa/agent/view/adapter/MaaDropoffInformasiOrderAdapter;Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class c extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaDropoffInformasiOrderAdapter f13171a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(MaaDropoffInformasiOrderAdapter maaDropoffInformasiOrderAdapter, View view) {
            super(view);
            kotlin.jvm.internal.j.c(view, "itemView");
            this.f13171a = maaDropoffInformasiOrderAdapter;
        }
    }

    public final void a(e eVar, MaaTask maaTask, int i2) {
        String taskCode;
        kotlin.jvm.internal.j.c(eVar, "holder");
        kotlin.jvm.internal.j.c(maaTask, "item");
        String sourceOrderNo = maaTask.getSourceOrderNo();
        if (!(sourceOrderNo == null || sourceOrderNo.length() == 0)) {
            taskCode = maaTask.getSourceOrderNo();
        } else {
            taskCode = maaTask.getTaskCode();
        }
        if (kotlin.jvm.internal.j.a((Object) maaTask.getPaymentStatus(), (Object) "PAID")) {
            View view = eVar.itemView;
            kotlin.jvm.internal.j.a((Object) view, "holder.itemView");
            FontTextView fontTextView = (FontTextView) view.findViewById(b.f.of);
            kotlin.jvm.internal.j.a((Object) fontTextView, "holder.itemView.tvAwb");
            fontTextView.setText(CommonLib.f16471b.a().getString(b.l.aq, maaTask.getWaybillNo()));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 7.0f);
            View view2 = eVar.itemView;
            kotlin.jvm.internal.j.a((Object) view2, "holder.itemView");
            ConstraintLayout constraintLayout = (ConstraintLayout) view2.findViewById(b.f.dq);
            kotlin.jvm.internal.j.a((Object) constraintLayout, "holder.itemView.clDetail");
            constraintLayout.setLayoutParams(layoutParams);
            View view3 = eVar.itemView;
            kotlin.jvm.internal.j.a((Object) view3, "holder.itemView");
            ((ConstraintLayout) view3.findViewById(b.f.dq)).setPadding(15, 0, 0, 0);
            View view4 = eVar.itemView;
            kotlin.jvm.internal.j.a((Object) view4, "holder.itemView");
            FontEditText fontEditText = (FontEditText) view4.findViewById(b.f.bp);
            kotlin.jvm.internal.j.a((Object) fontEditText, "holder.itemView.btnPrintAwb");
            fontEditText.setVisibility(0);
            View view5 = eVar.itemView;
            kotlin.jvm.internal.j.a((Object) view5, "holder.itemView");
            LinearLayout linearLayout = (LinearLayout) view5.findViewById(b.f.kW);
            kotlin.jvm.internal.j.a((Object) linearLayout, "holder.itemView.llWaiting");
            linearLayout.setVisibility(8);
            View view6 = eVar.itemView;
            kotlin.jvm.internal.j.a((Object) view6, "holder.itemView");
            CheckBox checkBox = (CheckBox) view6.findViewById(b.f.cd);
            kotlin.jvm.internal.j.a((Object) checkBox, "holder.itemView.cbPayItem");
            checkBox.setVisibility(8);
            View view7 = eVar.itemView;
            kotlin.jvm.internal.j.a((Object) view7, "holder.itemView");
            ((ConstraintLayout) view7.findViewById(b.f.dq)).setOnClickListener(f.f13173a);
            View view8 = eVar.itemView;
            kotlin.jvm.internal.j.a((Object) view8, "holder.itemView");
            ((FontEditText) view8.findViewById(b.f.bp)).setOnClickListener(new g(i2));
            View view9 = eVar.itemView;
            kotlin.jvm.internal.j.a((Object) view9, "holder.itemView");
            ((CheckBox) view9.findViewById(b.f.cd)).setOnClickListener(h.f13176a);
            return;
        }
        if (kotlin.jvm.internal.j.a((Object) maaTask.getTaskStatus(), (Object) "WAITING_FOR_PAYMENT")) {
            View view10 = eVar.itemView;
            kotlin.jvm.internal.j.a((Object) view10, "holder.itemView");
            FontTextView fontTextView2 = (FontTextView) view10.findViewById(b.f.of);
            kotlin.jvm.internal.j.a((Object) fontTextView2, "holder.itemView.tvAwb");
            fontTextView2.setText(CommonLib.f16471b.a().getString(b.l.au, taskCode));
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 6.0f);
            View view11 = eVar.itemView;
            kotlin.jvm.internal.j.a((Object) view11, "holder.itemView");
            ConstraintLayout constraintLayout2 = (ConstraintLayout) view11.findViewById(b.f.dq);
            kotlin.jvm.internal.j.a((Object) constraintLayout2, "holder.itemView.clDetail");
            constraintLayout2.setLayoutParams(layoutParams2);
            View view12 = eVar.itemView;
            kotlin.jvm.internal.j.a((Object) view12, "holder.itemView");
            ((ConstraintLayout) view12.findViewById(b.f.dq)).setPadding(0, 0, 0, 0);
            View view13 = eVar.itemView;
            kotlin.jvm.internal.j.a((Object) view13, "holder.itemView");
            FontEditText fontEditText2 = (FontEditText) view13.findViewById(b.f.bp);
            kotlin.jvm.internal.j.a((Object) fontEditText2, "holder.itemView.btnPrintAwb");
            fontEditText2.setVisibility(8);
            View view14 = eVar.itemView;
            kotlin.jvm.internal.j.a((Object) view14, "holder.itemView");
            LinearLayout linearLayout2 = (LinearLayout) view14.findViewById(b.f.kW);
            kotlin.jvm.internal.j.a((Object) linearLayout2, "holder.itemView.llWaiting");
            linearLayout2.setVisibility(0);
            View view15 = eVar.itemView;
            kotlin.jvm.internal.j.a((Object) view15, "holder.itemView");
            CheckBox checkBox2 = (CheckBox) view15.findViewById(b.f.cd);
            kotlin.jvm.internal.j.a((Object) checkBox2, "holder.itemView.cbPayItem");
            checkBox2.setVisibility(0);
            View view16 = eVar.itemView;
            kotlin.jvm.internal.j.a((Object) view16, "holder.itemView");
            ((ConstraintLayout) view16.findViewById(b.f.dq)).setOnClickListener(i.f13177a);
            View view17 = eVar.itemView;
            kotlin.jvm.internal.j.a((Object) view17, "holder.itemView");
            ((FontEditText) view17.findViewById(b.f.bp)).setOnClickListener(j.f13178a);
            View view18 = eVar.itemView;
            kotlin.jvm.internal.j.a((Object) view18, "holder.itemView");
            ((CheckBox) view18.findViewById(b.f.cd)).setOnClickListener(k.f13179a);
            return;
        }
        View view19 = eVar.itemView;
        kotlin.jvm.internal.j.a((Object) view19, "holder.itemView");
        FontTextView fontTextView3 = (FontTextView) view19.findViewById(b.f.of);
        kotlin.jvm.internal.j.a((Object) fontTextView3, "holder.itemView.tvAwb");
        fontTextView3.setText(CommonLib.f16471b.a().getString(b.l.au, taskCode));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2, 6.0f);
        View view20 = eVar.itemView;
        kotlin.jvm.internal.j.a((Object) view20, "holder.itemView");
        ConstraintLayout constraintLayout3 = (ConstraintLayout) view20.findViewById(b.f.dq);
        kotlin.jvm.internal.j.a((Object) constraintLayout3, "holder.itemView.clDetail");
        constraintLayout3.setLayoutParams(layoutParams3);
        View view21 = eVar.itemView;
        kotlin.jvm.internal.j.a((Object) view21, "holder.itemView");
        ((ConstraintLayout) view21.findViewById(b.f.dq)).setPadding(0, 0, 0, 0);
        View view22 = eVar.itemView;
        kotlin.jvm.internal.j.a((Object) view22, "holder.itemView");
        FontEditText fontEditText3 = (FontEditText) view22.findViewById(b.f.bp);
        kotlin.jvm.internal.j.a((Object) fontEditText3, "holder.itemView.btnPrintAwb");
        fontEditText3.setVisibility(8);
        View view23 = eVar.itemView;
        kotlin.jvm.internal.j.a((Object) view23, "holder.itemView");
        LinearLayout linearLayout3 = (LinearLayout) view23.findViewById(b.f.kW);
        kotlin.jvm.internal.j.a((Object) linearLayout3, "holder.itemView.llWaiting");
        linearLayout3.setVisibility(8);
        View view24 = eVar.itemView;
        kotlin.jvm.internal.j.a((Object) view24, "holder.itemView");
        CheckBox checkBox3 = (CheckBox) view24.findViewById(b.f.cd);
        kotlin.jvm.internal.j.a((Object) checkBox3, "holder.itemView.cbPayItem");
        checkBox3.setVisibility(0);
        View view25 = eVar.itemView;
        kotlin.jvm.internal.j.a((Object) view25, "holder.itemView");
        ((ConstraintLayout) view25.findViewById(b.f.dq)).setOnClickListener(new l(i2));
        View view26 = eVar.itemView;
        kotlin.jvm.internal.j.a((Object) view26, "holder.itemView");
        ((FontEditText) view26.findViewById(b.f.bp)).setOnClickListener(m.f13182a);
        View view27 = eVar.itemView;
        kotlin.jvm.internal.j.a((Object) view27, "holder.itemView");
        ((CheckBox) view27.findViewById(b.f.cd)).setOnClickListener(new n(i2));
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.v$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f13175b;

        g(int i) {
            this.f13175b = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaDropoffInformasiOrderAdapter.this.getE().b(this.f13175b);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.v$l */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class l implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f13181b;

        l(int i) {
            this.f13181b = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaDropoffInformasiOrderAdapter.this.getE().a(this.f13181b);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.v$n */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class n implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f13184b;

        n(int i) {
            this.f13184b = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SparseBooleanArray sparseBooleanArray = MaaDropoffInformasiOrderAdapter.this.f13170d;
            int i = this.f13184b;
            if (view == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.widget.CheckBox");
            }
            sparseBooleanArray.put(i, ((CheckBox) view).isChecked());
            MaaDropoffInformasiOrderAdapter.this.getE().c(this.f13184b);
        }
    }

    public final boolean a(MaaDropoffItem maaDropoffItem) {
        kotlin.jvm.internal.j.c(maaDropoffItem, "item");
        return maaDropoffItem.getLength() == null || kotlin.jvm.internal.j.a(maaDropoffItem.getLength(), 0.0d) || maaDropoffItem.getWidth() == null || kotlin.jvm.internal.j.a(maaDropoffItem.getLength(), 0.0d) || maaDropoffItem.getHeight() == null || kotlin.jvm.internal.j.a(maaDropoffItem.getLength(), 0.0d);
    }
}
