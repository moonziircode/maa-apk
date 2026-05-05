package id.anteraja.maa.agent.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.oo;
import id.anteraja.maa.agent.model.MaaHistoryTracking;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ao, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\rH\u0016J\u0018\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\rH\u0016J\u001e\u0010\u0016\u001a\u00020\u000f2\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007R*\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaTrackingAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/MaaTrackingAdapter$TrackingHistoryHolder;", "()V", "trackingHistoryList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaHistoryTracking;", "Lkotlin/collections/ArrayList;", "getTrackingHistoryList", "()Ljava/util/ArrayList;", "setTrackingHistoryList", "(Ljava/util/ArrayList;)V", "getItemCount", BuildConfig.FLAVOR, "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "refresh", "listTracking", "TrackingHistoryHolder", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaTrackingAdapter extends RecyclerView.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<MaaHistoryTracking> f12859a = new ArrayList<>();

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        oo ooVarA = oo.a(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        j.a((Object) ooVarA, "MaaTrackingListItemBindi…tInflater, parent, false)");
        return new a(ooVarA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        j.c(aVar, "holder");
        MaaHistoryTracking maaHistoryTracking = this.f12859a.get(i);
        j.a((Object) maaHistoryTracking, "trackingHistoryList[position]");
        aVar.a(this.f12859a, maaHistoryTracking, aVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f12859a.size();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.ao$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J&\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0000H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaTrackingAdapter$TrackingHistoryHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/anteraja/maa/agent/databinding/MaaTrackingListItemBinding;", "(Lid/anteraja/maa/agent/databinding/MaaTrackingListItemBinding;)V", "bind", BuildConfig.FLAVOR, "trackingHistoryList", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/MaaHistoryTracking;", "trackingHistory", "holder", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final oo f12860a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(oo ooVar) {
            super(ooVar.d());
            j.c(ooVar, "binding");
            this.f12860a = ooVar;
        }

        public final void a(List<MaaHistoryTracking> list, MaaHistoryTracking maaHistoryTracking, a aVar) {
            j.c(list, "trackingHistoryList");
            j.c(maaHistoryTracking, "trackingHistory");
            j.c(aVar, "holder");
            aVar.f12860a.a(maaHistoryTracking);
            aVar.f12860a.f11974d.bringToFront();
            if (list.indexOf(maaHistoryTracking) == 0) {
                aVar.f12860a.f11974d.setBackgroundResource(b.e.D);
                View view = aVar.f12860a.h;
                j.a((Object) view, "holder.binding.vVerLine2Tracking");
                view.setVisibility(8);
                FontTextView fontTextView = aVar.f12860a.f;
                String string = CommonLib.f16471b.a().getString(b.l.ca);
                j.a((Object) string, "CommonLib.mContext.getSt…(R.string.open_sans_bold)");
                fontTextView.setFontName(string);
                int trackingCode = maaHistoryTracking.getTrackingCode();
                if (trackingCode == 250) {
                    aVar.f12860a.f.setTextColor(androidx.core.content.a.c(new CommonLib().a(), b.c.r));
                } else if (trackingCode == 430) {
                    aVar.f12860a.f.setTextColor(androidx.core.content.a.c(new CommonLib().a(), b.c.q));
                } else {
                    aVar.f12860a.f.setTextColor(androidx.core.content.a.c(new CommonLib().a(), b.c.s));
                }
            } else {
                aVar.f12860a.f11974d.setBackgroundResource(b.e.C);
                View view2 = aVar.f12860a.h;
                j.a((Object) view2, "holder.binding.vVerLine2Tracking");
                view2.setVisibility(0);
            }
            FontTextView fontTextView2 = aVar.f12860a.f;
            j.a((Object) fontTextView2, "holder.binding.tvStatusCourierTracking");
            fontTextView2.setText(maaHistoryTracking.getMessage());
            Date date = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ").parse(maaHistoryTracking.getTimestamp());
            StringUtils stringUtils = StringUtils.f16651a;
            j.a((Object) date, "date1");
            String strA = stringUtils.a(date, "EEEE, dd MMMM yyyy H:mm", (Locale) null);
            FontTextView fontTextView3 = aVar.f12860a.e;
            j.a((Object) fontTextView3, "holder.binding.tvDateTimeCourierTracking");
            fontTextView3.setText(strA);
            if (list.size() - 1 == list.indexOf(maaHistoryTracking)) {
                aVar.f12860a.g.setBackgroundColor(-1);
                View view3 = aVar.f12860a.i;
                j.a((Object) view3, "holder.binding.vVerLine3Tracking");
                view3.setVisibility(8);
                return;
            }
            View view4 = aVar.f12860a.i;
            j.a((Object) view4, "holder.binding.vVerLine3Tracking");
            view4.setVisibility(0);
        }
    }

    public final void a(ArrayList<MaaHistoryTracking> arrayList) {
        j.c(arrayList, "listTracking");
        this.f12859a.clear();
        this.f12859a.addAll(arrayList);
        notifyDataSetChanged();
    }
}
