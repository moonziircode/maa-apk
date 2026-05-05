package id.anteraja.maa.agent.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.response.MaaCashflowDetails;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.aj, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005\"#$%&B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J$\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u000fJ\b\u0010\u0017\u001a\u00020\u0011H\u0016J\u0010\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0011H\u0016J\u0018\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0011H\u0016J\u0018\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0011H\u0016J\u0014\u0010 \u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0013J\u0006\u0010!\u001a\u00020\u000fR%\u0010\u0006\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007j\n\u0012\u0006\u0012\u0004\u0018\u00010\b`\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006'"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaSakuajaCashflowAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/MaaSakuajaCashflowAdapter$ViewHolder;", "listener", "Lid/anteraja/maa/agent/view/adapter/MaaSakuajaCashflowAdapter$ItemListener;", "(Lid/anteraja/maa/agent/view/adapter/MaaSakuajaCashflowAdapter$ItemListener;)V", "listCashFlow", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/response/MaaCashflowDetails;", "Lkotlin/collections/ArrayList;", "getListCashFlow", "()Ljava/util/ArrayList;", "getListener", "()Lid/anteraja/maa/agent/view/adapter/MaaSakuajaCashflowAdapter$ItemListener;", "add", BuildConfig.FLAVOR, "lastSize", BuildConfig.FLAVOR, "newList", BuildConfig.FLAVOR, "isUpdate", BuildConfig.FLAVOR, "addLoading", "getItemCount", "getItemViewType", "position", "onBindViewHolder", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "refresh", "removeLoading", "Companion", "ItemListener", "ListItemHolder", "LoadingViewHolder", "ViewHolder", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaSakuajaCashflowAdapter extends RecyclerView.a<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f12815a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<MaaCashflowDetails> f12816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f12817c;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.aj$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaSakuajaCashflowAdapter$ItemListener;", BuildConfig.FLAVOR, "onClickedListener", BuildConfig.FLAVOR, "paket", "Lid/anteraja/maa/agent/model/response/MaaCashflowDetails;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface b {
        void a(MaaCashflowDetails maaCashflowDetails);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.aj$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f12824a = new g();

        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.aj$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class h implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f12825a = new h();

        h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.aj$i */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class i implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f12826a = new i();

        i() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.aj$j */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class j implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f12827a = new j();

        j() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final b getF12817c() {
        return this.f12817c;
    }

    public MaaSakuajaCashflowAdapter(b bVar) {
        kotlin.jvm.internal.j.c(bVar, "listener");
        this.f12817c = bVar;
        this.f12816b = new ArrayList<>();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.aj$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaSakuajaCashflowAdapter$Companion;", BuildConfig.FLAVOR, "()V", "VIEW_LIST", BuildConfig.FLAVOR, "VIEW_LOADING", "agent_release"}, k = 1, mv = {1, 1, 15})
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
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i2 == 0) {
            View viewInflate = layoutInflaterFrom.inflate(b.g.dL, viewGroup, false);
            kotlin.jvm.internal.j.a((Object) viewInflate, "layoutInflater.inflate(\n…lse\n                    )");
            return new c(this, viewInflate);
        }
        View viewInflate2 = layoutInflaterFrom.inflate(b.g.di, viewGroup, false);
        kotlin.jvm.internal.j.a((Object) viewInflate2, "layoutInflater.inflate(R…a_loading, parent, false)");
        return new d(this, viewInflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemViewType(int position) {
        return this.f12816b.get(position) != null ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: getItemCount */
    public int getE() {
        return this.f12816b.size();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(e eVar, int i2) {
        kotlin.jvm.internal.j.c(eVar, "holder");
        MaaCashflowDetails maaCashflowDetails = this.f12816b.get(i2);
        if (!(eVar instanceof c) || maaCashflowDetails == null) {
            return;
        }
        String strA = StringUtils.f16651a.a(StringUtils.f16651a.a(maaCashflowDetails.getTransTimeStamp(), "yyyy-MM-dd'T'HH:mm:ss.SSSZ", (Locale) null).getTime(), "dd/MM/yyyy");
        String cashHistoryType = maaCashflowDetails.getCashHistoryType();
        switch (cashHistoryType.hashCode()) {
            case -1031784143:
                if (cashHistoryType.equals("CANCELLED")) {
                    View view = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view, "holder.itemView");
                    ((FontTextView) view.findViewById(b.f.hc)).setTextColor(androidx.core.content.a.c(CommonLib.f16471b.a(), b.c.e));
                    View view2 = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view2, "holder.itemView");
                    FontTextView fontTextView = (FontTextView) view2.findViewById(b.f.hl);
                    kotlin.jvm.internal.j.a((Object) fontTextView, "holder.itemView.ftvDate");
                    fontTextView.setText(strA);
                    View view3 = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view3, "holder.itemView");
                    FontTextView fontTextView2 = (FontTextView) view3.findViewById(b.f.hc);
                    kotlin.jvm.internal.j.a((Object) fontTextView2, "holder.itemView.ftvAmount");
                    fontTextView2.setText(CommonLib.f16471b.a().getString(b.l.bf, StringUtils.f16651a.d(String.valueOf((int) maaCashflowDetails.getAmount()))));
                    View view4 = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view4, "holder.itemView");
                    FontTextView fontTextView3 = (FontTextView) view4.findViewById(b.f.hd);
                    kotlin.jvm.internal.j.a((Object) fontTextView3, "holder.itemView.ftvAwb");
                    fontTextView3.setText("Cancel Order");
                    View view5 = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view5, "holder.itemView");
                    FontTextView fontTextView4 = (FontTextView) view5.findViewById(b.f.hu);
                    kotlin.jvm.internal.j.a((Object) fontTextView4, "holder.itemView.ftvOperator");
                    fontTextView4.setText(CommonLib.f16471b.a().getString(b.l.aq, kotlin.collections.j.a(maaCashflowDetails.getWaybill(), ",", null, null, 0, null, null, 62, null)));
                    View view6 = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view6, "holder.itemView");
                    FontTextView fontTextView5 = (FontTextView) view6.findViewById(b.f.hj);
                    kotlin.jvm.internal.j.a((Object) fontTextView5, "holder.itemView.ftvCashReceived");
                    fontTextView5.setVisibility(0);
                    View view7 = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view7, "holder.itemView");
                    FontTextView fontTextView6 = (FontTextView) view7.findViewById(b.f.hj);
                    kotlin.jvm.internal.j.a((Object) fontTextView6, "holder.itemView.ftvCashReceived");
                    fontTextView6.setText(CommonLib.f16471b.a().getString(b.l.aW, maaCashflowDetails.getPic()));
                    View view8 = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view8, "holder.itemView");
                    ((ConstraintLayout) view8.findViewById(b.f.dd)).setOnClickListener(i.f12826a);
                    return;
                }
                break;
            case -760130:
                if (cashHistoryType.equals("TRANSACTION")) {
                    View view9 = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view9, "holder.itemView");
                    ((FontTextView) view9.findViewById(b.f.hc)).setTextColor(androidx.core.content.a.c(CommonLib.f16471b.a(), b.c.q));
                    View view10 = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view10, "holder.itemView");
                    FontTextView fontTextView7 = (FontTextView) view10.findViewById(b.f.hl);
                    kotlin.jvm.internal.j.a((Object) fontTextView7, "holder.itemView.ftvDate");
                    fontTextView7.setText(strA);
                    View view11 = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view11, "holder.itemView");
                    FontTextView fontTextView8 = (FontTextView) view11.findViewById(b.f.hc);
                    kotlin.jvm.internal.j.a((Object) fontTextView8, "holder.itemView.ftvAmount");
                    fontTextView8.setText(CommonLib.f16471b.a().getString(b.l.be, StringUtils.f16651a.d(String.valueOf((int) maaCashflowDetails.getAmount()))));
                    View view12 = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view12, "holder.itemView");
                    FontTextView fontTextView9 = (FontTextView) view12.findViewById(b.f.hd);
                    kotlin.jvm.internal.j.a((Object) fontTextView9, "holder.itemView.ftvAwb");
                    fontTextView9.setText(CommonLib.f16471b.a().getString(b.l.aq, kotlin.collections.j.a(maaCashflowDetails.getWaybill(), ",", null, null, 0, null, null, 62, null)));
                    View view13 = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view13, "holder.itemView");
                    FontTextView fontTextView10 = (FontTextView) view13.findViewById(b.f.hu);
                    kotlin.jvm.internal.j.a((Object) fontTextView10, "holder.itemView.ftvOperator");
                    fontTextView10.setText(CommonLib.f16471b.a().getString(b.l.aW, maaCashflowDetails.getPic()));
                    View view14 = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view14, "holder.itemView");
                    FontTextView fontTextView11 = (FontTextView) view14.findViewById(b.f.hj);
                    kotlin.jvm.internal.j.a((Object) fontTextView11, "holder.itemView.ftvCashReceived");
                    fontTextView11.setVisibility(0);
                    View view15 = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view15, "holder.itemView");
                    FontTextView fontTextView12 = (FontTextView) view15.findViewById(b.f.hj);
                    kotlin.jvm.internal.j.a((Object) fontTextView12, "holder.itemView.ftvCashReceived");
                    fontTextView12.setText(CommonLib.f16471b.a().getString(b.l.aw, StringUtils.f16651a.d(String.valueOf((int) maaCashflowDetails.getAmountReceived()))));
                    View view16 = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view16, "holder.itemView");
                    ((ConstraintLayout) view16.findViewById(b.f.dd)).setOnClickListener(g.f12824a);
                    return;
                }
                break;
            case 77851215:
                if (cashHistoryType.equals("RECON")) {
                    View view17 = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view17, "holder.itemView");
                    ((FontTextView) view17.findViewById(b.f.hc)).setTextColor(androidx.core.content.a.c(CommonLib.f16471b.a(), b.c.f11191b));
                    View view18 = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view18, "holder.itemView");
                    FontTextView fontTextView13 = (FontTextView) view18.findViewById(b.f.hl);
                    kotlin.jvm.internal.j.a((Object) fontTextView13, "holder.itemView.ftvDate");
                    fontTextView13.setText(strA);
                    View view19 = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view19, "holder.itemView");
                    FontTextView fontTextView14 = (FontTextView) view19.findViewById(b.f.hc);
                    kotlin.jvm.internal.j.a((Object) fontTextView14, "holder.itemView.ftvAmount");
                    fontTextView14.setText(CommonLib.f16471b.a().getString(b.l.bd, StringUtils.f16651a.d(String.valueOf((int) maaCashflowDetails.getAmount()))));
                    View view20 = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view20, "holder.itemView");
                    FontTextView fontTextView15 = (FontTextView) view20.findViewById(b.f.hd);
                    kotlin.jvm.internal.j.a((Object) fontTextView15, "holder.itemView.ftvAwb");
                    fontTextView15.setText("Recon");
                    View view21 = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view21, "holder.itemView");
                    FontTextView fontTextView16 = (FontTextView) view21.findViewById(b.f.hu);
                    kotlin.jvm.internal.j.a((Object) fontTextView16, "holder.itemView.ftvOperator");
                    fontTextView16.setText(CommonLib.f16471b.a().getString(b.l.aW, maaCashflowDetails.getPic()));
                    View view22 = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view22, "holder.itemView");
                    FontTextView fontTextView17 = (FontTextView) view22.findViewById(b.f.hj);
                    kotlin.jvm.internal.j.a((Object) fontTextView17, "holder.itemView.ftvCashReceived");
                    fontTextView17.setVisibility(8);
                    View view23 = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view23, "holder.itemView");
                    ((ConstraintLayout) view23.findViewById(b.f.dd)).setOnClickListener(h.f12825a);
                    return;
                }
                break;
            case 2063509483:
                if (cashHistoryType.equals("TRANSFER")) {
                    View view24 = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view24, "holder.itemView");
                    ((FontTextView) view24.findViewById(b.f.hc)).setTextColor(androidx.core.content.a.c(CommonLib.f16471b.a(), b.c.e));
                    View view25 = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view25, "holder.itemView");
                    FontTextView fontTextView18 = (FontTextView) view25.findViewById(b.f.hl);
                    kotlin.jvm.internal.j.a((Object) fontTextView18, "holder.itemView.ftvDate");
                    fontTextView18.setText(strA);
                    View view26 = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view26, "holder.itemView");
                    FontTextView fontTextView19 = (FontTextView) view26.findViewById(b.f.hc);
                    kotlin.jvm.internal.j.a((Object) fontTextView19, "holder.itemView.ftvAmount");
                    fontTextView19.setText(CommonLib.f16471b.a().getString(b.l.bf, StringUtils.f16651a.d(String.valueOf((int) maaCashflowDetails.getAmount()))));
                    View view27 = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view27, "holder.itemView");
                    FontTextView fontTextView20 = (FontTextView) view27.findViewById(b.f.hd);
                    kotlin.jvm.internal.j.a((Object) fontTextView20, "holder.itemView.ftvAwb");
                    fontTextView20.setText("Setor Cash");
                    View view28 = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view28, "holder.itemView");
                    FontTextView fontTextView21 = (FontTextView) view28.findViewById(b.f.hu);
                    kotlin.jvm.internal.j.a((Object) fontTextView21, "holder.itemView.ftvOperator");
                    fontTextView21.setText(CommonLib.f16471b.a().getString(b.l.aW, maaCashflowDetails.getPic()));
                    View view29 = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view29, "holder.itemView");
                    FontTextView fontTextView22 = (FontTextView) view29.findViewById(b.f.hj);
                    kotlin.jvm.internal.j.a((Object) fontTextView22, "holder.itemView.ftvCashReceived");
                    fontTextView22.setVisibility(8);
                    View view30 = eVar.itemView;
                    kotlin.jvm.internal.j.a((Object) view30, "holder.itemView");
                    ((ConstraintLayout) view30.findViewById(b.f.dd)).setOnClickListener(new f(strA, this, maaCashflowDetails, eVar));
                    return;
                }
                break;
        }
        View view31 = eVar.itemView;
        kotlin.jvm.internal.j.a((Object) view31, "holder.itemView");
        ((FontTextView) view31.findViewById(b.f.hc)).setTextColor(androidx.core.content.a.c(CommonLib.f16471b.a(), b.c.f11191b));
        View view32 = eVar.itemView;
        kotlin.jvm.internal.j.a((Object) view32, "holder.itemView");
        FontTextView fontTextView23 = (FontTextView) view32.findViewById(b.f.hl);
        kotlin.jvm.internal.j.a((Object) fontTextView23, "holder.itemView.ftvDate");
        fontTextView23.setText(strA);
        View view33 = eVar.itemView;
        kotlin.jvm.internal.j.a((Object) view33, "holder.itemView");
        FontTextView fontTextView24 = (FontTextView) view33.findViewById(b.f.hc);
        kotlin.jvm.internal.j.a((Object) fontTextView24, "holder.itemView.ftvAmount");
        fontTextView24.setText(CommonLib.f16471b.a().getString(b.l.bd, StringUtils.f16651a.d(String.valueOf((int) maaCashflowDetails.getAmount()))));
        View view34 = eVar.itemView;
        kotlin.jvm.internal.j.a((Object) view34, "holder.itemView");
        FontTextView fontTextView25 = (FontTextView) view34.findViewById(b.f.hd);
        kotlin.jvm.internal.j.a((Object) fontTextView25, "holder.itemView.ftvAwb");
        fontTextView25.setText(maaCashflowDetails.getCashHistoryType());
        View view35 = eVar.itemView;
        kotlin.jvm.internal.j.a((Object) view35, "holder.itemView");
        FontTextView fontTextView26 = (FontTextView) view35.findViewById(b.f.hu);
        kotlin.jvm.internal.j.a((Object) fontTextView26, "holder.itemView.ftvOperator");
        fontTextView26.setText(CommonLib.f16471b.a().getString(b.l.aW, maaCashflowDetails.getPic()));
        View view36 = eVar.itemView;
        kotlin.jvm.internal.j.a((Object) view36, "holder.itemView");
        FontTextView fontTextView27 = (FontTextView) view36.findViewById(b.f.hj);
        kotlin.jvm.internal.j.a((Object) fontTextView27, "holder.itemView.ftvCashReceived");
        fontTextView27.setText(BuildConfig.FLAVOR);
        View view37 = eVar.itemView;
        kotlin.jvm.internal.j.a((Object) view37, "holder.itemView");
        ((ConstraintLayout) view37.findViewById(b.f.dd)).setOnClickListener(j.f12827a);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.aj$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/MaaSakuajaCashflowAdapter$onBindViewHolder$1$1$2", "id/anteraja/maa/agent/view/adapter/MaaSakuajaCashflowAdapter$$special$$inlined$apply$lambda$1"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f12820a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaaSakuajaCashflowAdapter f12821b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ MaaCashflowDetails f12822c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ e f12823d;

        f(String str, MaaSakuajaCashflowAdapter maaSakuajaCashflowAdapter, MaaCashflowDetails maaCashflowDetails, e eVar) {
            this.f12820a = str;
            this.f12821b = maaSakuajaCashflowAdapter;
            this.f12822c = maaCashflowDetails;
            this.f12823d = eVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f12821b.getF12817c().a(this.f12822c);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.aj$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaSakuajaCashflowAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Landroid/view/View;", "(Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static class e extends RecyclerView.x {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(View view) {
            super(view);
            kotlin.jvm.internal.j.c(view, "binding");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.aj$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaSakuajaCashflowAdapter$ListItemHolder;", "Lid/anteraja/maa/agent/view/adapter/MaaSakuajaCashflowAdapter$ViewHolder;", "itemView", "Landroid/view/View;", "(Lid/anteraja/maa/agent/view/adapter/MaaSakuajaCashflowAdapter;Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class c extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaSakuajaCashflowAdapter f12818a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(MaaSakuajaCashflowAdapter maaSakuajaCashflowAdapter, View view) {
            super(view);
            kotlin.jvm.internal.j.c(view, "itemView");
            this.f12818a = maaSakuajaCashflowAdapter;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.aj$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaSakuajaCashflowAdapter$LoadingViewHolder;", "Lid/anteraja/maa/agent/view/adapter/MaaSakuajaCashflowAdapter$ViewHolder;", "itemView", "Landroid/view/View;", "(Lid/anteraja/maa/agent/view/adapter/MaaSakuajaCashflowAdapter;Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class d extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaaSakuajaCashflowAdapter f12819a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(MaaSakuajaCashflowAdapter maaSakuajaCashflowAdapter, View view) {
            super(view);
            kotlin.jvm.internal.j.c(view, "itemView");
            this.f12819a = maaSakuajaCashflowAdapter;
        }
    }

    public final void a(int i2, List<MaaCashflowDetails> list, boolean z) {
        kotlin.jvm.internal.j.c(list, "newList");
        if (!z) {
            i2 = 0;
        }
        int size = list.size();
        while (i2 < size) {
            this.f12816b.add(list.get(i2));
            notifyItemInserted(kotlin.collections.j.a((List) this.f12816b));
            i2++;
        }
    }

    public final void a() {
        this.f12816b.add(null);
        notifyItemInserted(kotlin.collections.j.a((List) this.f12816b));
    }

    public final void b() {
        if (this.f12816b.size() > 0) {
            ArrayList<MaaCashflowDetails> arrayList = this.f12816b;
            if (arrayList.get(kotlin.collections.j.a((List) arrayList)) == null) {
                this.f12816b.remove((Object) null);
                notifyItemRemoved(kotlin.collections.j.a((List) this.f12816b));
            }
        }
    }

    public final void a(List<MaaCashflowDetails> list) {
        kotlin.jvm.internal.j.c(list, "newList");
        this.f12816b.clear();
        this.f12816b.addAll(list);
        notifyDataSetChanged();
    }
}
