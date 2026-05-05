package id.anteraja.maa.agent.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b.mm;
import id.anteraja.maa.agent.viewmodel.MaaDistrictViewModel;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.maa.db.service.model.District;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.s, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B%\u0012\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000bH\u0016J\u0018\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000bH\u0016J\u001e\u0010\u0014\u001a\u00020\r2\u0016\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaDistrictAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lid/anteraja/maa/agent/view/adapter/MaaDistrictAdapter$DistrictHolder;", "districtList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/db/service/model/MaaDistrict;", "Lkotlin/collections/ArrayList;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaDistrictViewModel;", "(Ljava/util/ArrayList;Lid/anteraja/maa/agent/viewmodel/MaaDistrictViewModel;)V", "getItemCount", BuildConfig.FLAVOR, "onBindViewHolder", BuildConfig.FLAVOR, "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "updateData", "newData", "DistrictHolder", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDistrictAdapter extends RecyclerView.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<District> f13148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MaaDistrictViewModel f13149b;

    public MaaDistrictAdapter(ArrayList<District> arrayList, MaaDistrictViewModel maaDistrictViewModel) {
        j.c(arrayList, "districtList");
        j.c(maaDistrictViewModel, "viewModel");
        this.f13148a = arrayList;
        this.f13149b = maaDistrictViewModel;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        j.c(viewGroup, "parent");
        mm mmVarA = mm.a(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        j.a((Object) mmVarA, "MaaDistrictListItemBindi…tInflater, parent, false)");
        return new a(mmVarA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        j.c(aVar, "holder");
        District district = this.f13148a.get(i);
        j.a((Object) district, "districtList[position]");
        aVar.a(district, aVar, this.f13149b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public int getItemCount() {
        return this.f13148a.size();
    }

    public final void a(ArrayList<District> arrayList) {
        j.c(arrayList, "newData");
        this.f13148a = arrayList;
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.s$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, d2 = {"Lid/anteraja/maa/agent/view/adapter/MaaDistrictAdapter$DistrictHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lid/anteraja/maa/agent/databinding/MaaDistrictListItemBinding;", "(Lid/anteraja/maa/agent/databinding/MaaDistrictListItemBinding;)V", "getBinding", "()Lid/anteraja/maa/agent/databinding/MaaDistrictListItemBinding;", "bind", BuildConfig.FLAVOR, "district", "Lid/anteraja/maa/db/service/model/MaaDistrict;", "holder", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaDistrictViewModel;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a extends RecyclerView.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final mm f13150a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(mm mmVar) {
            super(mmVar.d());
            j.c(mmVar, "binding");
            this.f13150a = mmVar;
        }

        public final void a(District district, a aVar, MaaDistrictViewModel maaDistrictViewModel) {
            j.c(district, "district");
            j.c(aVar, "holder");
            j.c(maaDistrictViewModel, "viewModel");
            aVar.f13150a.a(district);
            aVar.f13150a.f11916d.setOnClickListener(new ViewOnClickListenerC0242a(maaDistrictViewModel, aVar));
            FontTextView fontTextView = aVar.f13150a.f11916d;
            j.a((Object) fontTextView, "holder.binding.tvDistrictName");
            fontTextView.setText(district.getFullName());
        }

        /* JADX INFO: renamed from: id.anteraja.maa.agent.view.a.s$a$a, reason: collision with other inner class name */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
        static final class ViewOnClickListenerC0242a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ MaaDistrictViewModel f13151a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f13152b;

            ViewOnClickListenerC0242a(MaaDistrictViewModel maaDistrictViewModel, a aVar) {
                this.f13151a = maaDistrictViewModel;
                this.f13152b = aVar;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13151a.b().b(Integer.valueOf(this.f13152b.getAdapterPosition()));
                this.f13151a.c().b(true);
            }
        }
    }
}
