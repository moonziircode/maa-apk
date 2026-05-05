package id.anteraja.maa.agent.view.ui;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.viewmodel.MaaRatingViewModel;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\b\u001a\u00020\u0006J\b\u0010\t\u001a\u00020\u0006H\u0016J\u0012\u0010\n\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0014J\b\u0010\r\u001a\u00020\u0006H\u0002J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u000e\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaRatingActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaRatingViewModel;", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "resetRating", "setSelected", "isSelected", BuildConfig.FLAVOR, "btn", "Landroid/view/View;", "setTransactionNo", "no", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaRatingActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MaaRatingViewModel f13805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap f13806b;

    public View a(int i2) {
        if (this.f13806b == null) {
            this.f13806b = new HashMap();
        }
        View view = (View) this.f13806b.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i2);
        this.f13806b.put(Integer.valueOf(i2), viewFindViewById);
        return viewFindViewById;
    }

    public final void a() {
    }

    public static final /* synthetic */ MaaRatingViewModel a(MaaRatingActivity maaRatingActivity) {
        MaaRatingViewModel maaRatingViewModel = maaRatingActivity.f13805a;
        if (maaRatingViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaRatingViewModel;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(b.g.af);
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaRatingViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…ingViewModel::class.java)");
        this.f13805a = (MaaRatingViewModel) aeVarA;
        String stringExtra = getIntent().getStringExtra("code");
        kotlin.jvm.internal.j.a((Object) stringExtra, "intent.getStringExtra(\"code\")");
        a(stringExtra);
        a();
        b();
        c();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaRatingActivity.this.onBackPressed();
        }
    }

    public final void b() {
        ((FontButton) a(b.f.bg)).setOnClickListener(new a());
        ((FontButton) a(b.f.bi)).setOnClickListener(new d());
        ((FontButton) a(b.f.bj)).setOnClickListener(new e());
        ((FontButton) a(b.f.bk)).setOnClickListener(new f());
        ((FontButton) a(b.f.bl)).setOnClickListener(new g());
        ((AppCompatImageView) a(b.f.iO)).setOnClickListener(new h());
        ((AppCompatImageView) a(b.f.iP)).setOnClickListener(new i());
        ((AppCompatImageView) a(b.f.iQ)).setOnClickListener(new j());
        ((AppCompatImageView) a(b.f.iR)).setOnClickListener(new k());
        ((AppCompatImageView) a(b.f.iS)).setOnClickListener(new b());
        ((FontButton) a(b.f.bP)).setOnClickListener(new c());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaRatingActivity maaRatingActivity = MaaRatingActivity.this;
            kotlin.jvm.internal.j.a((Object) view, "it");
            maaRatingActivity.a(view.isSelected(), view);
            MaaRatingActivity.a(MaaRatingActivity.this).a(view.isSelected(), "PRICE");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaRatingActivity maaRatingActivity = MaaRatingActivity.this;
            kotlin.jvm.internal.j.a((Object) view, "it");
            maaRatingActivity.a(view.isSelected(), view);
            MaaRatingActivity.a(MaaRatingActivity.this).a(view.isSelected(), "WAITING_TIME");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaRatingActivity maaRatingActivity = MaaRatingActivity.this;
            kotlin.jvm.internal.j.a((Object) view, "it");
            maaRatingActivity.a(view.isSelected(), view);
            MaaRatingActivity.a(MaaRatingActivity.this).a(view.isSelected(), "COMMUNICATION");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaRatingActivity maaRatingActivity = MaaRatingActivity.this;
            kotlin.jvm.internal.j.a((Object) view, "it");
            maaRatingActivity.a(view.isSelected(), view);
            MaaRatingActivity.a(MaaRatingActivity.this).a(view.isSelected(), "SERVICE");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaRatingActivity.this.d();
            MaaRatingActivity.a(MaaRatingActivity.this).a(1);
            ((AppCompatImageView) MaaRatingActivity.this.a(b.f.iO)).setImageResource(b.e.H);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class i implements View.OnClickListener {
        i() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaRatingActivity.this.d();
            MaaRatingActivity.a(MaaRatingActivity.this).a(2);
            ((AppCompatImageView) MaaRatingActivity.this.a(b.f.iO)).setImageResource(b.e.H);
            ((AppCompatImageView) MaaRatingActivity.this.a(b.f.iP)).setImageResource(b.e.H);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaRatingActivity.this.d();
            MaaRatingActivity.a(MaaRatingActivity.this).a(3);
            ((AppCompatImageView) MaaRatingActivity.this.a(b.f.iO)).setImageResource(b.e.H);
            ((AppCompatImageView) MaaRatingActivity.this.a(b.f.iP)).setImageResource(b.e.H);
            ((AppCompatImageView) MaaRatingActivity.this.a(b.f.iQ)).setImageResource(b.e.H);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class k implements View.OnClickListener {
        k() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaRatingActivity.this.d();
            MaaRatingActivity.a(MaaRatingActivity.this).a(4);
            ((AppCompatImageView) MaaRatingActivity.this.a(b.f.iO)).setImageResource(b.e.H);
            ((AppCompatImageView) MaaRatingActivity.this.a(b.f.iP)).setImageResource(b.e.H);
            ((AppCompatImageView) MaaRatingActivity.this.a(b.f.iQ)).setImageResource(b.e.H);
            ((AppCompatImageView) MaaRatingActivity.this.a(b.f.iR)).setImageResource(b.e.H);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaRatingActivity.this.d();
            MaaRatingActivity.a(MaaRatingActivity.this).a(5);
            ((AppCompatImageView) MaaRatingActivity.this.a(b.f.iO)).setImageResource(b.e.H);
            ((AppCompatImageView) MaaRatingActivity.this.a(b.f.iP)).setImageResource(b.e.H);
            ((AppCompatImageView) MaaRatingActivity.this.a(b.f.iQ)).setImageResource(b.e.H);
            ((AppCompatImageView) MaaRatingActivity.this.a(b.f.iR)).setImageResource(b.e.H);
            ((AppCompatImageView) MaaRatingActivity.this.a(b.f.iS)).setImageResource(b.e.H);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (MaaRatingActivity.a(MaaRatingActivity.this).b().a() != null) {
                Integer numA = MaaRatingActivity.a(MaaRatingActivity.this).b().a();
                if (numA == null) {
                    kotlin.jvm.internal.j.a();
                }
                if (kotlin.jvm.internal.j.a(numA.intValue(), 0) > 0) {
                    MaaRatingActivity.a(MaaRatingActivity.this).g();
                    return;
                }
            }
            MaaRatingActivity.a(MaaRatingActivity.this).f().b("Anda belum memberi rating");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class l<T> implements androidx.lifecycle.x<String> {
        l() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            ConstraintLayout constraintLayout = (ConstraintLayout) MaaRatingActivity.this.a(b.f.em);
            kotlin.jvm.internal.j.a((Object) constraintLayout, "clRating");
            uiHelper.a(constraintLayout, str);
        }
    }

    public final void c() {
        MaaRatingViewModel maaRatingViewModel = this.f13805a;
        if (maaRatingViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaRatingActivity maaRatingActivity = this;
        maaRatingViewModel.f().a(maaRatingActivity, new l());
        MaaRatingViewModel maaRatingViewModel2 = this.f13805a;
        if (maaRatingViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaRatingViewModel2.e().a(maaRatingActivity, new m());
        MaaRatingViewModel maaRatingViewModel3 = this.f13805a;
        if (maaRatingViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaRatingViewModel3.b().a(maaRatingActivity, new n());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class m<T> implements androidx.lifecycle.x<Boolean> {
        m() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                MaaRatingActivity.this.onBackPressed();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, 15})
    static final class n<T> implements androidx.lifecycle.x<Integer> {
        n() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Integer num) {
            if (kotlin.jvm.internal.j.a(num.intValue(), 0) > 0 && kotlin.jvm.internal.j.a(num.intValue(), 5) < 0) {
                FontTextView fontTextView = (FontTextView) MaaRatingActivity.this.a(b.f.od);
                kotlin.jvm.internal.j.a((Object) fontTextView, "tvAspect");
                fontTextView.setText(CommonLib.f16471b.a().getString(b.l.aR));
            } else {
                FontTextView fontTextView2 = (FontTextView) MaaRatingActivity.this.a(b.f.od);
                kotlin.jvm.internal.j.a((Object) fontTextView2, "tvAspect");
                fontTextView2.setText(CommonLib.f16471b.a().getString(b.l.aS));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z, View view) {
        view.setSelected(!z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        MaaRatingViewModel maaRatingViewModel = this.f13805a;
        if (maaRatingViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaRatingViewModel.b().b(0);
        ((AppCompatImageView) a(b.f.iO)).setImageResource(b.e.G);
        ((AppCompatImageView) a(b.f.iP)).setImageResource(b.e.G);
        ((AppCompatImageView) a(b.f.iQ)).setImageResource(b.e.G);
        ((AppCompatImageView) a(b.f.iR)).setImageResource(b.e.G);
        ((AppCompatImageView) a(b.f.iS)).setImageResource(b.e.G);
        AppCompatImageView appCompatImageView = (AppCompatImageView) a(b.f.iO);
        kotlin.jvm.internal.j.a((Object) appCompatImageView, "icStar1");
        appCompatImageView.setSelected(false);
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) a(b.f.iP);
        kotlin.jvm.internal.j.a((Object) appCompatImageView2, "icStar2");
        appCompatImageView2.setSelected(false);
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) a(b.f.iQ);
        kotlin.jvm.internal.j.a((Object) appCompatImageView3, "icStar3");
        appCompatImageView3.setSelected(false);
        AppCompatImageView appCompatImageView4 = (AppCompatImageView) a(b.f.iR);
        kotlin.jvm.internal.j.a((Object) appCompatImageView4, "icStar4");
        appCompatImageView4.setSelected(false);
        AppCompatImageView appCompatImageView5 = (AppCompatImageView) a(b.f.iS);
        kotlin.jvm.internal.j.a((Object) appCompatImageView5, "icStar5");
        appCompatImageView5.setSelected(false);
    }

    public final void a(String str) {
        kotlin.jvm.internal.j.c(str, "no");
        MaaRatingViewModel maaRatingViewModel = this.f13805a;
        if (maaRatingViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaRatingViewModel.c().b(str);
    }

    @Override // androidx.activity.b, android.app.Activity
    public void onBackPressed() {
        MaaRatingViewModel maaRatingViewModel = this.f13805a;
        if (maaRatingViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaRatingViewModel.h();
        super.onBackPressed();
    }
}
