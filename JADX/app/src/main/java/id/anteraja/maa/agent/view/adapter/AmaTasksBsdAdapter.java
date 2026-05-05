package id.anteraja.maa.agent.view.adapter;

import android.content.Context;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.common.utils.StringUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.b, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005$%&'(B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001a\u0010\u0014\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rj\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e`\u000fJ\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0016H\u0016J\u0018\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0016H\u0016J\u001e\u0010\u001f\u001a\u00020\u00182\u0016\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fJ\u001e\u0010!\u001a\u00020\u00182\u0016\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fJ\u001e\u0010#\u001a\u00020\u00182\u0016\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\"\u0010\f\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rj\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/AmaTasksBsdAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/AmaTasksBsdAdapter$ViewHolder;", "context", "Landroid/content/Context;", "listener", "Lid/anteraja/maa/agent/view/adapter/AmaTasksBsdAdapter$AmaTaskBsdListener;", "(Landroid/content/Context;Lid/anteraja/maa/agent/view/adapter/AmaTasksBsdAdapter$AmaTaskBsdListener;)V", "checkedList", "Landroid/util/SparseBooleanArray;", "getContext", "()Landroid/content/Context;", "listTask", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaTask;", "Lkotlin/collections/ArrayList;", "getListener", "()Lid/anteraja/maa/agent/view/adapter/AmaTasksBsdAdapter$AmaTaskBsdListener;", "selectedAll", BuildConfig.FLAVOR, "getCheckedList", "getItemCount", BuildConfig.FLAVOR, "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "refresh", "newOrder", "selectAll", "tasks", "unSelectAll", "AmaTaskBsdListener", "Companion", "ItemViewHolder", "LoadingViewHolder", "ViewHolder", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class AmaTasksBsdAdapter extends RecyclerView.a<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f12981a = new b(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<MaaTask> f12982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseBooleanArray f12983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f12984d;
    private final Context e;
    private final a f;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.b$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&¨\u0006\t"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/AmaTasksBsdAdapter$AmaTaskBsdListener;", BuildConfig.FLAVOR, "onCheckItem", BuildConfig.FLAVOR, "position", BuildConfig.FLAVOR, "isAllCheck", BuildConfig.FLAVOR, "isChecked", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface a {
        void a(int i, boolean z, boolean z2);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final a getF() {
        return this.f;
    }

    public AmaTasksBsdAdapter(Context context, a aVar) {
        j.c(context, "context");
        j.c(aVar, "listener");
        this.e = context;
        this.f = aVar;
        this.f12982b = new ArrayList<>(new ArrayList());
        this.f12983c = new SparseBooleanArray();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.b$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/AmaTasksBsdAdapter$Companion;", BuildConfig.FLAVOR, "()V", "VIEW_LOADING", BuildConfig.FLAVOR, "VIEW_TASKLIST", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(g gVar) {
            this();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public d onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i == 0) {
            View viewInflate = layoutInflaterFrom.inflate(b.g.f11207b, viewGroup, false);
            j.a((Object) viewInflate, "layoutInflater.inflate(\n…lse\n                    )");
            return new d(viewInflate);
        }
        View viewInflate2 = layoutInflaterFrom.inflate(b.g.di, viewGroup, false);
        j.a((Object) viewInflate2, "layoutInflater.inflate(\n…lse\n                    )");
        return new c(this, viewInflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f12982b.size();
    }

    public final void a(ArrayList<MaaTask> arrayList) {
        j.c(arrayList, "newOrder");
        this.f12982b.clear();
        this.f12982b.addAll(arrayList);
        this.f12983c.clear();
        notifyDataSetChanged();
    }

    public final void b(ArrayList<MaaTask> arrayList) {
        j.c(arrayList, "tasks");
        this.f12984d = true;
        this.f12982b.clear();
        this.f12982b.addAll(arrayList);
        notifyDataSetChanged();
    }

    public final void c(ArrayList<MaaTask> arrayList) {
        j.c(arrayList, "tasks");
        this.f12984d = false;
        this.f12982b.clear();
        this.f12982b.addAll(arrayList);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(d dVar, int i) {
        j.c(dVar, "holder");
        MaaTask maaTask = this.f12982b.get(i);
        if (maaTask != null) {
            j.a((Object) maaTask.getItems().get(0), "task.items[0]");
            View view = dVar.itemView;
            j.a((Object) view, "holder.itemView");
            TextView textView = (TextView) view.findViewById(b.f.as);
            j.a((Object) textView, "holder.itemView.awb");
            String waybillNo = maaTask.getWaybillNo();
            if (waybillNo == null) {
                waybillNo = "-";
            }
            textView.setText(waybillNo);
            View view2 = dVar.itemView;
            j.a((Object) view2, "holder.itemView");
            TextView textView2 = (TextView) view2.findViewById(b.f.av);
            j.a((Object) textView2, "holder.itemView.bookId");
            textView2.setText(maaTask.getSourceOrderNo());
            View view3 = dVar.itemView;
            j.a((Object) view3, "holder.itemView");
            TextView textView3 = (TextView) view3.findViewById(b.f.uE);
            j.a((Object) textView3, "holder.itemView.weight");
            Context context = this.e;
            int i2 = b.l.bu;
            StringCompanionObject stringCompanionObject = StringCompanionObject.f17404a;
            Locale locale = Locale.US;
            j.a((Object) locale, "Locale.US");
            String str = String.format(locale, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(maaTask.getParcelTotalWeight())}, 1));
            j.b(str, "java.lang.String.format(locale, format, *args)");
            textView3.setText(context.getString(i2, str));
            View view4 = dVar.itemView;
            j.a((Object) view4, "holder.itemView");
            TextView textView4 = (TextView) view4.findViewById(b.f.my);
            j.a((Object) textView4, "holder.itemView.shipment");
            textView4.setText(maaTask.getProductCode());
            View view5 = dVar.itemView;
            j.a((Object) view5, "holder.itemView");
            TextView textView5 = (TextView) view5.findViewById(b.f.re);
            j.a((Object) textView5, "holder.itemView.tvOngkir");
            textView5.setText(StringUtils.f16651a.d(String.valueOf(maaTask.getDeliveryPrice())));
            View view6 = dVar.itemView;
            j.a((Object) view6, "holder.itemView");
            ((CheckBox) view6.findViewById(b.f.ce)).setChecked(this.f12984d);
            this.f12983c.put(i, this.f12984d);
            this.f.a(i, !(this.f12983c.indexOfValue(false) >= 0), this.f12983c.indexOfValue(true) >= 0);
            View view7 = dVar.itemView;
            j.a((Object) view7, "holder.itemView");
            CheckBox checkBox = (CheckBox) view7.findViewById(b.f.ce);
            if (checkBox == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.widget.CheckBox");
            }
            if (checkBox.isChecked()) {
                View view8 = dVar.itemView;
                j.a((Object) view8, "holder.itemView");
                ((ConstraintLayout) view8.findViewById(b.f.dW)).setBackgroundResource(b.e.W);
            } else {
                View view9 = dVar.itemView;
                j.a((Object) view9, "holder.itemView");
                ((ConstraintLayout) view9.findViewById(b.f.dW)).setBackgroundResource(b.e.U);
            }
            if (j.a((Object) maaTask.getPaymentStatus(), (Object) "PAID")) {
                View view10 = dVar.itemView;
                j.a((Object) view10, "holder.itemView");
                TextView textView6 = (TextView) view10.findViewById(b.f.ll);
                j.a((Object) textView6, "holder.itemView.paidState");
                textView6.setBackground(androidx.core.content.a.a(this.e, b.e.N));
                View view11 = dVar.itemView;
                j.a((Object) view11, "holder.itemView");
                TextView textView7 = (TextView) view11.findViewById(b.f.ll);
                j.a((Object) textView7, "holder.itemView.paidState");
                ((TextView) textView7.findViewById(b.f.ll)).setTextColor(androidx.core.content.a.c(this.e, b.c.e));
                View view12 = dVar.itemView;
                j.a((Object) view12, "holder.itemView");
                TextView textView8 = (TextView) view12.findViewById(b.f.ll);
                j.a((Object) textView8, "holder.itemView.paidState");
                textView8.setText("Sudah Bayar");
            } else {
                View view13 = dVar.itemView;
                j.a((Object) view13, "holder.itemView");
                TextView textView9 = (TextView) view13.findViewById(b.f.ll);
                j.a((Object) textView9, "holder.itemView.paidState");
                textView9.setBackground(androidx.core.content.a.a(this.e, b.e.T));
                View view14 = dVar.itemView;
                j.a((Object) view14, "holder.itemView");
                ((TextView) view14.findViewById(b.f.ll)).setTextColor(androidx.core.content.a.c(this.e, b.c.f11193d));
                View view15 = dVar.itemView;
                j.a((Object) view15, "holder.itemView");
                TextView textView10 = (TextView) view15.findViewById(b.f.ll);
                j.a((Object) textView10, "holder.itemView.paidState");
                textView10.setText("Belum Bayar");
            }
            View view16 = dVar.itemView;
            j.a((Object) view16, "holder.itemView");
            ((CheckBox) view16.findViewById(b.f.ce)).setOnClickListener(new e(maaTask, dVar, i));
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.b$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/adapter/AmaTasksBsdAdapter$onBindViewHolder$1$1$1", "id/anteraja/maa/agent/view/adapter/AmaTasksBsdAdapter$$special$$inlined$let$lambda$1"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaaTask f12987b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d f12988c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f12989d;

        e(MaaTask maaTask, d dVar, int i) {
            this.f12987b = maaTask;
            this.f12988c = dVar;
            this.f12989d = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SparseBooleanArray sparseBooleanArray = AmaTasksBsdAdapter.this.f12983c;
            int i = this.f12989d;
            if (view == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.widget.CheckBox");
            }
            CheckBox checkBox = (CheckBox) view;
            sparseBooleanArray.put(i, checkBox.isChecked());
            if (checkBox.isChecked()) {
                View view2 = this.f12988c.itemView;
                j.a((Object) view2, "holder.itemView");
                ((ConstraintLayout) view2.findViewById(b.f.dW)).setBackgroundResource(b.e.W);
            } else {
                View view3 = this.f12988c.itemView;
                j.a((Object) view3, "holder.itemView");
                ((ConstraintLayout) view3.findViewById(b.f.dW)).setBackgroundResource(b.e.U);
            }
            AmaTasksBsdAdapter.this.f12983c.size();
            AmaTasksBsdAdapter.this.getF().a(this.f12989d, !(AmaTasksBsdAdapter.this.f12983c.indexOfValue(false) >= 0), AmaTasksBsdAdapter.this.f12983c.indexOfValue(true) >= 0);
        }
    }

    public final ArrayList<MaaTask> a() {
        ArrayList<MaaTask> arrayList = this.f12982b;
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        for (Object obj : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                kotlin.collections.j.b();
            }
            if (this.f12983c.get(i)) {
                arrayList2.add(obj);
            }
            i = i2;
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.b$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/AmaTasksBsdAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Landroid/view/View;", "(Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static class d extends RecyclerView.x {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(View view) {
            super(view);
            j.c(view, "binding");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.b$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/AmaTasksBsdAdapter$LoadingViewHolder;", "Lid/anteraja/maa/agent/view/adapter/AmaTasksBsdAdapter$ViewHolder;", "itemView", "Landroid/view/View;", "(Lid/anteraja/maa/agent/view/adapter/AmaTasksBsdAdapter;Landroid/view/View;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public final class c extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AmaTasksBsdAdapter f12985a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AmaTasksBsdAdapter amaTasksBsdAdapter, View view) {
            super(view);
            j.c(view, "itemView");
            this.f12985a = amaTasksBsdAdapter;
        }
    }
}
