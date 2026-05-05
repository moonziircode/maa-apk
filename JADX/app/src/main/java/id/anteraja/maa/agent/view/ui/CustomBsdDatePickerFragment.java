package id.anteraja.maa.agent.view.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.NumberPicker;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.fv;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.j, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0012\u0010\u0017\u001a\u00020\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J$\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u001a\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u001b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0010\u0010\"\u001a\u00020\u00122\u0006\u0010#\u001a\u00020$H\u0002J\u0010\u0010%\u001a\u00020\u00122\u0006\u0010#\u001a\u00020$H\u0002J\u0010\u0010&\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u0016H\u0002J\u0010\u0010(\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u0016H\u0002J\b\u0010*\u001a\u00020\u0012H\u0002J\u0010\u0010+\u001a\u00020\u00122\u0006\u0010#\u001a\u00020$H\u0002R\u0014\u0010\u0003\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lid/anteraja/maa/agent/view/ui/CustomBsdDatePickerFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/CustomBsdDatepickerFragmentBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/CustomBsdDatepickerFragmentBinding;", "dayValue", BuildConfig.FLAVOR, "endDate", "isEndDate", BuildConfig.FLAVOR, "isLeapYear", "mBinding", "monthValue", "startDate", "yearValue", "getStringExtra", BuildConfig.FLAVOR, "isEndDateValid", "leapYearCheck", "year", BuildConfig.FLAVOR, "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "setBindingEvent", "calendar", "Ljava/util/Calendar;", "setDateLimit", "setFebruaryValue", "value", "setLastDay", "newVal", "setMaxValueMonth", "setupCalendar", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class CustomBsdDatePickerFragment extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f15788a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private fv f15789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f15790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f15791d;
    private String e;
    private boolean f;
    private boolean g;
    private String h;
    private String i;
    private HashMap j;

    public void g() {
        HashMap map = this.j;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final fv h() {
        fv fvVar = this.f15789b;
        if (fvVar == null) {
            kotlin.jvm.internal.j.a();
        }
        return fvVar;
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.j$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lid/anteraja/maa/agent/view/ui/CustomBsdDatePickerFragment$Companion;", BuildConfig.FLAVOR, "()V", "DATE_FORMAT", BuildConfig.FLAVOR, "IS_END_DATE", "START_DATE", "newInstance", "Lid/anteraja/maa/agent/view/ui/CustomBsdDatePickerFragment;", "isEndDate", BuildConfig.FLAVOR, "startDate", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final CustomBsdDatePickerFragment a(boolean z, String str) {
            CustomBsdDatePickerFragment customBsdDatePickerFragment = new CustomBsdDatePickerFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean("isEndDate", z);
            bundle.putString("startDate", str);
            customBsdDatePickerFragment.setArguments(bundle);
            return customBsdDatePickerFragment;
        }
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        a(0, b.m.f11219a);
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        this.f15789b = fv.a(getLayoutInflater(), container, false);
        View viewD = h().d();
        kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
        return viewD;
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Calendar calendar = Calendar.getInstance();
        i();
        kotlin.jvm.internal.j.a((Object) calendar, "calendar");
        a(calendar);
        c(calendar);
    }

    private final void i() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.g = arguments.getBoolean("isEndDate");
            this.h = arguments.getString("startDate");
        }
    }

    private final void a(Calendar calendar) {
        int i = calendar.get(5);
        int i2 = calendar.get(2);
        int i3 = calendar.get(1);
        if (!this.g) {
            NumberPicker numberPicker = h().f;
            kotlin.jvm.internal.j.a((Object) numberPicker, "binding.dateTv");
            numberPicker.setMinValue(1);
            NumberPicker numberPicker2 = h().f;
            kotlin.jvm.internal.j.a((Object) numberPicker2, "binding.dateTv");
            numberPicker2.setMaxValue(i);
            NumberPicker numberPicker3 = h().f;
            kotlin.jvm.internal.j.a((Object) numberPicker3, "binding.dateTv");
            numberPicker3.setWrapSelectorWheel(true);
            NumberPicker numberPicker4 = h().g;
            kotlin.jvm.internal.j.a((Object) numberPicker4, "binding.monthTv");
            numberPicker4.setMaxValue(i2);
            NumberPicker numberPicker5 = h().g;
            kotlin.jvm.internal.j.a((Object) numberPicker5, "binding.monthTv");
            numberPicker5.setMinValue(0);
            NumberPicker numberPicker6 = h().g;
            kotlin.jvm.internal.j.a((Object) numberPicker6, "binding.monthTv");
            numberPicker6.setDisplayedValues(getResources().getStringArray(b.C0237b.f11187b));
            NumberPicker numberPicker7 = h().g;
            kotlin.jvm.internal.j.a((Object) numberPicker7, "binding.monthTv");
            numberPicker7.setWrapSelectorWheel(true);
            NumberPicker numberPicker8 = h().l;
            kotlin.jvm.internal.j.a((Object) numberPicker8, "binding.yearTv");
            numberPicker8.setMaxValue(i3);
            NumberPicker numberPicker9 = h().l;
            kotlin.jvm.internal.j.a((Object) numberPicker9, "binding.yearTv");
            numberPicker9.setMinValue(1970);
            NumberPicker numberPicker10 = h().l;
            kotlin.jvm.internal.j.a((Object) numberPicker10, "binding.yearTv");
            numberPicker10.setWrapSelectorWheel(true);
            NumberPicker numberPicker11 = h().f;
            kotlin.jvm.internal.j.a((Object) numberPicker11, "binding.dateTv");
            numberPicker11.setValue(i);
            NumberPicker numberPicker12 = h().g;
            kotlin.jvm.internal.j.a((Object) numberPicker12, "binding.monthTv");
            numberPicker12.setValue(i2);
            NumberPicker numberPicker13 = h().l;
            kotlin.jvm.internal.j.a((Object) numberPicker13, "binding.yearTv");
            numberPicker13.setValue(i3);
            this.f15790c = String.valueOf(i);
            this.f15791d = String.valueOf(i2);
            this.e = String.valueOf(i3);
            return;
        }
        Calendar calendar2 = Calendar.getInstance();
        kotlin.jvm.internal.j.a((Object) calendar2, "endCal");
        StringUtils stringUtils = StringUtils.f16651a;
        String str = this.h;
        if (str == null) {
            kotlin.jvm.internal.j.a();
        }
        calendar2.setTime(stringUtils.a(str, "dd/MM/yyyy", (Locale) null));
        int i4 = calendar2.get(5);
        int i5 = calendar2.get(2);
        int i6 = calendar2.get(1);
        NumberPicker numberPicker14 = h().f;
        kotlin.jvm.internal.j.a((Object) numberPicker14, "binding.dateTv");
        numberPicker14.setMinValue(1);
        NumberPicker numberPicker15 = h().f;
        kotlin.jvm.internal.j.a((Object) numberPicker15, "binding.dateTv");
        numberPicker15.setMaxValue(i);
        NumberPicker numberPicker16 = h().f;
        kotlin.jvm.internal.j.a((Object) numberPicker16, "binding.dateTv");
        numberPicker16.setWrapSelectorWheel(true);
        NumberPicker numberPicker17 = h().g;
        kotlin.jvm.internal.j.a((Object) numberPicker17, "binding.monthTv");
        numberPicker17.setMaxValue(i2);
        NumberPicker numberPicker18 = h().g;
        kotlin.jvm.internal.j.a((Object) numberPicker18, "binding.monthTv");
        numberPicker18.setMinValue(0);
        NumberPicker numberPicker19 = h().g;
        kotlin.jvm.internal.j.a((Object) numberPicker19, "binding.monthTv");
        numberPicker19.setDisplayedValues(getResources().getStringArray(b.C0237b.f11187b));
        NumberPicker numberPicker20 = h().g;
        kotlin.jvm.internal.j.a((Object) numberPicker20, "binding.monthTv");
        numberPicker20.setWrapSelectorWheel(true);
        NumberPicker numberPicker21 = h().l;
        kotlin.jvm.internal.j.a((Object) numberPicker21, "binding.yearTv");
        numberPicker21.setMaxValue(i3);
        NumberPicker numberPicker22 = h().l;
        kotlin.jvm.internal.j.a((Object) numberPicker22, "binding.yearTv");
        numberPicker22.setMinValue(1970);
        NumberPicker numberPicker23 = h().l;
        kotlin.jvm.internal.j.a((Object) numberPicker23, "binding.yearTv");
        numberPicker23.setWrapSelectorWheel(true);
        NumberPicker numberPicker24 = h().f;
        kotlin.jvm.internal.j.a((Object) numberPicker24, "binding.dateTv");
        numberPicker24.setValue(i4);
        NumberPicker numberPicker25 = h().g;
        kotlin.jvm.internal.j.a((Object) numberPicker25, "binding.monthTv");
        numberPicker25.setValue(i5);
        NumberPicker numberPicker26 = h().l;
        kotlin.jvm.internal.j.a((Object) numberPicker26, "binding.yearTv");
        numberPicker26.setValue(i6);
        this.f15790c = String.valueOf(i4);
        this.f15791d = String.valueOf(i5);
        this.e = String.valueOf(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(String str, String str2) {
        Date date;
        Date date2;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("dd MMMM yyyy");
        try {
            date = simpleDateFormat.parse(str);
            kotlin.jvm.internal.j.a((Object) date, "myFormat.parse(startDate)");
            date2 = simpleDateFormat.parse(str2);
            kotlin.jvm.internal.j.a((Object) date2, "myFormat.parse(endDate)");
        } catch (ParseException e2) {
            e2.printStackTrace();
        }
        if (date2.compareTo(date) < 0) {
            FontTextView fontTextView = h().h;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvErr");
            fontTextView.setText("*Tanggal Sampai harus lebih besar dari Tanggal Mulai");
            FontTextView fontTextView2 = h().i;
            kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvInfo");
            fontTextView2.setText("  Tanggal Mulai: " + simpleDateFormat2.format(simpleDateFormat.parse(str)));
            return false;
        }
        if (TimeUnit.DAYS.convert(date2.getTime() - date.getTime(), TimeUnit.MILLISECONDS) > 29) {
            FontTextView fontTextView3 = h().h;
            kotlin.jvm.internal.j.a((Object) fontTextView3, "binding.tvErr");
            fontTextView3.setText("*Maksimal filter 30 hari");
            FontTextView fontTextView4 = h().i;
            kotlin.jvm.internal.j.a((Object) fontTextView4, "binding.tvInfo");
            fontTextView4.setText("  Tanggal Mulai: " + simpleDateFormat2.format(simpleDateFormat.parse(str)));
            return false;
        }
        FontTextView fontTextView5 = h().h;
        kotlin.jvm.internal.j.a((Object) fontTextView5, "binding.tvErr");
        fontTextView5.setText(BuildConfig.FLAVOR);
        FontTextView fontTextView6 = h().i;
        kotlin.jvm.internal.j.a((Object) fontTextView6, "binding.tvInfo");
        fontTextView6.setText(BuildConfig.FLAVOR);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Calendar calendar) {
        int i = calendar.get(5);
        int i2 = calendar.get(2);
        int i3 = calendar.get(1);
        NumberPicker numberPicker = h().g;
        kotlin.jvm.internal.j.a((Object) numberPicker, "binding.monthTv");
        if (numberPicker.getValue() == i2) {
            NumberPicker numberPicker2 = h().l;
            kotlin.jvm.internal.j.a((Object) numberPicker2, "binding.yearTv");
            if (numberPicker2.getValue() == i3) {
                NumberPicker numberPicker3 = h().f;
                kotlin.jvm.internal.j.a((Object) numberPicker3, "binding.dateTv");
                numberPicker3.setMaxValue(i);
                NumberPicker numberPicker4 = h().g;
                kotlin.jvm.internal.j.a((Object) numberPicker4, "binding.monthTv");
                numberPicker4.setMaxValue(i2);
                return;
            }
        }
        NumberPicker numberPicker5 = h().g;
        kotlin.jvm.internal.j.a((Object) numberPicker5, "binding.monthTv");
        b(numberPicker5.getValue());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.j$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CustomBsdDatePickerFragment.this.a();
        }
    }

    private final void c(Calendar calendar) {
        h().k.setOnClickListener(new b());
        h().f.setOnValueChangedListener(new c(calendar));
        h().g.setOnValueChangedListener(new d(calendar));
        h().l.setOnValueChangedListener(new e(calendar));
        h().f11440c.setOnClickListener(new f());
        if (this.g) {
            FontTextView fontTextView = h().j;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvTitle");
            fontTextView.setText("Tanggal Sampai");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.j$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", "Landroid/widget/NumberPicker;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", BuildConfig.FLAVOR, "newVal", "onValueChange"}, k = 3, mv = {1, 1, 15})
    static final class c implements NumberPicker.OnValueChangeListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Calendar f15794b;

        c(Calendar calendar) {
            this.f15794b = calendar;
        }

        @Override // android.widget.NumberPicker.OnValueChangeListener
        public final void onValueChange(NumberPicker numberPicker, int i, int i2) {
            CustomBsdDatePickerFragment.this.f15790c = BuildConfig.FLAVOR + i2;
            CustomBsdDatePickerFragment.this.b(this.f15794b);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.j$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", "Landroid/widget/NumberPicker;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", BuildConfig.FLAVOR, "newVal", "onValueChange"}, k = 3, mv = {1, 1, 15})
    static final class d implements NumberPicker.OnValueChangeListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Calendar f15796b;

        d(Calendar calendar) {
            this.f15796b = calendar;
        }

        @Override // android.widget.NumberPicker.OnValueChangeListener
        public final void onValueChange(NumberPicker numberPicker, int i, int i2) {
            CustomBsdDatePickerFragment.this.f15791d = BuildConfig.FLAVOR + CustomBsdDatePickerFragment.this.getResources().getStringArray(b.C0237b.f11187b)[i2] + BuildConfig.FLAVOR;
            if (CustomBsdDatePickerFragment.this.e != null) {
                CustomBsdDatePickerFragment customBsdDatePickerFragment = CustomBsdDatePickerFragment.this;
                String str = customBsdDatePickerFragment.e;
                if (str == null) {
                    kotlin.jvm.internal.j.a();
                }
                customBsdDatePickerFragment.d(Integer.parseInt(str));
            }
            CustomBsdDatePickerFragment.this.b(i2);
            CustomBsdDatePickerFragment.this.b(this.f15796b);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.j$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", "Landroid/widget/NumberPicker;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", BuildConfig.FLAVOR, "newVal", "onValueChange"}, k = 3, mv = {1, 1, 15})
    static final class e implements NumberPicker.OnValueChangeListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Calendar f15798b;

        e(Calendar calendar) {
            this.f15798b = calendar;
        }

        @Override // android.widget.NumberPicker.OnValueChangeListener
        public final void onValueChange(NumberPicker numberPicker, int i, int i2) {
            CustomBsdDatePickerFragment.this.d(i2);
            CustomBsdDatePickerFragment.this.e = BuildConfig.FLAVOR + i2;
            CustomBsdDatePickerFragment.this.b(this.f15798b);
            if (i2 < this.f15798b.get(1)) {
                NumberPicker numberPicker2 = CustomBsdDatePickerFragment.this.h().g;
                kotlin.jvm.internal.j.a((Object) numberPicker2, "binding.monthTv");
                numberPicker2.setMaxValue(11);
            } else {
                NumberPicker numberPicker3 = CustomBsdDatePickerFragment.this.h().g;
                kotlin.jvm.internal.j.a((Object) numberPicker3, "binding.monthTv");
                numberPicker3.setMaxValue(this.f15798b.get(2));
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.j$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (!CustomBsdDatePickerFragment.this.g) {
                CustomBsdDatePickerFragment.this.a();
                a aVar = CustomBsdDatePickerFragment.f15788a;
                StringBuilder sb = new StringBuilder();
                sb.append(CustomBsdDatePickerFragment.this.f15790c);
                sb.append('/');
                NumberPicker numberPicker = CustomBsdDatePickerFragment.this.h().g;
                kotlin.jvm.internal.j.a((Object) numberPicker, "binding.monthTv");
                sb.append(numberPicker.getValue() + 1);
                sb.append('/');
                sb.append(CustomBsdDatePickerFragment.this.e);
                aVar.a(true, sb.toString()).a(CustomBsdDatePickerFragment.this.getParentFragmentManager(), (String) null);
                return;
            }
            CustomBsdDatePickerFragment customBsdDatePickerFragment = CustomBsdDatePickerFragment.this;
            StringBuilder sb2 = new StringBuilder();
            NumberPicker numberPicker2 = CustomBsdDatePickerFragment.this.h().f;
            kotlin.jvm.internal.j.a((Object) numberPicker2, "binding.dateTv");
            sb2.append(numberPicker2.getValue());
            sb2.append('/');
            NumberPicker numberPicker3 = CustomBsdDatePickerFragment.this.h().g;
            kotlin.jvm.internal.j.a((Object) numberPicker3, "binding.monthTv");
            sb2.append(numberPicker3.getValue() + 1);
            sb2.append('/');
            NumberPicker numberPicker4 = CustomBsdDatePickerFragment.this.h().l;
            kotlin.jvm.internal.j.a((Object) numberPicker4, "binding.yearTv");
            sb2.append(numberPicker4.getValue());
            customBsdDatePickerFragment.i = sb2.toString();
            String strA = StringUtils.f16651a.a(StringUtils.f16651a.a(String.valueOf(CustomBsdDatePickerFragment.this.h), "dd/MM/yyyy", (Locale) null), "dd/MM/yyyy", (Locale) null);
            String strA2 = StringUtils.f16651a.a(StringUtils.f16651a.a(String.valueOf(CustomBsdDatePickerFragment.this.i), "dd/MM/yyyy", (Locale) null), "dd/MM/yyyy", (Locale) null);
            CustomBsdDatePickerFragment customBsdDatePickerFragment2 = CustomBsdDatePickerFragment.this;
            String str = BuildConfig.FLAVOR;
            String str2 = strA != null ? strA : BuildConfig.FLAVOR;
            if (strA2 != null) {
                str = strA2;
            }
            if (customBsdDatePickerFragment2.a(str2, str)) {
                CustomBsdDatePickerFragment.this.getParentFragmentManager().a("selectDate", androidx.core.c.a.a(kotlin.r.a("startDate", strA), kotlin.r.a("endDate", strA2)));
                CustomBsdDatePickerFragment.this.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(int i) {
        if (i == 1) {
            if (this.f) {
                c(29);
                return;
            } else {
                c(28);
                return;
            }
        }
        if (i == 3) {
            j();
            return;
        }
        if (i == 5) {
            j();
            return;
        }
        if (i == 8) {
            j();
        } else {
            if (i == 10) {
                j();
                return;
            }
            NumberPicker numberPicker = h().f;
            kotlin.jvm.internal.j.a((Object) numberPicker, "binding.dateTv");
            numberPicker.setMaxValue(31);
        }
    }

    private final void c(int i) {
        NumberPicker numberPicker = h().f;
        kotlin.jvm.internal.j.a((Object) numberPicker, "binding.dateTv");
        numberPicker.setMaxValue(i);
        String str = this.f15790c;
        if (str == null || str == null || Integer.parseInt(str) != i + 1) {
            return;
        }
        NumberPicker numberPicker2 = h().f;
        kotlin.jvm.internal.j.a((Object) numberPicker2, "binding.dateTv");
        numberPicker2.setValue(i);
    }

    private final void j() {
        NumberPicker numberPicker = h().f;
        kotlin.jvm.internal.j.a((Object) numberPicker, "binding.dateTv");
        numberPicker.setMaxValue(30);
        String str = this.f15790c;
        if (str == null || str == null || Integer.parseInt(str) != 31) {
            return;
        }
        NumberPicker numberPicker2 = h().f;
        kotlin.jvm.internal.j.a((Object) numberPicker2, "binding.dateTv");
        numberPicker2.setValue(30);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(int i) {
        if (i % 4 == 0) {
            if (i % 100 == 0) {
                if (i % 400 == 0) {
                    this.f = true;
                    String str = this.f15791d;
                    if (str == null || !kotlin.jvm.internal.j.a((Object) str, (Object) "February")) {
                        return;
                    }
                    c(29);
                    return;
                }
                this.f = false;
                String str2 = this.f15791d;
                if (str2 == null || !kotlin.jvm.internal.j.a((Object) str2, (Object) "February")) {
                    return;
                }
                c(28);
                return;
            }
            this.f = true;
            String str3 = this.f15791d;
            if (str3 == null || !kotlin.jvm.internal.j.a((Object) str3, (Object) "February")) {
                return;
            }
            c(29);
            return;
        }
        this.f = false;
        String str4 = this.f15791d;
        if (str4 == null || !kotlin.jvm.internal.j.a((Object) str4, (Object) "February")) {
            return;
        }
        c(28);
    }
}
