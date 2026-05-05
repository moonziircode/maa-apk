package id.anteraja.maa.agent.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b.pf;
import id.anteraja.maa.agent.model.MaaHistoryTracking;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.bb, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\rH\u0016J\u0018\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\rH\u0016J\u001e\u0010\u0016\u001a\u00020\u000f2\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007R*\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/TrackingAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/TrackingAdapter$TrackingHolder;", "()V", "trackingList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaHistoryTracking;", "Lkotlin/collections/ArrayList;", "getTrackingList", "()Ljava/util/ArrayList;", "setTrackingList", "(Ljava/util/ArrayList;)V", "getItemCount", BuildConfig.FLAVOR, "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "refresh", "listTracking", "TrackingHolder", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class TrackingAdapter extends RecyclerView.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<MaaHistoryTracking> f13001a = new ArrayList<>();

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        pf pfVarA = pf.a(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        j.a((Object) pfVarA, "TrackingItemBinding.infl…tInflater, parent, false)");
        return new a(pfVarA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        j.c(aVar, "holder");
        MaaHistoryTracking maaHistoryTracking = this.f13001a.get(i);
        j.a((Object) maaHistoryTracking, "trackingList[position]");
        aVar.a(this.f13001a, maaHistoryTracking, aVar, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f13001a.size();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.bb$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J,\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/TrackingAdapter$TrackingHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/anteraja/maa/agent/databinding/TrackingItemBinding;", "(Lid/anteraja/maa/agent/databinding/TrackingItemBinding;)V", "bind", BuildConfig.FLAVOR, "itemList", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/MaaHistoryTracking;", "item", "holder", "position", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final pf f13002a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(pf pfVar) {
            super(pfVar.d());
            j.c(pfVar, "binding");
            this.f13002a = pfVar;
        }

        public final void a(List<MaaHistoryTracking> list, MaaHistoryTracking maaHistoryTracking, a aVar, int i) {
            j.c(list, "itemList");
            j.c(maaHistoryTracking, "item");
            j.c(aVar, "holder");
            FontTextView fontTextView = aVar.f13002a.j;
            j.a((Object) fontTextView, "holder.binding.tvStatus");
            fontTextView.setText(maaHistoryTracking.getMessage());
            Date date = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ").parse(maaHistoryTracking.getTimestamp());
            StringUtils stringUtils = StringUtils.f16651a;
            j.a((Object) date, "date1");
            String strA = stringUtils.a(date, "EEEE, dd MMMM yyyy", (Locale) null);
            FontTextView fontTextView2 = aVar.f13002a.i;
            j.a((Object) fontTextView2, "holder.binding.tvLoc");
            fontTextView2.setText(strA);
            String strA2 = StringUtils.f16651a.a(date, "H:mm", (Locale) null);
            FontTextView fontTextView3 = aVar.f13002a.h;
            j.a((Object) fontTextView3, "holder.binding.tvDate");
            fontTextView3.setText(strA2);
            if (i == 0) {
                if (i == list.size() - 1) {
                    ImageView imageView = aVar.f13002a.f;
                    j.a((Object) imageView, "holder.binding.ivStartTracking");
                    imageView.setVisibility(0);
                    View view = aVar.f13002a.l;
                    j.a((Object) view, "holder.binding.vDotLineTop");
                    view.setVisibility(8);
                    View view2 = aVar.f13002a.k;
                    j.a((Object) view2, "holder.binding.vDotLineBottom");
                    view2.setVisibility(8);
                    View view3 = aVar.f13002a.n;
                    j.a((Object) view3, "holder.binding.vLineMagentaTop");
                    view3.setVisibility(8);
                    View view4 = aVar.f13002a.m;
                    j.a((Object) view4, "holder.binding.vLineMagentaBottom");
                    view4.setVisibility(8);
                    ImageView imageView2 = aVar.f13002a.g;
                    j.a((Object) imageView2, "holder.binding.ivStatusTracking");
                    imageView2.setVisibility(8);
                    return;
                }
                if (i == list.size() - 2) {
                    ImageView imageView3 = aVar.f13002a.f;
                    j.a((Object) imageView3, "holder.binding.ivStartTracking");
                    imageView3.setVisibility(8);
                    View view5 = aVar.f13002a.l;
                    j.a((Object) view5, "holder.binding.vDotLineTop");
                    view5.setVisibility(8);
                    View view6 = aVar.f13002a.k;
                    j.a((Object) view6, "holder.binding.vDotLineBottom");
                    view6.setVisibility(0);
                    View view7 = aVar.f13002a.n;
                    j.a((Object) view7, "holder.binding.vLineMagentaTop");
                    view7.setVisibility(8);
                    View view8 = aVar.f13002a.m;
                    j.a((Object) view8, "holder.binding.vLineMagentaBottom");
                    view8.setVisibility(8);
                    ImageView imageView4 = aVar.f13002a.g;
                    j.a((Object) imageView4, "holder.binding.ivStatusTracking");
                    imageView4.setVisibility(0);
                    return;
                }
                ImageView imageView5 = aVar.f13002a.f;
                j.a((Object) imageView5, "holder.binding.ivStartTracking");
                imageView5.setVisibility(8);
                View view9 = aVar.f13002a.l;
                j.a((Object) view9, "holder.binding.vDotLineTop");
                view9.setVisibility(8);
                View view10 = aVar.f13002a.k;
                j.a((Object) view10, "holder.binding.vDotLineBottom");
                view10.setVisibility(8);
                View view11 = aVar.f13002a.n;
                j.a((Object) view11, "holder.binding.vLineMagentaTop");
                view11.setVisibility(8);
                View view12 = aVar.f13002a.m;
                j.a((Object) view12, "holder.binding.vLineMagentaBottom");
                view12.setVisibility(0);
                ImageView imageView6 = aVar.f13002a.g;
                j.a((Object) imageView6, "holder.binding.ivStatusTracking");
                imageView6.setVisibility(0);
                return;
            }
            if (i == list.size() - 1) {
                ImageView imageView7 = aVar.f13002a.f;
                j.a((Object) imageView7, "holder.binding.ivStartTracking");
                imageView7.setVisibility(0);
                View view13 = aVar.f13002a.l;
                j.a((Object) view13, "holder.binding.vDotLineTop");
                view13.setVisibility(0);
                View view14 = aVar.f13002a.k;
                j.a((Object) view14, "holder.binding.vDotLineBottom");
                view14.setVisibility(8);
                View view15 = aVar.f13002a.n;
                j.a((Object) view15, "holder.binding.vLineMagentaTop");
                view15.setVisibility(8);
                View view16 = aVar.f13002a.m;
                j.a((Object) view16, "holder.binding.vLineMagentaBottom");
                view16.setVisibility(8);
                ImageView imageView8 = aVar.f13002a.g;
                j.a((Object) imageView8, "holder.binding.ivStatusTracking");
                imageView8.setVisibility(8);
                return;
            }
            if (i == list.size() - 2) {
                ImageView imageView9 = aVar.f13002a.f;
                j.a((Object) imageView9, "holder.binding.ivStartTracking");
                imageView9.setVisibility(8);
                View view17 = aVar.f13002a.l;
                j.a((Object) view17, "holder.binding.vDotLineTop");
                view17.setVisibility(8);
                View view18 = aVar.f13002a.k;
                j.a((Object) view18, "holder.binding.vDotLineBottom");
                view18.setVisibility(0);
                View view19 = aVar.f13002a.n;
                j.a((Object) view19, "holder.binding.vLineMagentaTop");
                view19.setVisibility(0);
                View view20 = aVar.f13002a.m;
                j.a((Object) view20, "holder.binding.vLineMagentaBottom");
                view20.setVisibility(8);
                ImageView imageView10 = aVar.f13002a.g;
                j.a((Object) imageView10, "holder.binding.ivStatusTracking");
                imageView10.setVisibility(0);
                return;
            }
            ImageView imageView11 = aVar.f13002a.f;
            j.a((Object) imageView11, "holder.binding.ivStartTracking");
            imageView11.setVisibility(8);
            View view21 = aVar.f13002a.l;
            j.a((Object) view21, "holder.binding.vDotLineTop");
            view21.setVisibility(8);
            View view22 = aVar.f13002a.k;
            j.a((Object) view22, "holder.binding.vDotLineBottom");
            view22.setVisibility(8);
            View view23 = aVar.f13002a.n;
            j.a((Object) view23, "holder.binding.vLineMagentaTop");
            view23.setVisibility(0);
            View view24 = aVar.f13002a.m;
            j.a((Object) view24, "holder.binding.vLineMagentaBottom");
            view24.setVisibility(0);
            ImageView imageView12 = aVar.f13002a.g;
            j.a((Object) imageView12, "holder.binding.ivStatusTracking");
            imageView12.setVisibility(0);
        }
    }

    public final void a(ArrayList<MaaHistoryTracking> arrayList) {
        j.c(arrayList, "listTracking");
        this.f13001a.clear();
        this.f13001a.addAll(arrayList);
        notifyDataSetChanged();
    }
}
