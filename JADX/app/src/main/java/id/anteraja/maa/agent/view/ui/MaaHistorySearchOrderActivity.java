package id.anteraja.maa.agent.view.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.br;
import id.anteraja.maa.agent.model.MaaPaket;
import id.anteraja.maa.agent.view.adapter.MaaHistorySearchAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0016H\u0002J\u0012\u0010\u0018\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014J\b\u0010\u001b\u001a\u00020\u0016H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaHistorySearchOrderActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaHistorySearchOrderBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaHistorySearchOrderBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaHistorySearchOrderBinding;)V", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/MaaHistorySearchAdapter;", "getListAdapter", "()Lid/anteraja/maa/agent/view/adapter/MaaHistorySearchAdapter;", "setListAdapter", "(Lid/anteraja/maa/agent/view/adapter/MaaHistorySearchAdapter;)V", "orderList", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaPaket;", "Lkotlin/collections/ArrayList;", "orderListFixed", BuildConfig.FLAVOR, "bindViewEvent", BuildConfig.FLAVOR, "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "populateList", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaHistorySearchOrderActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public br f13624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaHistorySearchAdapter f13625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<MaaPaket> f13626c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<MaaPaket> f13627d = new ArrayList();

    public final br a() {
        br brVar = this.f13624a;
        if (brVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return brVar;
    }

    public final MaaHistorySearchAdapter b() {
        MaaHistorySearchAdapter maaHistorySearchAdapter = this.f13625b;
        if (maaHistorySearchAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        return maaHistorySearchAdapter;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.P, (androidx.databinding.d) null);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…istory_search_order,null)");
        this.f13624a = (br) viewDataBindingA;
        c();
        d();
    }

    private final void c() {
        e();
        this.f13627d = kotlin.collections.j.b((Collection) this.f13626c);
        br brVar = this.f13624a;
        if (brVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        RecyclerView recyclerView = brVar.k;
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        MaaHistorySearchAdapter maaHistorySearchAdapter = this.f13625b;
        if (maaHistorySearchAdapter == null) {
            kotlin.jvm.internal.j.b("listAdapter");
        }
        recyclerView.setAdapter(maaHistorySearchAdapter);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaHistorySearchOrderActivity.this.onBackPressed();
        }
    }

    private final void d() {
        br brVar = this.f13624a;
        if (brVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        brVar.f11282c.setOnClickListener(new a());
        br brVar2 = this.f13624a;
        if (brVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        brVar2.h.addTextChangedListener(new b());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J(\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J(\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000f"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaHistorySearchOrderActivity$bindViewEvent$2", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "cursorPosition", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class b implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            kotlin.jvm.internal.j.c(s, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int cursorPosition, int before, int count) {
            kotlin.jvm.internal.j.c(s, "s");
        }

        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            kotlin.jvm.internal.j.c(s, "s");
            if (!(s.toString().length() > 0)) {
                MaaHistorySearchOrderActivity.this.b().a(MaaHistorySearchOrderActivity.this.f13627d);
                return;
            }
            ArrayList arrayList = new ArrayList();
            List list = MaaHistorySearchOrderActivity.this.f13627d;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (kotlin.text.n.c((CharSequence) ((MaaPaket) obj).getAwb(), (CharSequence) s.toString(), false, 2, (Object) null)) {
                    arrayList2.add(obj);
                }
            }
            arrayList.addAll(arrayList2);
            MaaHistorySearchOrderActivity.this.b().a(arrayList);
            if (!arrayList.isEmpty()) {
                AppCompatImageView appCompatImageView = MaaHistorySearchOrderActivity.this.a().j;
                kotlin.jvm.internal.j.a((Object) appCompatImageView, "binding.ivWatermark");
                appCompatImageView.setVisibility(8);
            } else {
                AppCompatImageView appCompatImageView2 = MaaHistorySearchOrderActivity.this.a().j;
                kotlin.jvm.internal.j.a((Object) appCompatImageView2, "binding.ivWatermark");
                appCompatImageView2.setVisibility(0);
            }
        }
    }

    private final void e() {
        ArrayList<MaaPaket> arrayListD = kotlin.collections.j.d(new MaaPaket("Pick Up Selesai", "1000000223344", "Peter Sutanto", "Jl. Satria Baja Hitam 2 No. 70, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666999", "Albert Martono", "Jl. Satria Baja Hitam 2 No. 65, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666777", "Kacamata", "Reguler", "Small", 1.2d, 0.0d, 4096, null), new MaaPaket("Pick Up Selesai", "1000000657488", "Peter Sutanto", "Jl. Satria Baja Hitam 2 No. 70, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666999", "Albert Martono", "Jl. Satria Baja Hitam 2 No. 65, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666777", "Kacamata", "Reguler", "Small", 1.2d, 0.0d, 4096, null), new MaaPaket("Pick Up Selesai", "1000000234567", "Peter Sutanto", "Jl. Satria Baja Hitam 2 No. 70, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666999", "Albert Martono", "Jl. Satria Baja Hitam 2 No. 65, Tanjung Duren, Jakarta Barat, DKI Jakarta 11340", "081555666777", "Kacamata", "Reguler", "Small", 1.2d, 0.0d, 4096, null));
        this.f13626c = arrayListD;
        this.f13625b = new MaaHistorySearchAdapter(arrayListD, new c());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaHistorySearchOrderActivity$populateList$1", "Lid/anteraja/maa/agent/view/adapter/MaaHistorySearchAdapter$ItemListener;", "onClickedListener", BuildConfig.FLAVOR, "paket", "Lid/anteraja/maa/agent/model/MaaPaket;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class c implements MaaHistorySearchAdapter.a {
        c() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.MaaHistorySearchAdapter.a
        public void a(MaaPaket maaPaket) {
            kotlin.jvm.internal.j.c(maaPaket, "paket");
            Intent intentB = id.anteraja.maa.common.utils.w.b(MaaHistorySearchOrderActivity.this, MaaSerahInfoActivity.class);
            intentB.putExtra("paket", maaPaket);
            MaaHistorySearchOrderActivity.this.startActivity(intentB);
        }
    }
}
