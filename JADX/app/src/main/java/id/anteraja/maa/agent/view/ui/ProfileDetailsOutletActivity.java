package id.anteraja.maa.agent.view.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ah;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b.fa;
import id.anteraja.maa.agent.viewmodel.DetailsOutletViewModel;
import id.anteraja.maa.db.service.model.MaaUser;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0002J\u0012\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\f¨\u0006\u0014"}, d2 = {"Lid/anteraja/maa/agent/view/ui/ProfileDetailsOutletActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityProfileDetailsOutletBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityProfileDetailsOutletBinding;", "binding$delegate", "Lkotlin/Lazy;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/DetailsOutletViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/DetailsOutletViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class ProfileDetailsOutletActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f14125a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(ProfileDetailsOutletActivity.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/ActivityProfileDetailsOutletBinding;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(ProfileDetailsOutletActivity.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/DetailsOutletViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f14126b = kotlin.i.a(new e());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f14127c = new ViewModelLazy(kotlin.jvm.internal.t.b(DetailsOutletViewModel.class), new b(this), new a(this));

    /* JADX INFO: Access modifiers changed from: private */
    public final fa a() {
        Lazy lazy = this.f14126b;
        KProperty kProperty = f14125a[0];
        return (fa) lazy.b();
    }

    private final DetailsOutletViewModel b() {
        Lazy lazy = this.f14127c;
        KProperty kProperty = f14125a[1];
        return (DetailsOutletViewModel) lazy.b();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/ActivityProfileDetailsOutletBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class e extends Lambda implements Function0<fa> {
        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final fa a() {
            return fa.a(ProfileDetailsOutletActivity.this.getLayoutInflater());
        }
    }

    public ProfileDetailsOutletActivity() {
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        fa faVarA = a();
        kotlin.jvm.internal.j.a((Object) faVarA, "binding");
        setContentView(faVarA.a());
        d();
        c();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ProfileDetailsOutletActivity.this.finish();
        }
    }

    private final void c() {
        a().f11400a.setOnClickListener(new c());
    }

    private final void d() {
        b().b().a(this, new d());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/db/service/model/MaaUser;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements androidx.lifecycle.x<MaaUser> {
        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(MaaUser maaUser) {
            if (maaUser != null) {
                TextView textView = ProfileDetailsOutletActivity.this.a().j;
                kotlin.jvm.internal.j.a((Object) textView, "binding.tvNia");
                textView.setText(maaUser.getUserId());
                TextView textView2 = ProfileDetailsOutletActivity.this.a().h;
                kotlin.jvm.internal.j.a((Object) textView2, "binding.tvName");
                textView2.setText(maaUser.getName());
                TextView textView3 = ProfileDetailsOutletActivity.this.a().p;
                kotlin.jvm.internal.j.a((Object) textView3, "binding.tvStore");
                textView3.setText(maaUser.getAgentShopName());
                TextView textView4 = ProfileDetailsOutletActivity.this.a().q;
                kotlin.jvm.internal.j.a((Object) textView4, "binding.tvStoreAddrs");
                textView4.setText(maaUser.getAgentShopAddress());
                TextView textView5 = ProfileDetailsOutletActivity.this.a().f11403d;
                kotlin.jvm.internal.j.a((Object) textView5, "binding.tvDstrct");
                textView5.setText(maaUser.getAgentShopDistrictName());
                TextView textView6 = ProfileDetailsOutletActivity.this.a().f11401b;
                kotlin.jvm.internal.j.a((Object) textView6, "binding.tvCity");
                textView6.setText(maaUser.getAgentShopCity());
                TextView textView7 = ProfileDetailsOutletActivity.this.a().n;
                kotlin.jvm.internal.j.a((Object) textView7, "binding.tvPostal");
                textView7.setText(maaUser.getAgentShopPostcode());
                TextView textView8 = ProfileDetailsOutletActivity.this.a().f;
                kotlin.jvm.internal.j.a((Object) textView8, "binding.tvEmail");
                textView8.setText(maaUser.getEmail());
                TextView textView9 = ProfileDetailsOutletActivity.this.a().l;
                kotlin.jvm.internal.j.a((Object) textView9, "binding.tvPhone");
                textView9.setText(maaUser.getPhoneNo());
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/activity/ActivityViewModelLazyKt$viewModels$factoryPromise$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.activity.b f14128a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.activity.b bVar) {
            super(0);
            this.f14128a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            ah.b defaultViewModelProviderFactory = this.f14128a.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/activity/ActivityViewModelLazyKt$viewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<androidx.lifecycle.ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.activity.b f14129a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.activity.b bVar) {
            super(0);
            this.f14129a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.ai a() {
            androidx.lifecycle.ai viewModelStore = this.f14129a.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "viewModelStore");
            return viewModelStore;
        }
    }
}
