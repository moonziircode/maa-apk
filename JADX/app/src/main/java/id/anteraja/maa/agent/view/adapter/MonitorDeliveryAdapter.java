package id.anteraja.maa.agent.view.adapter;

import android.content.Context;
import android.graphics.Typeface;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.response.MonitorDlvTasklistUi;
import id.anteraja.maa.agent.model.response.UmaxDlvDetails;
import id.anteraja.maa.common.utils.StringUtils;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.n;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ar, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 @2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005@ABCDB\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ$\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001c2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00140\"2\u0006\u0010#\u001a\u00020\u0006J\u0006\u0010$\u001a\u00020\u001fJ\u0006\u0010%\u001a\u00020&J\b\u0010'\u001a\u00020\u001cH\u0016J\u0010\u0010(\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u001cH\u0016J\u0018\u0010*\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u001cH\u0016J\u0018\u0010,\u001a\u00020\u00022\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u001cH\u0016J\u000e\u00100\u001a\u0002012\u0006\u00102\u001a\u00020&J\u0014\u00103\u001a\u00020\u001f2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001405J\u0006\u00106\u001a\u00020\u001fJ\u0006\u00107\u001a\u00020\u001fJ\u0006\u00108\u001a\u00020\u001fJ\u0016\u00109\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020\u001c2\u0006\u0010:\u001a\u00020;J \u0010<\u001a\u00020\u00062\u0006\u0010+\u001a\u00020=2\u0006\u0010>\u001a\u00020&2\u0006\u0010?\u001a\u00020&H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\fR\u000e\u0010\r\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R.\u0010\u0012\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0014`\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MonitorDeliveryAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/MonitorDeliveryAdapter$ViewHolder;", "mContext", "Landroid/content/Context;", "isReturn", BuildConfig.FLAVOR, "listener", "Lid/anteraja/maa/agent/view/adapter/MonitorDeliveryAdapter$ItemListListener;", "(Landroid/content/Context;ZLid/anteraja/maa/agent/view/adapter/MonitorDeliveryAdapter$ItemListListener;)V", "handler", "Landroid/os/Handler;", "()Z", "isRunning", "getListener", "()Lid/anteraja/maa/agent/view/adapter/MonitorDeliveryAdapter$ItemListListener;", "getMContext", "()Landroid/content/Context;", "mTaskList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/response/MonitorDlvTasklistUi;", "Lkotlin/collections/ArrayList;", "getMTaskList", "()Ljava/util/ArrayList;", "setMTaskList", "(Ljava/util/ArrayList;)V", "timers", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Landroid/os/CountDownTimer;", "add", BuildConfig.FLAVOR, "lastSize", "newList", BuildConfig.FLAVOR, "isUpdate", "addLoading", "getDummyTimeInUTC", BuildConfig.FLAVOR, "getItemCount", "getItemViewType", "position", "onBindViewHolder", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "parseUtcDateToMillis", BuildConfig.FLAVOR, "dateStr", "refresh", "tasks", BuildConfig.FLAVOR, "removeLoading", "startTimer", "stopTimer", "unMask", "newValue", "Lid/anteraja/maa/agent/model/response/UmaxDlvDetails;", "updateCountdown", "Landroid/view/View;", "expectDlv", "daysAge", "Companion", "ItemListListener", "ListItemHolder", "ViewHolder", "ViewHolderLoading", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MonitorDeliveryAdapter extends RecyclerView.a<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f12870a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<MonitorDlvTasklistUi> f12871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f12872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f12873d;
    private final Map<Integer, CountDownTimer> e;
    private final Context f;
    private final boolean g;
    private final b h;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ar$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\t"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MonitorDeliveryAdapter$ItemListListener;", BuildConfig.FLAVOR, "showInfoDetails", BuildConfig.FLAVOR, "task", "Lid/anteraja/maa/agent/model/response/MonitorDlvTasklistUi;", "position", BuildConfig.FLAVOR, "unMaskDlvInfo", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface b {
        void a(MonitorDlvTasklistUi monitorDlvTasklistUi, int i);

        void b(MonitorDlvTasklistUi monitorDlvTasklistUi, int i);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final b getH() {
        return this.h;
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ar$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MonitorDeliveryAdapter$Companion;", BuildConfig.FLAVOR, "()V", "VIEW_ITEM", BuildConfig.FLAVOR, "VIEW_LOADING", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public MonitorDeliveryAdapter(Context context, boolean z, b bVar) {
        j.c(context, "mContext");
        j.c(bVar, "listener");
        this.f = context;
        this.g = z;
        this.h = bVar;
        this.f12871b = new ArrayList<>();
        this.f12872c = new Handler(Looper.getMainLooper());
        this.e = new LinkedHashMap();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public d onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i == 0) {
            View viewInflate = layoutInflaterFrom.inflate(b.g.dV, viewGroup, false);
            j.a((Object) viewInflate, "layoutInflater.inflate(\n…lse\n                    )");
            return new c(this, viewInflate);
        }
        View viewInflate2 = layoutInflaterFrom.inflate(b.g.di, viewGroup, false);
        j.a((Object) viewInflate2, "layoutInflater.inflate(\n…lse\n                    )");
        return new e(this, viewInflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f12871b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemViewType(int position) {
        return this.f12871b.get(position) != null ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(d dVar, int i) {
        j.c(dVar, "holder");
        MonitorDlvTasklistUi monitorDlvTasklistUi = this.f12871b.get(i);
        if (monitorDlvTasklistUi != null) {
            View view = dVar.itemView;
            j.a((Object) view, "holder.itemView");
            TextView textView = (TextView) view.findViewById(b.f.qJ);
            j.a((Object) textView, "holder.itemView.tvName");
            textView.setText(monitorDlvTasklistUi.getReceiverName());
            View view2 = dVar.itemView;
            j.a((Object) view2, "holder.itemView");
            ((TextView) view2.findViewById(b.f.of)).setText(StringUtils.f16651a.a(monitorDlvTasklistUi.getWaybillNo()));
            View view3 = dVar.itemView;
            j.a((Object) view3, "holder.itemView");
            TextView textView2 = (TextView) view3.findViewById(b.f.oc);
            j.a((Object) textView2, "holder.itemView.tvAddress");
            textView2.setText(monitorDlvTasklistUi.getReceiverAddress());
            View view4 = dVar.itemView;
            j.a((Object) view4, "holder.itemView");
            ((TextView) view4.findViewById(b.f.oE)).setText("Kurir: " + monitorDlvTasklistUi.getCourierName());
            View view5 = dVar.itemView;
            j.a((Object) view5, "itemView");
            ((ImageView) view5.findViewById(b.f.jW)).setOnClickListener(new f(monitorDlvTasklistUi, dVar, this, monitorDlvTasklistUi, dVar, i));
            View view6 = dVar.itemView;
            j.a((Object) view6, "itemView");
            ((ConstraintLayout) view6.findViewById(b.f.dd)).setOnClickListener(new g(monitorDlvTasklistUi, dVar, this, monitorDlvTasklistUi, dVar, i));
            View view7 = dVar.itemView;
            j.a((Object) view7, "holder.itemView");
            String expectDeliveryTm = monitorDlvTasklistUi.getExpectDeliveryTm();
            if (expectDeliveryTm == null) {
                expectDeliveryTm = "2025-07-30T00:00:00.123Z";
            }
            String orderClaimTm = monitorDlvTasklistUi.getOrderClaimTm();
            if (orderClaimTm == null) {
                orderClaimTm = "2025-11-14T03:41:41.061Z";
            }
            boolean zA = a(view7, expectDeliveryTm, orderClaimTm);
            boolean z = true;
            if (j.a((Object) monitorDlvTasklistUi.getStatus(), (Object) "RETURN_REQUESTED")) {
                View view8 = dVar.itemView;
                j.a((Object) view8, "holder.itemView");
                TextView textView3 = (TextView) view8.findViewById(b.f.sX);
                j.a((Object) textView3, "holder.itemView.tvTimer");
                textView3.setVisibility(8);
                View view9 = dVar.itemView;
                j.a((Object) view9, "holder.itemView");
                TextView textView4 = (TextView) view9.findViewById(b.f.pC);
                j.a((Object) textView4, "holder.itemView.tvInfo");
                textView4.setVisibility(0);
                View view10 = dVar.itemView;
                j.a((Object) view10, "holder.itemView");
                TextView textView5 = (TextView) view10.findViewById(b.f.pC);
                j.a((Object) textView5, "holder.itemView.tvInfo");
                textView5.setText("Perlu dikembalikan");
                View view11 = dVar.itemView;
                j.a((Object) view11, "holder.itemView");
                TextView textView6 = (TextView) view11.findViewById(b.f.pC);
                j.a((Object) textView6, "holder.itemView.tvInfo");
                textView6.setTypeface(Typeface.defaultFromStyle(1));
                View view12 = dVar.itemView;
                j.a((Object) view12, "holder.itemView");
                ConstraintLayout constraintLayout = (ConstraintLayout) view12.findViewById(b.f.dE);
                j.a((Object) constraintLayout, "holder.itemView.clInfo");
                constraintLayout.setBackground(androidx.core.content.a.a(this.f, b.e.Q));
                View view13 = dVar.itemView;
                j.a((Object) view13, "holder.itemView");
                ((TextView) view13.findViewById(b.f.pC)).setTextColor(androidx.core.content.a.c(this.f, b.c.i));
                return;
            }
            String expectDeliveryTm2 = monitorDlvTasklistUi.getExpectDeliveryTm();
            if (expectDeliveryTm2 != null && !n.a((CharSequence) expectDeliveryTm2)) {
                z = false;
            }
            if (!z) {
                View view14 = dVar.itemView;
                j.a((Object) view14, "holder.itemView");
                TextView textView7 = (TextView) view14.findViewById(b.f.sX);
                j.a((Object) textView7, "holder.itemView.tvTimer");
                textView7.setVisibility(0);
                View view15 = dVar.itemView;
                j.a((Object) view15, "holder.itemView");
                TextView textView8 = (TextView) view15.findViewById(b.f.pC);
                j.a((Object) textView8, "holder.itemView.tvInfo");
                textView8.setVisibility(0);
                View view16 = dVar.itemView;
                j.a((Object) view16, "holder.itemView");
                TextView textView9 = (TextView) view16.findViewById(b.f.pC);
                j.a((Object) textView9, "holder.itemView.tvInfo");
                textView9.setText("Sisa Waktu");
                View view17 = dVar.itemView;
                j.a((Object) view17, "holder.itemView");
                TextView textView10 = (TextView) view17.findViewById(b.f.pC);
                j.a((Object) textView10, "holder.itemView.tvInfo");
                textView10.setTypeface(Typeface.defaultFromStyle(0));
                if (zA) {
                    View view18 = dVar.itemView;
                    j.a((Object) view18, "holder.itemView");
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) view18.findViewById(b.f.dE);
                    j.a((Object) constraintLayout2, "holder.itemView.clInfo");
                    constraintLayout2.setBackground(androidx.core.content.a.a(this.f, b.e.S));
                    View view19 = dVar.itemView;
                    j.a((Object) view19, "holder.itemView");
                    ((TextView) view19.findViewById(b.f.pC)).setTextColor(androidx.core.content.a.c(this.f, b.c.o));
                    View view20 = dVar.itemView;
                    j.a((Object) view20, "holder.itemView");
                    ((TextView) view20.findViewById(b.f.sX)).setTextColor(androidx.core.content.a.c(this.f, b.c.o));
                } else {
                    View view21 = dVar.itemView;
                    j.a((Object) view21, "holder.itemView");
                    ConstraintLayout constraintLayout3 = (ConstraintLayout) view21.findViewById(b.f.dE);
                    j.a((Object) constraintLayout3, "holder.itemView.clInfo");
                    constraintLayout3.setBackground(androidx.core.content.a.a(this.f, b.e.N));
                    View view22 = dVar.itemView;
                    j.a((Object) view22, "holder.itemView");
                    ((TextView) view22.findViewById(b.f.pC)).setTextColor(androidx.core.content.a.c(this.f, b.c.e));
                    View view23 = dVar.itemView;
                    j.a((Object) view23, "holder.itemView");
                    ((TextView) view23.findViewById(b.f.sX)).setTextColor(androidx.core.content.a.c(this.f, b.c.e));
                }
                if (!this.f12873d) {
                    a();
                }
            } else {
                View view24 = dVar.itemView;
                j.a((Object) view24, "holder.itemView");
                TextView textView11 = (TextView) view24.findViewById(b.f.sX);
                j.a((Object) textView11, "holder.itemView.tvTimer");
                textView11.setVisibility(8);
                View view25 = dVar.itemView;
                j.a((Object) view25, "holder.itemView");
                TextView textView12 = (TextView) view25.findViewById(b.f.pC);
                j.a((Object) textView12, "holder.itemView.tvInfo");
                textView12.setVisibility(8);
            }
            if (monitorDlvTasklistUi.getStartTimeMillis() == 0) {
                monitorDlvTasklistUi.setShowExtraInfo(false);
                monitorDlvTasklistUi.setStartTimeMillis(0L);
                View view26 = dVar.itemView;
                j.a((Object) view26, "holder.itemView");
                TextView textView13 = (TextView) view26.findViewById(b.f.qJ);
                j.a((Object) textView13, "holder.itemView.tvName");
                textView13.setText(monitorDlvTasklistUi.getReceiverName());
                View view27 = dVar.itemView;
                j.a((Object) view27, "holder.itemView");
                ImageView imageView = (ImageView) view27.findViewById(b.f.jW);
                j.a((Object) imageView, "holder.itemView.ivVisibility");
                imageView.setVisibility(0);
                return;
            }
            if (System.currentTimeMillis() - monitorDlvTasklistUi.getStartTimeMillis() >= 60000) {
                monitorDlvTasklistUi.setShowExtraInfo(false);
                monitorDlvTasklistUi.setStartTimeMillis(0L);
                View view28 = dVar.itemView;
                j.a((Object) view28, "holder.itemView");
                TextView textView14 = (TextView) view28.findViewById(b.f.qJ);
                j.a((Object) textView14, "holder.itemView.tvName");
                textView14.setText(monitorDlvTasklistUi.getReceiverName());
                View view29 = dVar.itemView;
                j.a((Object) view29, "holder.itemView");
                ImageView imageView2 = (ImageView) view29.findViewById(b.f.jW);
                j.a((Object) imageView2, "holder.itemView.ivVisibility");
                imageView2.setVisibility(0);
                return;
            }
            View view30 = dVar.itemView;
            j.a((Object) view30, "holder.itemView");
            TextView textView15 = (TextView) view30.findViewById(b.f.qJ);
            j.a((Object) textView15, "holder.itemView.tvName");
            textView15.setText(monitorDlvTasklistUi.getUnMaskName());
            View view31 = dVar.itemView;
            j.a((Object) view31, "holder.itemView");
            ImageView imageView3 = (ImageView) view31.findViewById(b.f.jW);
            j.a((Object) imageView3, "holder.itemView.ivVisibility");
            imageView3.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ar$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/MonitorDeliveryAdapter$onBindViewHolder$1$1$1", "id/anteraja/maa/agent/view/adapter/MonitorDeliveryAdapter$$special$$inlined$let$lambda$1"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MonitorDlvTasklistUi f12876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f12877b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ MonitorDeliveryAdapter f12878c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ MonitorDlvTasklistUi f12879d;
        final /* synthetic */ d e;
        final /* synthetic */ int f;

        f(MonitorDlvTasklistUi monitorDlvTasklistUi, d dVar, MonitorDeliveryAdapter monitorDeliveryAdapter, MonitorDlvTasklistUi monitorDlvTasklistUi2, d dVar2, int i) {
            this.f12876a = monitorDlvTasklistUi;
            this.f12877b = dVar;
            this.f12878c = monitorDeliveryAdapter;
            this.f12879d = monitorDlvTasklistUi2;
            this.e = dVar2;
            this.f = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f12878c.getH().a(this.f12876a, this.f);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ar$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/MonitorDeliveryAdapter$onBindViewHolder$1$1$2", "id/anteraja/maa/agent/view/adapter/MonitorDeliveryAdapter$$special$$inlined$let$lambda$2"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MonitorDlvTasklistUi f12880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f12881b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ MonitorDeliveryAdapter f12882c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ MonitorDlvTasklistUi f12883d;
        final /* synthetic */ d e;
        final /* synthetic */ int f;

        g(MonitorDlvTasklistUi monitorDlvTasklistUi, d dVar, MonitorDeliveryAdapter monitorDeliveryAdapter, MonitorDlvTasklistUi monitorDlvTasklistUi2, d dVar2, int i) {
            this.f12880a = monitorDlvTasklistUi;
            this.f12881b = dVar;
            this.f12882c = monitorDeliveryAdapter;
            this.f12883d = monitorDlvTasklistUi2;
            this.e = dVar2;
            this.f = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f12882c.getH().b(this.f12880a, this.f);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ar$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"id/anteraja/maa/agent/view/adapter/MonitorDeliveryAdapter$startTimer$1", "Ljava/lang/Runnable;", "run", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MonitorDeliveryAdapter.this.notifyDataSetChanged();
            MonitorDeliveryAdapter.this.f12872c.postDelayed(this, 1000L);
        }
    }

    public final void a() {
        this.f12873d = true;
        this.f12872c.post(new h());
    }

    public final void a(int i, UmaxDlvDetails umaxDlvDetails) {
        j.c(umaxDlvDetails, "newValue");
        if (i != -1) {
            MonitorDlvTasklistUi monitorDlvTasklistUi = this.f12871b.get(i);
            if (monitorDlvTasklistUi != null) {
                monitorDlvTasklistUi.setUnMaskName(umaxDlvDetails.getReceiverName());
            }
            MonitorDlvTasklistUi monitorDlvTasklistUi2 = this.f12871b.get(i);
            if (monitorDlvTasklistUi2 != null) {
                monitorDlvTasklistUi2.setUnMaskPhone(umaxDlvDetails.getReceiverPhone());
            }
            MonitorDlvTasklistUi monitorDlvTasklistUi3 = this.f12871b.get(i);
            if (monitorDlvTasklistUi3 != null) {
                monitorDlvTasklistUi3.setShowExtraInfo(true);
            }
            MonitorDlvTasklistUi monitorDlvTasklistUi4 = this.f12871b.get(i);
            if (monitorDlvTasklistUi4 != null) {
                monitorDlvTasklistUi4.setStartTimeMillis(System.currentTimeMillis());
            }
            notifyItemChanged(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0174 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0176 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean a(android.view.View r24, java.lang.String r25, java.lang.String r26) {
        /*
            Method dump skipped, instruction units count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.adapter.MonitorDeliveryAdapter.a(android.view.View, java.lang.String, java.lang.String):boolean");
    }

    public final long a(String str) {
        j.c(str, "dateStr");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        Date date = simpleDateFormat.parse(str);
        if (date != null) {
            return date.getTime();
        }
        return 0L;
    }

    public final void a(int i, List<MonitorDlvTasklistUi> list, boolean z) {
        j.c(list, "newList");
        if (!z) {
            i = 0;
        }
        int size = list.size();
        while (i < size) {
            this.f12871b.add(list.get(i));
            notifyItemInserted(kotlin.collections.j.a((List) this.f12871b));
            i++;
        }
    }

    public final void a(List<MonitorDlvTasklistUi> list) {
        j.c(list, "tasks");
        int size = this.f12871b.size();
        this.f12871b.clear();
        notifyItemRangeRemoved(0, size);
        this.f12871b.addAll(list);
        notifyItemRangeInserted(0, list.size());
    }

    public final void b() {
        this.f12871b.add(null);
        notifyItemInserted(kotlin.collections.j.a((List) this.f12871b));
    }

    public final void c() {
        if (this.f12871b.size() > 0) {
            ArrayList<MonitorDlvTasklistUi> arrayList = this.f12871b;
            if (arrayList.get(kotlin.collections.j.a((List) arrayList)) == null) {
                this.f12871b.remove((Object) null);
                notifyItemRemoved(kotlin.collections.j.a((List) this.f12871b));
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ar$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MonitorDeliveryAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static class d extends RecyclerView.x {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(View view) {
            super(view);
            j.c(view, "itemView");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ar$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MonitorDeliveryAdapter$ViewHolderLoading;", "Lid/anteraja/maa/agent/view/adapter/MonitorDeliveryAdapter$ViewHolder;", "itemView", "Landroid/view/View;", "(Lid/anteraja/maa/agent/view/adapter/MonitorDeliveryAdapter;Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class e extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MonitorDeliveryAdapter f12875a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(MonitorDeliveryAdapter monitorDeliveryAdapter, View view) {
            super(view);
            j.c(view, "itemView");
            this.f12875a = monitorDeliveryAdapter;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ar$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MonitorDeliveryAdapter$ListItemHolder;", "Lid/anteraja/maa/agent/view/adapter/MonitorDeliveryAdapter$ViewHolder;", "itemView", "Landroid/view/View;", "(Lid/anteraja/maa/agent/view/adapter/MonitorDeliveryAdapter;Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class c extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MonitorDeliveryAdapter f12874a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(MonitorDeliveryAdapter monitorDeliveryAdapter, View view) {
            super(view);
            j.c(view, "itemView");
            this.f12874a = monitorDeliveryAdapter;
        }
    }
}
