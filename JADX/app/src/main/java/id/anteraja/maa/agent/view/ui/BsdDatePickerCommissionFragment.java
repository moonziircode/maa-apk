package id.anteraja.maa.agent.view.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.NumberPicker;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.fv;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0010\u0011\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u00103\u001a\u000204H\u0002J\b\u00105\u001a\u000204H\u0002J\u0012\u00106\u001a\u0002042\b\u00107\u001a\u0004\u0018\u000108H\u0016J$\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010>2\b\u00107\u001a\u0004\u0018\u000108H\u0016J\u001a\u0010?\u001a\u0002042\u0006\u0010@\u001a\u00020:2\b\u00107\u001a\u0004\u0018\u000108H\u0016J\b\u0010A\u001a\u000204H\u0002J\b\u0010B\u001a\u000204H\u0002R\u0014\u0010\u0003\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0012\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000fR\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000fR\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000fR\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000fR\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u0017X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00140\u0017X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010!\u001a\u00020\bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\n\"\u0004\b#\u0010\fR\u0012\u0010$\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000fR\u0012\u0010%\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000fR\u0012\u0010&\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000fR\u0012\u0010'\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000fR\"\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00140)X\u0086.¢\u0006\u0010\n\u0002\u0010.\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00140)X\u0086.¢\u0006\u0010\n\u0002\u0010.\u001a\u0004\b0\u0010+\"\u0004\b1\u0010-R\u0010\u00102\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lid/anteraja/maa/agent/view/ui/BsdDatePickerCommissionFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/CustomBsdDatepickerFragmentBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/CustomBsdDatepickerFragmentBinding;", "calendar", "Ljava/util/Calendar;", "getCalendar", "()Ljava/util/Calendar;", "setCalendar", "(Ljava/util/Calendar;)V", "curDate", BuildConfig.FLAVOR, "Ljava/lang/Integer;", "curLenMonth", "curMonth", "curYear", "dateType", BuildConfig.FLAVOR, "dayValue", "listAllMonth", BuildConfig.FLAVOR, "getListAllMonth", "()Ljava/util/List;", "setListAllMonth", "(Ljava/util/List;)V", "listAllYear", "getListAllYear", "setListAllYear", "mBinding", "monthValue", "pCalendar", "getPCalendar", "setPCalendar", "priorDate", "priorLenMonth", "priorMonth", "priorYear", "spinnerMonth", BuildConfig.FLAVOR, "getSpinnerMonth", "()[Ljava/lang/String;", "setSpinnerMonth", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "spinnerYear", "getSpinnerYear", "setSpinnerYear", "yearValue", "bindViewEvent", BuildConfig.FLAVOR, "getStringExtra", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "setupCalendar", "setupDateSpinner", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class BsdDatePickerCommissionFragment extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Calendar f14678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Calendar f14679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f14680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String[] f14681d;
    public List<String> e;
    public List<String> f;
    private fv g;
    private String h = "start";
    private String i;
    private String j;
    private String k;
    private Integer l;
    private Integer m;
    private Integer n;
    private Integer o;
    private Integer p;
    private Integer q;
    private Integer r;
    private Integer s;
    private HashMap t;

    public void j() {
        HashMap map = this.t;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final fv k() {
        fv fvVar = this.g;
        if (fvVar == null) {
            kotlin.jvm.internal.j.a();
        }
        return fvVar;
    }

    public final String[] g() {
        String[] strArr = this.f14680c;
        if (strArr == null) {
            kotlin.jvm.internal.j.b("spinnerMonth");
        }
        return strArr;
    }

    public final String[] h() {
        String[] strArr = this.f14681d;
        if (strArr == null) {
            kotlin.jvm.internal.j.b("spinnerYear");
        }
        return strArr;
    }

    public final List<String> i() {
        List<String> list = this.e;
        if (list == null) {
            kotlin.jvm.internal.j.b("listAllMonth");
        }
        return list;
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        a(0, b.m.f11219a);
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        this.g = fv.a(getLayoutInflater(), container, false);
        View viewD = k().d();
        kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
        return viewD;
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Calendar calendar = Calendar.getInstance();
        kotlin.jvm.internal.j.a((Object) calendar, "Calendar.getInstance()");
        this.f14679b = calendar;
        Calendar calendar2 = Calendar.getInstance();
        kotlin.jvm.internal.j.a((Object) calendar2, "Calendar.getInstance()");
        this.f14678a = calendar2;
        l();
        m();
        n();
        o();
    }

    private final void l() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("dateType");
            if (string == null) {
                kotlin.jvm.internal.j.a();
            }
            this.h = string;
        }
    }

    private final void m() {
        int iIntValue;
        int iIntValue2;
        Calendar calendar = this.f14679b;
        if (calendar == null) {
            kotlin.jvm.internal.j.b("calendar");
        }
        this.p = Integer.valueOf(calendar.get(5));
        Calendar calendar2 = this.f14679b;
        if (calendar2 == null) {
            kotlin.jvm.internal.j.b("calendar");
        }
        this.q = Integer.valueOf(calendar2.get(2));
        Calendar calendar3 = this.f14679b;
        if (calendar3 == null) {
            kotlin.jvm.internal.j.b("calendar");
        }
        this.r = Integer.valueOf(calendar3.get(1));
        Calendar calendar4 = this.f14679b;
        if (calendar4 == null) {
            kotlin.jvm.internal.j.b("calendar");
        }
        this.s = Integer.valueOf(calendar4.getActualMaximum(5));
        Calendar calendar5 = this.f14678a;
        if (calendar5 == null) {
            kotlin.jvm.internal.j.b("pCalendar");
        }
        Integer num = this.s;
        calendar5.add(6, -(num != null ? num.intValue() : 31));
        Calendar calendar6 = this.f14678a;
        if (calendar6 == null) {
            kotlin.jvm.internal.j.b("pCalendar");
        }
        this.m = Integer.valueOf(calendar6.get(5));
        Calendar calendar7 = this.f14678a;
        if (calendar7 == null) {
            kotlin.jvm.internal.j.b("pCalendar");
        }
        this.l = Integer.valueOf(calendar7.get(2));
        Calendar calendar8 = this.f14678a;
        if (calendar8 == null) {
            kotlin.jvm.internal.j.b("pCalendar");
        }
        this.n = Integer.valueOf(calendar8.get(1));
        Calendar calendar9 = this.f14678a;
        if (calendar9 == null) {
            kotlin.jvm.internal.j.b("pCalendar");
        }
        Integer num2 = this.n;
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else {
            Calendar calendar10 = this.f14678a;
            if (calendar10 == null) {
                kotlin.jvm.internal.j.b("pCalendar");
            }
            iIntValue = calendar10.get(1);
        }
        Integer num3 = this.l;
        if (num3 != null) {
            iIntValue2 = num3.intValue();
        } else {
            Calendar calendar11 = this.f14679b;
            if (calendar11 == null) {
                kotlin.jvm.internal.j.b("calendar");
            }
            iIntValue2 = calendar11.get(2);
        }
        calendar9.set(iIntValue, iIntValue2, 1);
        Calendar calendar12 = this.f14678a;
        if (calendar12 == null) {
            kotlin.jvm.internal.j.b("pCalendar");
        }
        this.o = Integer.valueOf(calendar12.getActualMaximum(5));
    }

    private final void n() {
        String[] stringArray = getResources().getStringArray(b.C0237b.f11187b);
        kotlin.jvm.internal.j.a((Object) stringArray, "resources.getStringArray(R.array.month_list)");
        this.e = kotlin.collections.d.g(stringArray);
        this.f = kotlin.collections.d.g(new String[]{String.valueOf(this.r), String.valueOf(this.n)});
        String[] strArr = new String[1];
        List<String> list = this.e;
        if (list == null) {
            kotlin.jvm.internal.j.b("listAllMonth");
        }
        Integer num = this.q;
        if (num == null) {
            kotlin.jvm.internal.j.a();
        }
        strArr[0] = list.get(num.intValue());
        this.f14680c = strArr;
        this.f14681d = new String[]{String.valueOf(this.r)};
        if (!kotlin.jvm.internal.j.a(this.q, this.l)) {
            String[] strArr2 = new String[2];
            List<String> list2 = this.e;
            if (list2 == null) {
                kotlin.jvm.internal.j.b("listAllMonth");
            }
            Integer num2 = this.q;
            if (num2 == null) {
                kotlin.jvm.internal.j.a();
            }
            strArr2[0] = list2.get(num2.intValue());
            List<String> list3 = this.e;
            if (list3 == null) {
                kotlin.jvm.internal.j.b("listAllMonth");
            }
            Integer num3 = this.l;
            if (num3 == null) {
                kotlin.jvm.internal.j.a();
            }
            strArr2[1] = list3.get(num3.intValue());
            this.f14680c = strArr2;
        }
        if (!kotlin.jvm.internal.j.a(this.r, this.n)) {
            this.f14681d = new String[]{String.valueOf(this.r), String.valueOf(this.n)};
        }
        NumberPicker numberPicker = k().f;
        kotlin.jvm.internal.j.a((Object) numberPicker, "binding.dateTv");
        numberPicker.setMinValue(1);
        NumberPicker numberPicker2 = k().f;
        kotlin.jvm.internal.j.a((Object) numberPicker2, "binding.dateTv");
        Integer num4 = this.p;
        if (num4 == null) {
            kotlin.jvm.internal.j.a();
        }
        numberPicker2.setMaxValue(num4.intValue());
        NumberPicker numberPicker3 = k().f;
        kotlin.jvm.internal.j.a((Object) numberPicker3, "binding.dateTv");
        numberPicker3.setWrapSelectorWheel(true);
        NumberPicker numberPicker4 = k().g;
        kotlin.jvm.internal.j.a((Object) numberPicker4, "binding.monthTv");
        String[] strArr3 = this.f14680c;
        if (strArr3 == null) {
            kotlin.jvm.internal.j.b("spinnerMonth");
        }
        numberPicker4.setDisplayedValues(strArr3);
        NumberPicker numberPicker5 = k().g;
        kotlin.jvm.internal.j.a((Object) numberPicker5, "binding.monthTv");
        String[] strArr4 = this.f14680c;
        if (strArr4 == null) {
            kotlin.jvm.internal.j.b("spinnerMonth");
        }
        numberPicker5.setMaxValue(strArr4.length - 1);
        NumberPicker numberPicker6 = k().g;
        kotlin.jvm.internal.j.a((Object) numberPicker6, "binding.monthTv");
        numberPicker6.setMinValue(0);
        NumberPicker numberPicker7 = k().g;
        kotlin.jvm.internal.j.a((Object) numberPicker7, "binding.monthTv");
        numberPicker7.setWrapSelectorWheel(true);
        NumberPicker numberPicker8 = k().l;
        kotlin.jvm.internal.j.a((Object) numberPicker8, "binding.yearTv");
        String[] strArr5 = this.f14681d;
        if (strArr5 == null) {
            kotlin.jvm.internal.j.b("spinnerYear");
        }
        numberPicker8.setDisplayedValues(strArr5);
        NumberPicker numberPicker9 = k().l;
        kotlin.jvm.internal.j.a((Object) numberPicker9, "binding.yearTv");
        String[] strArr6 = this.f14681d;
        if (strArr6 == null) {
            kotlin.jvm.internal.j.b("spinnerYear");
        }
        numberPicker9.setMaxValue(strArr6.length - 1);
        NumberPicker numberPicker10 = k().l;
        kotlin.jvm.internal.j.a((Object) numberPicker10, "binding.yearTv");
        numberPicker10.setMinValue(0);
        NumberPicker numberPicker11 = k().l;
        kotlin.jvm.internal.j.a((Object) numberPicker11, "binding.yearTv");
        numberPicker11.setWrapSelectorWheel(true);
        NumberPicker numberPicker12 = k().f;
        kotlin.jvm.internal.j.a((Object) numberPicker12, "binding.dateTv");
        Integer num5 = this.p;
        if (num5 == null) {
            kotlin.jvm.internal.j.a();
        }
        numberPicker12.setValue(num5.intValue());
        Integer num6 = this.p;
        if (num6 == null) {
            kotlin.jvm.internal.j.a();
        }
        this.i = String.valueOf(num6.intValue());
        Integer num7 = this.q;
        if (num7 == null) {
            kotlin.jvm.internal.j.a();
        }
        this.j = String.valueOf(num7.intValue() + 1);
        Integer num8 = this.r;
        if (num8 == null) {
            kotlin.jvm.internal.j.a();
        }
        this.k = String.valueOf(num8.intValue());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.c$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", "Landroid/widget/NumberPicker;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", BuildConfig.FLAVOR, "newVal", "onValueChange"}, k = 3, mv = {1, 1, 15})
    static final class a implements NumberPicker.OnValueChangeListener {
        a() {
        }

        @Override // android.widget.NumberPicker.OnValueChangeListener
        public final void onValueChange(NumberPicker numberPicker, int i, int i2) {
            BsdDatePickerCommissionFragment bsdDatePickerCommissionFragment = BsdDatePickerCommissionFragment.this;
            StringBuilder sb = new StringBuilder();
            sb.append(BuildConfig.FLAVOR);
            String[] stringArray = BsdDatePickerCommissionFragment.this.getResources().getStringArray(b.C0237b.f11187b);
            kotlin.jvm.internal.j.a((Object) stringArray, "resources.getStringArray(R.array.month_list)");
            String str = BsdDatePickerCommissionFragment.this.g()[i2];
            if (str == null) {
                kotlin.jvm.internal.j.a();
            }
            sb.append(kotlin.collections.d.b(stringArray, str) + 1);
            sb.append(BuildConfig.FLAVOR);
            bsdDatePickerCommissionFragment.j = sb.toString();
            String str2 = BsdDatePickerCommissionFragment.this.g()[i2];
            if (str2 == null) {
                kotlin.jvm.internal.j.a();
            }
            List<String> listI = BsdDatePickerCommissionFragment.this.i();
            Integer num = BsdDatePickerCommissionFragment.this.l;
            if (num == null) {
                kotlin.jvm.internal.j.a();
            }
            if (str2.equals(listI.get(num.intValue()))) {
                NumberPicker numberPicker2 = BsdDatePickerCommissionFragment.this.k().f;
                kotlin.jvm.internal.j.a((Object) numberPicker2, "binding.dateTv");
                Integer num2 = BsdDatePickerCommissionFragment.this.m;
                if (num2 == null) {
                    kotlin.jvm.internal.j.a();
                }
                numberPicker2.setMinValue(num2.intValue());
                NumberPicker numberPicker3 = BsdDatePickerCommissionFragment.this.k().f;
                kotlin.jvm.internal.j.a((Object) numberPicker3, "binding.dateTv");
                Integer num3 = BsdDatePickerCommissionFragment.this.o;
                if (num3 == null) {
                    kotlin.jvm.internal.j.a();
                }
                numberPicker3.setMaxValue(num3.intValue());
                NumberPicker numberPicker4 = BsdDatePickerCommissionFragment.this.k().l;
                kotlin.jvm.internal.j.a((Object) numberPicker4, "binding.yearTv");
                numberPicker4.setValue(Integer.parseInt(BsdDatePickerCommissionFragment.this.h()[kotlin.collections.d.f(BsdDatePickerCommissionFragment.this.h())]));
                return;
            }
            NumberPicker numberPicker5 = BsdDatePickerCommissionFragment.this.k().f;
            kotlin.jvm.internal.j.a((Object) numberPicker5, "binding.dateTv");
            numberPicker5.setMinValue(1);
            NumberPicker numberPicker6 = BsdDatePickerCommissionFragment.this.k().f;
            kotlin.jvm.internal.j.a((Object) numberPicker6, "binding.dateTv");
            Integer num4 = BsdDatePickerCommissionFragment.this.p;
            if (num4 == null) {
                kotlin.jvm.internal.j.a();
            }
            numberPicker6.setMaxValue(num4.intValue());
            NumberPicker numberPicker7 = BsdDatePickerCommissionFragment.this.k().l;
            kotlin.jvm.internal.j.a((Object) numberPicker7, "binding.yearTv");
            numberPicker7.setValue(Integer.parseInt(BsdDatePickerCommissionFragment.this.h()[0]));
        }
    }

    private final void o() {
        k().g.setOnValueChangedListener(new a());
        k().f.setOnValueChangedListener(new b());
        k().l.setOnValueChangedListener(new c());
        k().f11440c.setOnClickListener(new d());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.c$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", "Landroid/widget/NumberPicker;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", BuildConfig.FLAVOR, "newVal", "onValueChange"}, k = 3, mv = {1, 1, 15})
    static final class b implements NumberPicker.OnValueChangeListener {
        b() {
        }

        @Override // android.widget.NumberPicker.OnValueChangeListener
        public final void onValueChange(NumberPicker numberPicker, int i, int i2) {
            BsdDatePickerCommissionFragment.this.i = BuildConfig.FLAVOR + i2;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.c$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", "Landroid/widget/NumberPicker;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", BuildConfig.FLAVOR, "newVal", "onValueChange"}, k = 3, mv = {1, 1, 15})
    static final class c implements NumberPicker.OnValueChangeListener {
        c() {
        }

        @Override // android.widget.NumberPicker.OnValueChangeListener
        public final void onValueChange(NumberPicker numberPicker, int i, int i2) {
            BsdDatePickerCommissionFragment.this.k = BuildConfig.FLAVOR + i2;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.c$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BsdDatePickerCommissionFragment.this.getParentFragmentManager().a("submitFilter", androidx.core.c.a.a(kotlin.r.a("dateType", BsdDatePickerCommissionFragment.this.h), kotlin.r.a("filterDate", BsdDatePickerCommissionFragment.this.i + '/' + BsdDatePickerCommissionFragment.this.j + '/' + BsdDatePickerCommissionFragment.this.k)));
            BsdDatePickerCommissionFragment.this.a();
        }
    }
}
