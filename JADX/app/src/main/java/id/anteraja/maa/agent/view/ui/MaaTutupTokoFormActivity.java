package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.DatePicker;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.textfield.TextInputEditText;
import com.karumi.dexter.BuildConfig;
import d.a.a;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.ej;
import id.anteraja.maa.agent.viewmodel.MaaTutupTokoFormViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomNoIconDialogListener;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.UiHelper;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00009\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0018J\u0006\u0010\u001a\u001a\u00020\u0018J\u0012\u0010\u001b\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0014J\b\u0010\u001e\u001a\u00020\u0018H\u0002J\b\u0010\u001f\u001a\u00020\u0018H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaTutupTokoFormActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaTutupTokoFormBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaTutupTokoFormBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaTutupTokoFormBinding;)V", "dialogListener", "id/anteraja/maa/agent/view/ui/MaaTutupTokoFormActivity$dialogListener$1", "Lid/anteraja/maa/agent/view/ui/MaaTutupTokoFormActivity$dialogListener$1;", "end", "Ljava/util/Date;", "getEnd", "()Ljava/util/Date;", "setEnd", "(Ljava/util/Date;)V", "start", "getStart", "setStart", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaTutupTokoFormViewModel;", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "setDefaultDate", "showSubmissionRejectedDialog", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaTutupTokoFormActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ej f14043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MaaTutupTokoFormViewModel f14044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Date f14045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Date f14046d;
    private final h e = new h();

    public final void b() {
    }

    public static final /* synthetic */ MaaTutupTokoFormViewModel a(MaaTutupTokoFormActivity maaTutupTokoFormActivity) {
        MaaTutupTokoFormViewModel maaTutupTokoFormViewModel = maaTutupTokoFormActivity.f14044b;
        if (maaTutupTokoFormViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaTutupTokoFormViewModel;
    }

    public final ej a() {
        ej ejVar = this.f14043a;
        if (ejVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return ejVar;
    }

    public final void a(Date date) {
        this.f14045c = date;
    }

    public final void b(Date date) {
        this.f14046d = date;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaTutupTokoFormViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…ormViewModel::class.java)");
        this.f14044b = (MaaTutupTokoFormViewModel) aeVarA;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.az);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…vity_maa_tutup_toko_form)");
        ej ejVar = (ej) viewDataBindingA;
        this.f14043a = ejVar;
        if (ejVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ejVar.a((androidx.lifecycle.p) this);
        ej ejVar2 = this.f14043a;
        if (ejVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaTutupTokoFormViewModel maaTutupTokoFormViewModel = this.f14044b;
        if (maaTutupTokoFormViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        ejVar2.a(maaTutupTokoFormViewModel);
        b();
        c();
        d();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Intent intentB = id.anteraja.maa.common.utils.w.b(MaaTutupTokoFormActivity.this, MaaSopWebViewActivity.class);
            intentB.putExtra("WebViewActivity.INTENT_WEBVIEW_URL", MaaTutupTokoFormActivity.a(MaaTutupTokoFormActivity.this).i().a());
            intentB.putExtra("titlePage", "Tutup Toko");
            MaaTutupTokoFormActivity.this.startActivity(intentB);
        }
    }

    public final void c() {
        ej ejVar = this.f14043a;
        if (ejVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ejVar.s.setOnClickListener(new a());
        ej ejVar2 = this.f14043a;
        if (ejVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ejVar2.f11377d.setOnClickListener(new b());
        ej ejVar3 = this.f14043a;
        if (ejVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ejVar3.f11376c.setOnClickListener(new c());
        ej ejVar4 = this.f14043a;
        if (ejVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ejVar4.k.setOnClickListener(new d());
        ej ejVar5 = this.f14043a;
        if (ejVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ejVar5.f.setOnClickListener(new e());
        e();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (MaaTutupTokoFormActivity.a(MaaTutupTokoFormActivity.this).n()) {
                MaaTutupTokoFormActivity.a(MaaTutupTokoFormActivity.this).l();
            }
            UiHelper.f16652a.a((Activity) MaaTutupTokoFormActivity.this);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaTutupTokoFormActivity.this.onBackPressed();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Calendar calendar = Calendar.getInstance();
            TextInputEditText textInputEditText = MaaTutupTokoFormActivity.this.a().k;
            kotlin.jvm.internal.j.a((Object) textInputEditText, "binding.startDate");
            Editable text = textInputEditText.getText();
            if (!(text == null || text.length() == 0)) {
                try {
                    StringUtils stringUtils = StringUtils.f16651a;
                    TextInputEditText textInputEditText2 = MaaTutupTokoFormActivity.this.a().k;
                    kotlin.jvm.internal.j.a((Object) textInputEditText2, "binding.startDate");
                    Date dateA = stringUtils.a(String.valueOf(textInputEditText2.getText()), "dd/MM/yyyy", (Locale) null);
                    kotlin.jvm.internal.j.a((Object) calendar, "c");
                    calendar.setTime(dateA);
                } catch (Exception e) {
                    a.b bVarA = d.a.a.a("Parse datepicker");
                    String message = e.getMessage();
                    if (message == null) {
                        message = "unknown error";
                    }
                    bVarA.c(message, new Object[0]);
                }
            }
            DatePickerDialog datePickerDialog = new DatePickerDialog(MaaTutupTokoFormActivity.this, new a(calendar), calendar.get(1), calendar.get(2), calendar.get(5));
            DatePicker datePicker = datePickerDialog.getDatePicker();
            kotlin.jvm.internal.j.a((Object) datePicker, "startDatePicker.datePicker");
            datePicker.setMinDate(System.currentTimeMillis());
            datePickerDialog.show();
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\n¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "view", "Landroid/widget/DatePicker;", "kotlin.jvm.PlatformType", "year", BuildConfig.FLAVOR, "monthOfYear", "dayOfMonth", "onDateSet"}, k = 3, mv = {1, 1, 15})
        static final class a implements DatePickerDialog.OnDateSetListener {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Calendar f14052b;

            a(Calendar calendar) {
                this.f14052b = calendar;
            }

            @Override // android.app.DatePickerDialog.OnDateSetListener
            public final void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
                this.f14052b.set(i, i2, i3);
                MaaTutupTokoFormActivity maaTutupTokoFormActivity = MaaTutupTokoFormActivity.this;
                Calendar calendar = this.f14052b;
                kotlin.jvm.internal.j.a((Object) calendar, "c");
                maaTutupTokoFormActivity.a(calendar.getTime());
                StringUtils stringUtils = StringUtils.f16651a;
                Calendar calendar2 = this.f14052b;
                kotlin.jvm.internal.j.a((Object) calendar2, "c");
                Date time = calendar2.getTime();
                kotlin.jvm.internal.j.a((Object) time, "c.time");
                MaaTutupTokoFormActivity.this.a().k.setText(stringUtils.a(time, "dd/MM/yyyy", (Locale) null));
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Calendar calendar = Calendar.getInstance();
            TextInputEditText textInputEditText = MaaTutupTokoFormActivity.this.a().f;
            kotlin.jvm.internal.j.a((Object) textInputEditText, "binding.endDate");
            Editable text = textInputEditText.getText();
            if (!(text == null || text.length() == 0)) {
                try {
                    StringUtils stringUtils = StringUtils.f16651a;
                    TextInputEditText textInputEditText2 = MaaTutupTokoFormActivity.this.a().f;
                    kotlin.jvm.internal.j.a((Object) textInputEditText2, "binding.endDate");
                    Date dateA = stringUtils.a(String.valueOf(textInputEditText2.getText()), "dd/MM/yyyy", (Locale) null);
                    kotlin.jvm.internal.j.a((Object) calendar, "c");
                    calendar.setTime(dateA);
                } catch (Exception e) {
                    a.b bVarA = d.a.a.a("Parse datepicker");
                    String message = e.getMessage();
                    if (message == null) {
                        message = "unknown error";
                    }
                    bVarA.c(message, new Object[0]);
                }
            }
            DatePickerDialog datePickerDialog = new DatePickerDialog(MaaTutupTokoFormActivity.this, new a(calendar), calendar.get(1), calendar.get(2), calendar.get(5));
            DatePicker datePicker = datePickerDialog.getDatePicker();
            kotlin.jvm.internal.j.a((Object) datePicker, "endDatePicker.datePicker");
            datePicker.setMinDate(System.currentTimeMillis());
            datePickerDialog.show();
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\n¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "view", "Landroid/widget/DatePicker;", "kotlin.jvm.PlatformType", "year", BuildConfig.FLAVOR, "monthOfYear", "dayOfMonth", "onDateSet"}, k = 3, mv = {1, 1, 15})
        static final class a implements DatePickerDialog.OnDateSetListener {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Calendar f14055b;

            a(Calendar calendar) {
                this.f14055b = calendar;
            }

            @Override // android.app.DatePickerDialog.OnDateSetListener
            public final void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
                this.f14055b.set(i, i2, i3);
                MaaTutupTokoFormActivity maaTutupTokoFormActivity = MaaTutupTokoFormActivity.this;
                Calendar calendar = this.f14055b;
                kotlin.jvm.internal.j.a((Object) calendar, "c");
                maaTutupTokoFormActivity.b(calendar.getTime());
                StringUtils stringUtils = StringUtils.f16651a;
                Calendar calendar2 = this.f14055b;
                kotlin.jvm.internal.j.a((Object) calendar2, "c");
                Date time = calendar2.getTime();
                kotlin.jvm.internal.j.a((Object) time, "c.time");
                MaaTutupTokoFormActivity.this.a().f.setText(stringUtils.a(time, "dd/MM/yyyy", (Locale) null));
            }
        }
    }

    public final void d() {
        if (this.f14044b == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaTutupTokoFormViewModel maaTutupTokoFormViewModel = this.f14044b;
        if (maaTutupTokoFormViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaTutupTokoFormViewModel.o();
        MaaTutupTokoFormViewModel maaTutupTokoFormViewModel2 = this.f14044b;
        if (maaTutupTokoFormViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaTutupTokoFormActivity maaTutupTokoFormActivity = this;
        maaTutupTokoFormViewModel2.h().a(maaTutupTokoFormActivity, new f());
        MaaTutupTokoFormViewModel maaTutupTokoFormViewModel3 = this.f14044b;
        if (maaTutupTokoFormViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaTutupTokoFormViewModel3.b().a(maaTutupTokoFormActivity, new g());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<String> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaTutupTokoFormActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            uiHelper.a(viewD, str);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<Boolean> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (!bool.booleanValue()) {
                MaaTutupTokoFormActivity.this.f();
            } else {
                MaaTutupTokoFormActivity.this.setResult(-1);
                MaaTutupTokoFormActivity.this.finish();
            }
        }
    }

    private final void e() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, 1);
        StringUtils stringUtils = StringUtils.f16651a;
        kotlin.jvm.internal.j.a((Object) calendar, "c");
        Date time = calendar.getTime();
        kotlin.jvm.internal.j.a((Object) time, "c.time");
        String strA = stringUtils.a(time, "dd/MM/yyyy", (Locale) null);
        MaaTutupTokoFormViewModel maaTutupTokoFormViewModel = this.f14044b;
        if (maaTutupTokoFormViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaTutupTokoFormViewModel.e().b(strA);
        MaaTutupTokoFormViewModel maaTutupTokoFormViewModel2 = this.f14044b;
        if (maaTutupTokoFormViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaTutupTokoFormViewModel2.f().b(strA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        SpannableString spannableString = new SpannableString(getString(b.l.bN));
        spannableString.setSpan(new StyleSpan(1), 0, 48, 33);
        String string = getString(b.l.C);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_btn_yes)");
        id.anteraja.maa.common.utils.m.a((Activity) this, false, (CharSequence) BuildConfig.FLAVOR, (CharSequence) spannableString, (32 & 16) != 0 ? "Yes" : string, (32 & 32) != 0 ? "No" : null, (32 & 64) != 0, (CustomNoIconDialogListener) this.e);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaTutupTokoFormActivity$dialogListener$1", "Lid/anteraja/maa/common/utils/CustomNoIconDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class h implements CustomNoIconDialogListener {
        h() {
        }

        @Override // id.anteraja.maa.common.utils.CustomNoIconDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                MaaTutupTokoFormActivity.this.setResult(-1);
                MaaTutupTokoFormActivity.this.finish();
            }
        }
    }
}
