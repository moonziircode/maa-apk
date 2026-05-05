package id.anteraja.maa.agent.view.ui;

import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.b;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.common.utils.ui.CustomTabLayout;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0014H\u0002J\u0012\u0010\u0016\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0014R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaDocActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaDocumentationRevampBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaDocumentationRevampBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaDocumentationRevampBinding;)V", "tabLayout", "Lid/anteraja/maa/common/utils/ui/CustomTabLayout;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaDocViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaDocViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaDocViewModel;)V", "viewPager", "Landroidx/viewpager2/widget/ViewPager2;", "bindViewEvent", BuildConfig.FLAVOR, "initViewPager", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDocActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public id.anteraja.maa.agent.b.as f13462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CustomTabLayout f13463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ViewPager2 f13464c;

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.B);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…maa_documentation_revamp)");
        this.f13462a = (id.anteraja.maa.agent.b.as) viewDataBindingA;
        b();
        a();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaDocActivity.this.onBackPressed();
        }
    }

    private final void a() {
        id.anteraja.maa.agent.b.as asVar = this.f13462a;
        if (asVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        asVar.f11249c.setOnClickListener(new a());
    }

    private final void b() {
        ArrayList arrayListD = kotlin.collections.j.d("Dokumen", "Video");
        View viewFindViewById = findViewById(b.f.nM);
        kotlin.jvm.internal.j.a((Object) viewFindViewById, "findViewById(R.id.tlInfo)");
        this.f13463b = (CustomTabLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(b.f.uz);
        kotlin.jvm.internal.j.a((Object) viewFindViewById2, "findViewById(R.id.vpInfo)");
        this.f13464c = (ViewPager2) viewFindViewById2;
        c cVar = new c(arrayListD, this);
        ViewPager2 viewPager2 = this.f13464c;
        if (viewPager2 == null) {
            kotlin.jvm.internal.j.b("viewPager");
        }
        viewPager2.setAdapter(cVar);
        CustomTabLayout customTabLayout = this.f13463b;
        if (customTabLayout == null) {
            kotlin.jvm.internal.j.b("tabLayout");
        }
        CustomTabLayout customTabLayout2 = customTabLayout;
        ViewPager2 viewPager22 = this.f13464c;
        if (viewPager22 == null) {
            kotlin.jvm.internal.j.b("viewPager");
        }
        new com.google.android.material.tabs.b(customTabLayout2, viewPager22, new b(arrayListD)).a();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDocActivity$initViewPager$adapter$1", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "createFragment", "Landroidx/fragment/app/Fragment;", "position", BuildConfig.FLAVOR, "getItemCount", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class c extends androidx.viewpager2.adapter.a {
        final /* synthetic */ ArrayList f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ArrayList arrayList, androidx.fragment.app.f fVar) {
            super(fVar);
            this.f = arrayList;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.a
        /* JADX INFO: renamed from: getItemCount */
        public int getE() {
            return this.f.size();
        }

        @Override // androidx.viewpager2.adapter.a
        public androidx.fragment.app.e a(int i) {
            if (i == 0) {
                return new MaaDocFragment();
            }
            if (i == 1) {
                return new MaaVideoFragment();
            }
            throw new IllegalArgumentException("Invalid position");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "position", BuildConfig.FLAVOR, "onConfigureTab"}, k = 3, mv = {1, 1, 15})
    static final class b implements b.InterfaceC0189b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f13466a;

        b(ArrayList arrayList) {
            this.f13466a = arrayList;
        }

        @Override // com.google.android.material.tabs.b.InterfaceC0189b
        public final void a(TabLayout.f fVar, int i) {
            kotlin.jvm.internal.j.c(fVar, "tab");
            fVar.a((CharSequence) this.f13466a.get(i));
        }
    }
}
