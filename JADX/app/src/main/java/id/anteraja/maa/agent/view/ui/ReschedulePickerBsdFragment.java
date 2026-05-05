package id.anteraja.maa.agent.view.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.ah;
import com.google.android.material.chip.Chip;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.kv;
import id.anteraja.maa.agent.viewmodel.DeliveryViewModel;
import id.anteraja.maa.common.utils.ui.FontButton;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bd, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\u0014\u0010\u0019\u001a\u00020\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bJ\u0006\u0010\u001d\u001a\u00020\u0018J\u0006\u0010\u001e\u001a\u00020\u0018J\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0 J\b\u0010!\u001a\u00020\u0018H\u0002J\u000e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\nJ&\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u001a\u0010-\u001a\u00020\u00182\u0006\u0010.\u001a\u00020&2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u0016\u0010/\u001a\u00020\u00182\u0006\u0010)\u001a\u00020\u001c2\u0006\u00100\u001a\u00020\nJ\u001c\u00101\u001a\u00020\u00182\u0006\u00100\u001a\u00020\n2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bJ\u0016\u00103\u001a\u00020\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\b\u001a\u0004\b\u0014\u0010\u0015¨\u00064"}, d2 = {"Lid/anteraja/maa/agent/view/ui/ReschedulePickerBsdFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentReschedulePickerBsdBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentReschedulePickerBsdBinding;", "binding$delegate", "Lkotlin/Lazy;", "selectedDate", BuildConfig.FLAVOR, "getSelectedDate", "()Ljava/lang/String;", "setSelectedDate", "(Ljava/lang/String;)V", "selectedTime", "getSelectedTime", "setSelectedTime", "viewModel", "Lid/anteraja/maa/agent/viewmodel/DeliveryViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/DeliveryViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "disablePastChips", "chipContainers", BuildConfig.FLAVOR, "Landroid/widget/LinearLayout;", "disableTodayChips", "enableAllTime", "getFormattedDates", "Lkotlin/Pair;", "initView", "isDateInFuture", BuildConfig.FLAVOR, "dateString", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "selectChipDate", "text", "selectChipTime", "containers", "singleSelection", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class ReschedulePickerBsdFragment extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f14528a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(ReschedulePickerBsdFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentReschedulePickerBsdBinding;")), kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(ReschedulePickerBsdFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/DeliveryViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f14529b = kotlin.i.a(new d());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f14530c = androidx.fragment.app.ae.a(this, kotlin.jvm.internal.t.b(DeliveryViewModel.class), new a(this), new b(this));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f14531d;
    private String e;
    private HashMap f;

    /* JADX INFO: Access modifiers changed from: private */
    public final kv m() {
        Lazy lazy = this.f14529b;
        KProperty kProperty = f14528a[0];
        return (kv) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DeliveryViewModel n() {
        Lazy lazy = this.f14530c;
        KProperty kProperty = f14528a[1];
        return (DeliveryViewModel) lazy.b();
    }

    public void l() {
        HashMap map = this.f;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        l();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bd$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentReschedulePickerBsdBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class d extends Lambda implements Function0<kv> {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final kv a() {
            return kv.a(ReschedulePickerBsdFragment.this.getLayoutInflater());
        }
    }

    public ReschedulePickerBsdFragment() {
    }

    public final void a(String str) {
        this.f14531d = str;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getF14531d() {
        return this.f14531d;
    }

    public final void b(String str) {
        this.e = str;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getE() {
        return this.e;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        kv kvVarM = m();
        kotlin.jvm.internal.j.a((Object) kvVarM, "binding");
        return kvVarM.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        o();
        p();
    }

    private final void o() {
        Pair<String, String> pairI = i();
        Chip chip = m().f11802b;
        kotlin.jvm.internal.j.a((Object) chip, "binding.cDate1");
        chip.setText(pairI.a());
        Chip chip2 = m().f11803c;
        kotlin.jvm.internal.j.a((Object) chip2, "binding.cDate2");
        chip2.setText(pairI.b());
        b(kotlin.collections.j.a(m().i));
        boolean z = false;
        b(kotlin.collections.j.b(m().j, m().k));
        j();
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("rscDelivery");
            if (string == null) {
                string = BuildConfig.FLAVOR;
            }
            kotlin.jvm.internal.j.a((Object) string, "it.getString(\"rscDelivery\") ?: \"\"");
            String str = string;
            if (!(str == null || kotlin.text.n.a((CharSequence) str))) {
                String strA = kotlin.text.n.a(string, " (", (String) null, 2, (Object) null);
                String strA2 = kotlin.text.n.a(kotlin.text.n.b(string, "(", (String) null, 2, (Object) null), ")", (String) null, 2, (Object) null);
                LinearLayout linearLayout = m().i;
                kotlin.jvm.internal.j.a((Object) linearLayout, "binding.cgDate");
                a(linearLayout, strA);
                a(strA2, kotlin.collections.j.d(m().j, m().k));
            }
        }
        FontButton fontButton = m().f11801a;
        kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnSave");
        String str2 = this.f14531d;
        if (!(str2 == null || kotlin.text.n.a((CharSequence) str2))) {
            String str3 = this.e;
            if (!(str3 == null || kotlin.text.n.a((CharSequence) str3))) {
                z = true;
            }
        }
        fontButton.setEnabled(z);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bd$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TextView textView = ReschedulePickerBsdFragment.this.m().m;
            kotlin.jvm.internal.j.a((Object) textView, "binding.tvNote");
            textView.setVisibility(8);
            DeliveryViewModel deliveryViewModelN = ReschedulePickerBsdFragment.this.n();
            String f14531d = ReschedulePickerBsdFragment.this.getF14531d();
            String str = BuildConfig.FLAVOR;
            if (f14531d == null) {
                f14531d = BuildConfig.FLAVOR;
            }
            ReschedulePickerBsdFragment reschedulePickerBsdFragment = ReschedulePickerBsdFragment.this;
            String e = reschedulePickerBsdFragment.getE();
            if (e == null) {
                e = BuildConfig.FLAVOR;
            }
            if (deliveryViewModelN.a(f14531d, reschedulePickerBsdFragment.c(e))) {
                TextView textView2 = ReschedulePickerBsdFragment.this.m().m;
                kotlin.jvm.internal.j.a((Object) textView2, "binding.tvNote");
                textView2.setVisibility(8);
                DeliveryViewModel deliveryViewModelN2 = ReschedulePickerBsdFragment.this.n();
                String f14531d2 = ReschedulePickerBsdFragment.this.getF14531d();
                if (f14531d2 == null) {
                    f14531d2 = BuildConfig.FLAVOR;
                }
                String e2 = ReschedulePickerBsdFragment.this.getE();
                if (e2 != null) {
                    str = e2;
                }
                deliveryViewModelN2.a(f14531d2, str);
                ReschedulePickerBsdFragment.this.a();
                return;
            }
            TextView textView3 = ReschedulePickerBsdFragment.this.m().m;
            kotlin.jvm.internal.j.a((Object) textView3, "binding.tvNote");
            textView3.setVisibility(0);
        }
    }

    private final void p() {
        m().f11801a.setOnClickListener(new c());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bd$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<androidx.lifecycle.ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14532a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f14532a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14532a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            androidx.lifecycle.ai viewModelStore = fVarRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bd$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f14533a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f14533a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f14533a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public final Pair<String, String> i() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEEE, dd MMM yyyy", new Locale("id", "ID"));
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.add(6, 1);
        kotlin.jvm.internal.j.a((Object) calendar, "calendarToday");
        String str = simpleDateFormat.format(calendar.getTime());
        kotlin.jvm.internal.j.a((Object) calendar2, "calendarTomorrow");
        return new Pair<>(str, simpleDateFormat.format(calendar2.getTime()));
    }

    public final boolean c(String str) {
        kotlin.jvm.internal.j.c(str, "dateString");
        String strB = kotlin.text.n.b(str, ", ", (String) null, 2, (Object) null);
        Objects.requireNonNull(strB, "null cannot be cast to non-null type kotlin.CharSequence");
        Date date = new SimpleDateFormat("dd MMM yyyy", new Locale("id")).parse(kotlin.text.n.b((CharSequence) strB).toString());
        return date != null && date.after(new Date());
    }

    public final void j() {
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(11);
        if (i > 16 || (i == 16 && calendar.get(12) >= 0)) {
            Chip chip = m().f11802b;
            kotlin.jvm.internal.j.a((Object) chip, "binding.cDate1");
            chip.setEnabled(false);
        } else {
            Chip chip2 = m().f11802b;
            kotlin.jvm.internal.j.a((Object) chip2, "binding.cDate1");
            chip2.setEnabled(true);
        }
    }

    public final void a(List<? extends LinearLayout> list) {
        String string;
        kotlin.jvm.internal.j.c(list, "chipContainers");
        this.f14531d = (String) null;
        Chip chip = m().f11804d;
        kotlin.jvm.internal.j.a((Object) chip, "binding.cTime1");
        chip.setChecked(false);
        Chip chip2 = m().e;
        kotlin.jvm.internal.j.a((Object) chip2, "binding.cTime2");
        chip2.setChecked(false);
        Chip chip3 = m().f;
        kotlin.jvm.internal.j.a((Object) chip3, "binding.cTime3");
        chip3.setChecked(false);
        Chip chip4 = m().g;
        kotlin.jvm.internal.j.a((Object) chip4, "binding.cTime4");
        chip4.setChecked(false);
        Chip chip5 = m().h;
        kotlin.jvm.internal.j.a((Object) chip5, "binding.cTime5");
        chip5.setChecked(false);
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("H:mm", Locale.getDefault());
        for (LinearLayout linearLayout : list) {
            int childCount = linearLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = linearLayout.getChildAt(i);
                if (childAt instanceof Chip) {
                    Chip chip6 = (Chip) childAt;
                    String str = (String) kotlin.collections.j.e(kotlin.text.n.b((CharSequence) chip6.getText().toString(), new String[]{"-"}, false, 0, 6, (Object) null));
                    if (str != null) {
                        Objects.requireNonNull(str, "null cannot be cast to non-null type kotlin.CharSequence");
                        string = kotlin.text.n.b((CharSequence) str).toString();
                    } else {
                        string = null;
                    }
                    if (string != null) {
                        try {
                            Date date = simpleDateFormat.parse(string);
                            Calendar calendar2 = Calendar.getInstance();
                            calendar2.setTime(date);
                            calendar2.set(1, calendar.get(1));
                            calendar2.set(2, calendar.get(2));
                            calendar2.set(5, calendar.get(5));
                            if (!calendar2.after(calendar)) {
                                ((Chip) childAt).setEnabled(false);
                                ((Chip) childAt).setChecked(false);
                            } else {
                                ((Chip) childAt).setEnabled(true);
                            }
                        } catch (Exception unused) {
                            chip6.setEnabled(true);
                        }
                    }
                }
            }
        }
    }

    private final void b(List<? extends LinearLayout> list) {
        ArrayList<Chip> arrayList = new ArrayList();
        s.d dVar = new s.d();
        FontButton fontButton = m().f11801a;
        kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnSave");
        fontButton.setEnabled(false);
        for (LinearLayout linearLayout : list) {
            int childCount = linearLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = linearLayout.getChildAt(i);
                if (childAt instanceof Chip) {
                    arrayList.add(childAt);
                }
            }
        }
        for (Chip chip : arrayList) {
            chip.setOnClickListener(new e(chip, this, arrayList, list, dVar));
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bd$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "id/anteraja/maa/agent/view/ui/ReschedulePickerBsdFragment$singleSelection$2$1"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Chip f14536a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ReschedulePickerBsdFragment f14537b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f14538c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ List f14539d;
        final /* synthetic */ s.d e;

        e(Chip chip, ReschedulePickerBsdFragment reschedulePickerBsdFragment, List list, List list2, s.d dVar) {
            this.f14536a = chip;
            this.f14537b = reschedulePickerBsdFragment;
            this.f14538c = list;
            this.f14539d = list2;
            this.e = dVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            boolean z;
            Iterator it = this.f14538c.iterator();
            while (true) {
                z = false;
                if (!it.hasNext()) {
                    break;
                } else {
                    ((Chip) it.next()).setChecked(false);
                }
            }
            this.f14536a.setChecked(true);
            if (((LinearLayout) kotlin.collections.j.d(this.f14539d)).getId() == b.f.cm) {
                this.e.f17401a = "date";
            } else {
                this.e.f17401a = "time";
            }
            String str = (String) this.e.f17401a;
            if (str != null && str.hashCode() == 3076014 && str.equals("date")) {
                this.f14537b.b(this.f14536a.getText().toString());
            } else {
                this.f14537b.a(this.f14536a.getText().toString());
            }
            int id2 = this.f14536a.getId();
            if (id2 == b.f.bS) {
                this.f14537b.k();
            } else if (id2 == b.f.bR) {
                ReschedulePickerBsdFragment reschedulePickerBsdFragment = this.f14537b;
                reschedulePickerBsdFragment.a(kotlin.collections.j.d(reschedulePickerBsdFragment.m().j, this.f14537b.m().k));
            }
            FontButton fontButton = this.f14537b.m().f11801a;
            kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnSave");
            String f14531d = this.f14537b.getF14531d();
            if (!(f14531d == null || kotlin.text.n.a((CharSequence) f14531d))) {
                String e = this.f14537b.getE();
                if (!(e == null || kotlin.text.n.a((CharSequence) e))) {
                    z = true;
                }
            }
            fontButton.setEnabled(z);
        }
    }

    public final void k() {
        this.f14531d = (String) null;
        Chip chip = m().f11804d;
        kotlin.jvm.internal.j.a((Object) chip, "binding.cTime1");
        chip.setChecked(false);
        Chip chip2 = m().f11804d;
        kotlin.jvm.internal.j.a((Object) chip2, "binding.cTime1");
        chip2.setEnabled(true);
        Chip chip3 = m().e;
        kotlin.jvm.internal.j.a((Object) chip3, "binding.cTime2");
        chip3.setChecked(false);
        Chip chip4 = m().e;
        kotlin.jvm.internal.j.a((Object) chip4, "binding.cTime2");
        chip4.setEnabled(true);
        Chip chip5 = m().f;
        kotlin.jvm.internal.j.a((Object) chip5, "binding.cTime3");
        chip5.setChecked(false);
        Chip chip6 = m().f;
        kotlin.jvm.internal.j.a((Object) chip6, "binding.cTime3");
        chip6.setEnabled(true);
        Chip chip7 = m().g;
        kotlin.jvm.internal.j.a((Object) chip7, "binding.cTime4");
        chip7.setChecked(false);
        Chip chip8 = m().g;
        kotlin.jvm.internal.j.a((Object) chip8, "binding.cTime4");
        chip8.setEnabled(true);
        Chip chip9 = m().h;
        kotlin.jvm.internal.j.a((Object) chip9, "binding.cTime5");
        chip9.setChecked(false);
        Chip chip10 = m().h;
        kotlin.jvm.internal.j.a((Object) chip10, "binding.cTime5");
        chip10.setEnabled(true);
    }

    public final void a(LinearLayout linearLayout, String str) {
        kotlin.jvm.internal.j.c(linearLayout, "container");
        kotlin.jvm.internal.j.c(str, "text");
        int childCount = linearLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = linearLayout.getChildAt(i);
            if (!(childAt instanceof Chip)) {
                childAt = null;
            }
            Chip chip = (Chip) childAt;
            if (kotlin.jvm.internal.j.a((Object) String.valueOf(chip != null ? chip.getText() : null), (Object) str)) {
                if (chip != null) {
                    chip.setChecked(true);
                }
                this.e = str;
                return;
            }
        }
    }

    public final void a(String str, List<? extends LinearLayout> list) {
        kotlin.jvm.internal.j.c(str, "text");
        kotlin.jvm.internal.j.c(list, "containers");
        for (LinearLayout linearLayout : list) {
            int childCount = linearLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = linearLayout.getChildAt(i);
                if (!(childAt instanceof Chip)) {
                    childAt = null;
                }
                Chip chip = (Chip) childAt;
                if (kotlin.jvm.internal.j.a((Object) String.valueOf(chip != null ? chip.getText() : null), (Object) str)) {
                    if (chip != null) {
                        chip.setChecked(true);
                    }
                    this.f14531d = str;
                    return;
                }
            }
        }
    }
}
