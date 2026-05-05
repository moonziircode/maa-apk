package id.anteraja.maa.agent.view.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.NumberPicker;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.fv;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.b, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010\u0013\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004H\u0002J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0012\u0010\u0018\u001a\u00020\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J$\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u001a\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u001c2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010#\u001a\u00020\u00122\u0006\u0010$\u001a\u00020%H\u0002J\u0010\u0010&\u001a\u00020\u00122\u0006\u0010$\u001a\u00020%H\u0002J\u0010\u0010'\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u0017H\u0002J\u0010\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u0017H\u0002J\b\u0010+\u001a\u00020\u0012H\u0002J\u0010\u0010,\u001a\u00020\u00122\u0006\u0010$\u001a\u00020%H\u0002J\u0016\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.2\u0006\u0010$\u001a\u00020%R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lid/anteraja/maa/agent/view/ui/BsdDatePickerCmsnFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "()V", "DATE_FORMAT", BuildConfig.FLAVOR, "binding", "Lid/anteraja/maa/agent/databinding/CustomBsdDatepickerFragmentBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/CustomBsdDatepickerFragmentBinding;", "dateType", "dayValue", "isLeapYear", BuildConfig.FLAVOR, "mBinding", "monthValue", "startDate", "yearValue", "getStringExtra", BuildConfig.FLAVOR, "isDateValid", "mPickedDate", "leapYearCheck", "year", BuildConfig.FLAVOR, "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "setBindingEvent", "calendar", "Ljava/util/Calendar;", "setDateLimit", "setFebruaryValue", "value", "setLastDay", "newVal", "setMaxValueMonth", "setupCalendar", "truncateToDate", "Ljava/util/Date;", "date", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class BsdDatePickerCmsnFragment extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private fv f14472a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f14475d;
    private String e;
    private boolean f;
    private String g;
    private HashMap i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14473b = "start";
    private final String h = "dd/MM/yyyy";

    public void g() {
        HashMap map = this.i;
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
        fv fvVar = this.f14472a;
        if (fvVar == null) {
            kotlin.jvm.internal.j.a();
        }
        return fvVar;
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        a(0, b.m.f11219a);
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        this.f14472a = fv.a(getLayoutInflater(), container, false);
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
            String string = arguments.getString("dateType");
            if (string == null) {
                kotlin.jvm.internal.j.a();
            }
            this.f14473b = string;
            String string2 = arguments.getString("startDate");
            if (string2 == null) {
                kotlin.jvm.internal.j.a();
            }
            this.g = string2;
        }
    }

    private final void a(Calendar calendar) {
        int i = calendar.get(5);
        int i2 = calendar.get(2);
        int i3 = calendar.get(1);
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
        this.f14474c = String.valueOf(i);
        this.f14475d = getResources().getStringArray(b.C0237b.f11187b)[i2];
        this.e = String.valueOf(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(String str, String str2) {
        Calendar calendar = Calendar.getInstance();
        int actualMaximum = calendar.getActualMaximum(5);
        kotlin.jvm.internal.j.a((Object) calendar, "calendar");
        Date time = calendar.getTime();
        kotlin.jvm.internal.j.a((Object) time, "calendar.time");
        Date dateA = a(time, calendar);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.add(6, -actualMaximum);
        kotlin.jvm.internal.j.a((Object) calendar2, "pCalendar");
        Date time2 = calendar2.getTime();
        kotlin.jvm.internal.j.a((Object) time2, "pCalendar.time");
        Date dateA2 = a(time2, calendar2);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.US);
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("dd MMMM yyyy", Locale.US);
        Date date = simpleDateFormat.parse(str2);
        kotlin.jvm.internal.j.a((Object) date, "dateFormat.parse(mPickedDate)");
        if (kotlin.jvm.internal.j.a((Object) str, (Object) "start")) {
            if (date.compareTo(dateA2) >= 0 && date.compareTo(dateA) <= 0) {
                return true;
            }
            FontTextView fontTextView = h().h;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvErr");
            fontTextView.setText("*Data tidak valid");
            FontTextView fontTextView2 = h().i;
            kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvInfo");
            fontTextView2.setText("*Filter Data maksimal " + actualMaximum + " hari yang lalu (" + simpleDateFormat2.format(dateA2) + " - " + simpleDateFormat2.format(dateA) + ')');
            return false;
        }
        Date date2 = simpleDateFormat.parse(this.g);
        kotlin.jvm.internal.j.a((Object) date2, "dateFormat.parse(startDate)");
        if (date.compareTo(date2) < 0) {
            FontTextView fontTextView3 = h().h;
            kotlin.jvm.internal.j.a((Object) fontTextView3, "binding.tvErr");
            fontTextView3.setText("*Tanggal sampai harus lebih besar dari tanggal mulai");
            FontTextView fontTextView4 = h().i;
            kotlin.jvm.internal.j.a((Object) fontTextView4, "binding.tvInfo");
            fontTextView4.setText("  Tanggal Mulai: " + simpleDateFormat2.format(simpleDateFormat.parse(this.g)));
            return false;
        }
        if (TimeUnit.DAYS.convert(date.getTime() - date2.getTime(), TimeUnit.MILLISECONDS) <= actualMaximum) {
            return true;
        }
        FontTextView fontTextView5 = h().h;
        kotlin.jvm.internal.j.a((Object) fontTextView5, "binding.tvErr");
        fontTextView5.setText("*Maksimal filter 30 hari yang lalu dari tanggal mulai ");
        FontTextView fontTextView6 = h().i;
        kotlin.jvm.internal.j.a((Object) fontTextView6, "binding.tvInfo");
        fontTextView6.setText("  Tanggal Mulai: " + simpleDateFormat2.format(simpleDateFormat.parse(this.g)));
        return false;
    }

    public final Date a(Date date, Calendar calendar) {
        kotlin.jvm.internal.j.c(date, "date");
        kotlin.jvm.internal.j.c(calendar, "calendar");
        calendar.setTime(date);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        Date time = calendar.getTime();
        kotlin.jvm.internal.j.a((Object) time, "calendar.time");
        return time;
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

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.b$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BsdDatePickerCmsnFragment.this.a();
        }
    }

    private final void c(Calendar calendar) {
        h().k.setOnClickListener(new a());
        h().f.setOnValueChangedListener(new b(calendar));
        h().g.setOnValueChangedListener(new c(calendar));
        h().l.setOnValueChangedListener(new d(calendar));
        h().f11440c.setOnClickListener(new e());
        if (kotlin.jvm.internal.j.a((Object) this.f14473b, (Object) "end")) {
            FontTextView fontTextView = h().j;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvTitle");
            fontTextView.setText("Tanggal Sampai");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.b$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", "Landroid/widget/NumberPicker;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", BuildConfig.FLAVOR, "newVal", "onValueChange"}, k = 3, mv = {1, 1, 15})
    static final class b implements NumberPicker.OnValueChangeListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Calendar f14478b;

        b(Calendar calendar) {
            this.f14478b = calendar;
        }

        @Override // android.widget.NumberPicker.OnValueChangeListener
        public final void onValueChange(NumberPicker numberPicker, int i, int i2) {
            BsdDatePickerCmsnFragment.this.f14474c = BuildConfig.FLAVOR + i2;
            BsdDatePickerCmsnFragment.this.b(this.f14478b);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.b$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", "Landroid/widget/NumberPicker;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", BuildConfig.FLAVOR, "newVal", "onValueChange"}, k = 3, mv = {1, 1, 15})
    static final class c implements NumberPicker.OnValueChangeListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Calendar f14480b;

        c(Calendar calendar) {
            this.f14480b = calendar;
        }

        @Override // android.widget.NumberPicker.OnValueChangeListener
        public final void onValueChange(NumberPicker numberPicker, int i, int i2) {
            BsdDatePickerCmsnFragment.this.f14475d = BuildConfig.FLAVOR + BsdDatePickerCmsnFragment.this.getResources().getStringArray(b.C0237b.f11187b)[i2] + BuildConfig.FLAVOR;
            if (BsdDatePickerCmsnFragment.this.e != null) {
                BsdDatePickerCmsnFragment bsdDatePickerCmsnFragment = BsdDatePickerCmsnFragment.this;
                String str = bsdDatePickerCmsnFragment.e;
                if (str == null) {
                    kotlin.jvm.internal.j.a();
                }
                bsdDatePickerCmsnFragment.d(Integer.parseInt(str));
            }
            BsdDatePickerCmsnFragment.this.b(i2);
            BsdDatePickerCmsnFragment.this.b(this.f14480b);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.b$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", "Landroid/widget/NumberPicker;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", BuildConfig.FLAVOR, "newVal", "onValueChange"}, k = 3, mv = {1, 1, 15})
    static final class d implements NumberPicker.OnValueChangeListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Calendar f14482b;

        d(Calendar calendar) {
            this.f14482b = calendar;
        }

        @Override // android.widget.NumberPicker.OnValueChangeListener
        public final void onValueChange(NumberPicker numberPicker, int i, int i2) {
            BsdDatePickerCmsnFragment.this.d(i2);
            BsdDatePickerCmsnFragment.this.e = BuildConfig.FLAVOR + i2;
            BsdDatePickerCmsnFragment.this.b(this.f14482b);
            if (i2 < this.f14482b.get(1)) {
                NumberPicker numberPicker2 = BsdDatePickerCmsnFragment.this.h().g;
                kotlin.jvm.internal.j.a((Object) numberPicker2, "binding.monthTv");
                numberPicker2.setMaxValue(11);
            } else {
                NumberPicker numberPicker3 = BsdDatePickerCmsnFragment.this.h().g;
                kotlin.jvm.internal.j.a((Object) numberPicker3, "binding.monthTv");
                numberPicker3.setMaxValue(this.f14482b.get(2));
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.b$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.US);
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("dd/MM/yyyy", Locale.US);
            StringBuilder sb = new StringBuilder();
            NumberPicker numberPicker = BsdDatePickerCmsnFragment.this.h().f;
            kotlin.jvm.internal.j.a((Object) numberPicker, "binding.dateTv");
            sb.append(numberPicker.getValue());
            sb.append('/');
            String[] stringArray = BsdDatePickerCmsnFragment.this.getResources().getStringArray(b.C0237b.f11187b);
            kotlin.jvm.internal.j.a((Object) stringArray, "resources.getStringArray(R.array.month_list)");
            sb.append(kotlin.collections.d.b(stringArray, BsdDatePickerCmsnFragment.this.f14475d) + 1);
            sb.append('/');
            NumberPicker numberPicker2 = BsdDatePickerCmsnFragment.this.h().l;
            kotlin.jvm.internal.j.a((Object) numberPicker2, "binding.yearTv");
            sb.append(numberPicker2.getValue());
            Date date = simpleDateFormat.parse(sb.toString());
            if (date == null) {
                kotlin.jvm.internal.j.a();
            }
            String str = simpleDateFormat2.format(date);
            BsdDatePickerCmsnFragment bsdDatePickerCmsnFragment = BsdDatePickerCmsnFragment.this;
            String str2 = bsdDatePickerCmsnFragment.f14473b;
            kotlin.jvm.internal.j.a((Object) str, "selectedDate");
            if (bsdDatePickerCmsnFragment.a(str2, str)) {
                androidx.fragment.app.n parentFragmentManager = BsdDatePickerCmsnFragment.this.getParentFragmentManager();
                StringBuilder sb2 = new StringBuilder();
                NumberPicker numberPicker3 = BsdDatePickerCmsnFragment.this.h().f;
                kotlin.jvm.internal.j.a((Object) numberPicker3, "binding.dateTv");
                sb2.append(numberPicker3.getValue());
                sb2.append('/');
                String[] stringArray2 = BsdDatePickerCmsnFragment.this.getResources().getStringArray(b.C0237b.f11187b);
                kotlin.jvm.internal.j.a((Object) stringArray2, "resources.getStringArray(R.array.month_list)");
                sb2.append(kotlin.collections.d.b(stringArray2, BsdDatePickerCmsnFragment.this.f14475d) + 1);
                sb2.append('/');
                NumberPicker numberPicker4 = BsdDatePickerCmsnFragment.this.h().l;
                kotlin.jvm.internal.j.a((Object) numberPicker4, "binding.yearTv");
                sb2.append(numberPicker4.getValue());
                parentFragmentManager.a("submitFilter", androidx.core.c.a.a(kotlin.r.a("dateType", BsdDatePickerCmsnFragment.this.f14473b), kotlin.r.a("filterDate", sb2.toString())));
                BsdDatePickerCmsnFragment.this.a();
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
        String str = this.f14474c;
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
        String str = this.f14474c;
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
                    String str = this.f14475d;
                    if (str != null) {
                        if (kotlin.jvm.internal.j.a((Object) str, (Object) "February") || kotlin.jvm.internal.j.a((Object) this.f14475d, (Object) "Februari")) {
                            c(29);
                            return;
                        }
                        return;
                    }
                    return;
                }
                this.f = false;
                String str2 = this.f14475d;
                if (str2 != null) {
                    if (kotlin.jvm.internal.j.a((Object) str2, (Object) "February") || kotlin.jvm.internal.j.a((Object) this.f14475d, (Object) "Februari")) {
                        c(28);
                        return;
                    }
                    return;
                }
                return;
            }
            this.f = true;
            String str3 = this.f14475d;
            if (str3 != null) {
                if (kotlin.jvm.internal.j.a((Object) str3, (Object) "February") || kotlin.jvm.internal.j.a((Object) this.f14475d, (Object) "Februari")) {
                    c(29);
                    return;
                }
                return;
            }
            return;
        }
        this.f = false;
        String str4 = this.f14475d;
        if (str4 != null) {
            if (kotlin.jvm.internal.j.a((Object) str4, (Object) "February") || kotlin.jvm.internal.j.a((Object) this.f14475d, (Object) "Februari")) {
                c(28);
            }
        }
    }
}
