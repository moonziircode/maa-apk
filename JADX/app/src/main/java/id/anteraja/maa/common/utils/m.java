package id.anteraja.maa.common.utils;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.text.Editable;
import android.text.Selection;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.appcompat.app.c;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.textfield.TextInputEditText;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.common.a;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.model.MaaPaymentMethod;
import id.anteraja.maa.common.model.MaaService;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.maa.common.utils.ui.MaaPackagingAdapter;
import id.anteraja.maa.db.service.model.MaaPackaging;
import id.anteraja.maa.db.service.repository.MaaPackagingsRepository;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000²\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\\\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u001a,\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u0011\u001aX\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u001a\u001aW\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u001e¢\u0006\u0002\u0010\u001f\u001aW\u0010 \u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u001e¢\u0006\u0002\u0010\u001f\u001a1\u0010!\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\f\u001a\u00020\t¢\u0006\u0002\u0010\"\u001a\"\u0010#\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010$\u001aN\u0010%\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u00142\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010'\u001a\u001c\u0010(\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010*\u001a2\u0010+\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010-\u001aF\u0010.\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010/\u001a\"\u00100\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u000101\u001a\"\u00102\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u000103\u001aZ\u00104\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u00105\u001a\u00020\u00142\u0006\u00106\u001a\u00020\u00142\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010/\u001aW\u00107\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u001e¢\u0006\u0002\u0010\u001f\u001aR\u00108\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\t2\u0016\u00109\u001a\u0012\u0012\u0004\u0012\u00020:0\u0005j\b\u0012\u0004\u0012\u00020:`\u00072\u0016\u0010;\u001a\u0012\u0012\u0004\u0012\u00020<0\u0005j\b\u0012\u0004\u0012\u00020<`\u00072\b\u0010\r\u001a\u0004\u0018\u00010=\u001a:\u0010>\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\t2\u0006\u0010?\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u00062\u0006\u0010@\u001a\u00020\u001d2\b\u0010\r\u001a\u0004\u0018\u00010A\u001a{\u0010B\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\u00062\u001a\u0010D\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0006`\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010E¢\u0006\u0002\u0010F\u001a&\u0010G\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020H2\u0006\u0010I\u001a\u00020\t2\u0006\u0010J\u001a\u00020\u00062\u0006\u0010K\u001a\u00020L¨\u0006M"}, d2 = {"showCashOpnameDialog", BuildConfig.FLAVOR, "context", "Landroid/app/Activity;", "selected", "Ljava/util/ArrayList;", BuildConfig.FLAVOR, "Lkotlin/collections/ArrayList;", "isTwoButton", BuildConfig.FLAVOR, "btnYesText", "btnNoText", "isCancelable", "customDialogListener", "Lid/anteraja/maa/common/utils/CashOpnameListener;", "showCustomCashPaymentDialog", "showCashInput", "Lid/anteraja/maa/common/utils/CustomCashPaymentDialogListener;", "showCustomContactDialog", "titleText", BuildConfig.FLAVOR, "btnB1Label", "btnB2Label", "btnB3Label", "phoneNumber", "waybill", "Lid/anteraja/maa/common/utils/CustomDialogContactListener;", "showCustomDialog", "drawableIcon", BuildConfig.FLAVOR, "Lid/anteraja/maa/common/utils/CustomDialogListener;", "(Landroid/app/Activity;ZLjava/lang/Integer;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;ZLid/anteraja/maa/common/utils/CustomDialogListener;)V", "showCustomDialog2", "showCustomDialogInfo", "(Landroid/app/Activity;Ljava/lang/Integer;Ljava/lang/CharSequence;Z)V", "showCustomFilterComisionDialog", "Lid/anteraja/maa/common/utils/CustomFilterCommisionDialogListener;", "showCustomNoIconDialog", "descText", "Lid/anteraja/maa/common/utils/CustomNoIconDialogListener;", "showCustomReminderDialog", "onClick", "Lkotlin/Function0;", "showCustomReprintDialog", "buttonText", "Lid/anteraja/maa/common/utils/CustomReprintDialogListener;", "showCustomScanDialog", "Lid/anteraja/maa/common/utils/CustomDialogScanListener;", "showCustomSpinnerDialog", "Lid/anteraja/maa/common/utils/CustomSpinnerDialogListener;", "showCustomSubmissionTypeDialog", "Lid/anteraja/maa/common/utils/CustomSubmissionTypeDialogListener;", "showCustomVerticalBtnDialog", "labelText", "infoText", "showDialogErrorMsg", "showFilterHistoryDialog", "serviceOptions", "Lid/anteraja/maa/common/model/MaaService;", "paymentOptions", "Lid/anteraja/maa/common/model/MaaPaymentMethod;", "Lid/anteraja/maa/common/utils/FilterHistoryDialogListener;", "showSingleEditextDialog", "titleDesc", "type", "Lid/anteraja/maa/common/utils/SingleEditextDialogListener;", "showSubmissionInfoDialog", "typeSubmission", "listDetails", "Lid/anteraja/maa/common/utils/CustomSubmissionDialogListener;", "(Landroid/app/Activity;ZLjava/lang/Integer;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;ZLid/anteraja/maa/common/utils/CustomSubmissionDialogListener;)V", "updateVersionMaa", "Landroid/content/Context;", "mustUpdate", "updateVersion", "listener", "Lid/anteraja/maa/common/utils/UpdateVersionListener;", "common_release"}, k = 2, mv = {1, 1, 15})
public final class m {
    public static final void a(Context context, boolean z2, String str, UpdateVersionListener updateVersionListener) {
        kotlin.jvm.internal.j.c(context, "context");
        kotlin.jvm.internal.j.c(str, "updateVersion");
        kotlin.jvm.internal.j.c(updateVersionListener, "listener");
        c.a aVar = new c.a(context);
        View viewInflate = LayoutInflater.from(context).inflate(a.c.w, (ViewGroup) null);
        kotlin.jvm.internal.j.a((Object) viewInflate, "LayoutInflater.from(cont…maa_update_version, null)");
        aVar.b(viewInflate);
        androidx.appcompat.app.c cVarB = aVar.b();
        kotlin.jvm.internal.j.a((Object) cVarB, "builder.create()");
        AppCompatTextView appCompatTextView = (AppCompatTextView) viewInflate.findViewById(a.b.ap);
        kotlin.jvm.internal.j.a((Object) appCompatTextView, "layoutUpdateVersion.labelTitleDialog");
        appCompatTextView.setText(CommonLib.f16471b.a().getString(a.d.f, str));
        if (z2) {
            FontButton fontButton = (FontButton) viewInflate.findViewById(a.b.k);
            kotlin.jvm.internal.j.a((Object) fontButton, "layoutUpdateVersion.btnNo");
            fontButton.setVisibility(8);
            cVarB.setCancelable(false);
            cVarB.setCanceledOnTouchOutside(false);
        } else if (!z2) {
            FontButton fontButton2 = (FontButton) viewInflate.findViewById(a.b.k);
            kotlin.jvm.internal.j.a((Object) fontButton2, "layoutUpdateVersion.btnNo");
            fontButton2.setVisibility(0);
            cVarB.setCancelable(true);
        }
        ((FontButton) viewInflate.findViewById(a.b.k)).setOnClickListener(new ah(cVarB));
        ((FontButton) viewInflate.findViewById(a.b.m)).setOnClickListener(new ai(updateVersionListener, cVarB));
        cVarB.show();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class ah implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.app.c f16546a;

        ah(androidx.appcompat.app.c cVar) {
            this.f16546a = cVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            com.d.a.a.a.b("UPDATE_STATE", 0);
            this.f16546a.dismiss();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class ai implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ UpdateVersionListener f16547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.app.c f16548b;

        ai(UpdateVersionListener updateVersionListener, androidx.appcompat.app.c cVar) {
            this.f16547a = updateVersionListener;
            this.f16548b = cVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f16547a.a();
            this.f16548b.dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [T, java.util.Date] */
    /* JADX WARN: Type inference failed for: r2v15, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v6, types: [T, java.util.Date] */
    /* JADX WARN: Type inference failed for: r3v25, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v18, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v2, types: [T, java.util.Date] */
    public static final void a(Activity activity, boolean z2, ArrayList<MaaService> arrayList, ArrayList<MaaPaymentMethod> arrayList2, FilterHistoryDialogListener filterHistoryDialogListener) {
        kotlin.jvm.internal.j.c(activity, "context");
        kotlin.jvm.internal.j.c(arrayList, "serviceOptions");
        kotlin.jvm.internal.j.c(arrayList2, "paymentOptions");
        Activity activity2 = activity;
        View viewInflate = LayoutInflater.from(activity2).inflate(a.c.m, (ViewGroup) null);
        kotlin.jvm.internal.j.a((Object) viewInflate, "LayoutInflater.from(cont…ter_history_dialog, null)");
        s.d dVar = new s.d();
        ?? r2 = (Date) 0;
        dVar.f17401a = r2;
        s.d dVar2 = new s.d();
        dVar2.f17401a = r2;
        int i2 = Calendar.getInstance().get(1);
        int i3 = Calendar.getInstance().get(2);
        Calendar calendar = Calendar.getInstance();
        StringUtils stringUtils = StringUtils.f16651a;
        StringBuilder sb = new StringBuilder();
        int i4 = i3 + 1;
        sb.append(i4);
        sb.append(' ');
        sb.append(i2);
        Date dateA = stringUtils.a(sb.toString(), "MM yyyy", (Locale) null);
        kotlin.jvm.internal.j.a((Object) calendar, "c");
        calendar.setTime(dateA);
        calendar.set(5, 1);
        Date time = calendar.getTime();
        dVar.f17401a = calendar.getTime();
        calendar.set(5, calendar.getActualMaximum(5));
        Date time2 = calendar.getTime();
        dVar2.f17401a = calendar.getTime();
        int i5 = 0;
        ArrayList arrayListD = kotlin.collections.j.d("Pilih Bulan", "Januari " + i2, "Februari " + i2, "Maret " + i2, "April " + i2, "Mei " + i2, "Juni " + i2, "Juli " + i2, "Agustus " + i2, "September " + i2, "Oktober " + i2, "November " + i2, "Desember " + i2);
        s.d dVar3 = new s.d();
        dVar3.f17401a = kotlin.collections.j.d("Pilih Service");
        s.d dVar4 = new s.d();
        dVar4.f17401a = kotlin.collections.j.d(BuildConfig.FLAVOR);
        s.d dVar5 = new s.d();
        dVar5.f17401a = BuildConfig.FLAVOR;
        s.d dVar6 = new s.d();
        dVar6.f17401a = kotlin.collections.j.d("Pilih Service");
        int size = arrayList.size();
        while (i5 < size) {
            int i6 = size;
            ((ArrayList) dVar3.f17401a).add(arrayList.get(i5).getCode() + " - " + arrayList.get(i5).getName());
            ((ArrayList) dVar4.f17401a).add(arrayList.get(i5).getCode());
            i5++;
            size = i6;
            dVar5 = dVar5;
        }
        s.d dVar7 = dVar5;
        int size2 = arrayList2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            ((ArrayList) dVar6.f17401a).add(arrayList2.get(i7).getCode());
        }
        ((TextInputEditText) viewInflate.findViewById(a.b.Q)).setText((CharSequence) arrayListD.get(i4));
        ab abVar = new ab(activity, arrayListD, activity2, a.c.C, arrayListD);
        ad adVar = new ad(activity, dVar3, activity2, a.c.C, (ArrayList) dVar3.f17401a);
        ac acVar = new ac(activity, dVar6, activity2, a.c.C, (ArrayList) dVar6.f17401a);
        c.a aVar = new c.a(activity2);
        aVar.b(viewInflate);
        androidx.appcompat.app.c cVarB = aVar.b();
        kotlin.jvm.internal.j.a((Object) cVarB, "builder.create()");
        ((TextInputEditText) viewInflate.findViewById(a.b.Q)).setOnClickListener(new w(activity, abVar, viewInflate, arrayListD, i2, dVar, dVar2));
        ((TextInputEditText) viewInflate.findViewById(a.b.S)).setOnClickListener(new x(activity, adVar, viewInflate, dVar3, dVar7, dVar4));
        ((TextInputEditText) viewInflate.findViewById(a.b.R)).setOnClickListener(new y(activity, acVar, viewInflate, dVar6));
        ((FontButton) viewInflate.findViewById(a.b.m)).setOnClickListener(new z(dVar, dVar2, viewInflate, filterHistoryDialogListener, dVar7, cVarB));
        ((FontButton) viewInflate.findViewById(a.b.k)).setOnClickListener(new aa(dVar, time, dVar2, time2, viewInflate, arrayListD, i3, dVar7));
        Window window = cVarB.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        cVarB.setCancelable(z2);
        cVarB.show();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\f"}, d2 = {"id/anteraja/maa/common/utils/DialogUtilKt$showFilterHistoryDialog$spinnerMonthAdapter$1", "Landroid/widget/ArrayAdapter;", BuildConfig.FLAVOR, "getView", "Landroid/view/View;", "position", BuildConfig.FLAVOR, "convertView", "parent", "Landroid/view/ViewGroup;", "isEnabled", BuildConfig.FLAVOR, "common_release"}, k = 1, mv = {1, 1, 15})
    public static final class ab extends ArrayAdapter<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f16532a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f16533b;

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int position) {
            return position != 0;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        ab(Activity activity, ArrayList arrayList, Context context, int i, List list) {
            super(context, i, list);
            this.f16532a = activity;
            this.f16533b = arrayList;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            kotlin.jvm.internal.j.c(parent, "parent");
            View view = super.getView(position, convertView, parent);
            kotlin.jvm.internal.j.a((Object) view, "super.getView(position, convertView, parent)");
            if (view != null) {
                FontTextView fontTextView = (FontTextView) view;
                if (position == 0) {
                    fontTextView.setTextColor(-7829368);
                } else {
                    fontTextView.setTextColor(-16777216);
                }
                return view;
            }
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.common.utils.ui.FontTextView");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\f"}, d2 = {"id/anteraja/maa/common/utils/DialogUtilKt$showFilterHistoryDialog$spinnerServiceAdapter$1", "Landroid/widget/ArrayAdapter;", BuildConfig.FLAVOR, "getView", "Landroid/view/View;", "position", BuildConfig.FLAVOR, "convertView", "parent", "Landroid/view/ViewGroup;", "isEnabled", BuildConfig.FLAVOR, "common_release"}, k = 1, mv = {1, 1, 15})
    public static final class ad extends ArrayAdapter<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f16536a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s.d f16537b;

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int position) {
            return position != 0;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        ad(Activity activity, s.d dVar, Context context, int i, List list) {
            super(context, i, list);
            this.f16536a = activity;
            this.f16537b = dVar;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            kotlin.jvm.internal.j.c(parent, "parent");
            View view = super.getView(position, convertView, parent);
            kotlin.jvm.internal.j.a((Object) view, "super.getView(position, convertView, parent)");
            if (view != null) {
                FontTextView fontTextView = (FontTextView) view;
                if (position == 0) {
                    fontTextView.setTextColor(-7829368);
                } else {
                    fontTextView.setTextColor(-16777216);
                }
                return view;
            }
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.common.utils.ui.FontTextView");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\f"}, d2 = {"id/anteraja/maa/common/utils/DialogUtilKt$showFilterHistoryDialog$spinnerPaymentAdapter$1", "Landroid/widget/ArrayAdapter;", BuildConfig.FLAVOR, "getView", "Landroid/view/View;", "position", BuildConfig.FLAVOR, "convertView", "parent", "Landroid/view/ViewGroup;", "isEnabled", BuildConfig.FLAVOR, "common_release"}, k = 1, mv = {1, 1, 15})
    public static final class ac extends ArrayAdapter<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f16534a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s.d f16535b;

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int position) {
            return position != 0;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        ac(Activity activity, s.d dVar, Context context, int i, List list) {
            super(context, i, list);
            this.f16534a = activity;
            this.f16535b = dVar;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            kotlin.jvm.internal.j.c(parent, "parent");
            View view = super.getView(position, convertView, parent);
            kotlin.jvm.internal.j.a((Object) view, "super.getView(position, convertView, parent)");
            if (view != null) {
                FontTextView fontTextView = (FontTextView) view;
                if (position == 0) {
                    fontTextView.setTextColor(-7829368);
                } else {
                    fontTextView.setTextColor(-16777216);
                }
                return view;
            }
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.common.utils.ui.FontTextView");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class w implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f16605a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ab f16606b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f16607c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ArrayList f16608d;
        final /* synthetic */ int e;
        final /* synthetic */ s.d f;
        final /* synthetic */ s.d g;

        w(Activity activity, ab abVar, View view, ArrayList arrayList, int i, s.d dVar, s.d dVar2) {
            this.f16605a = activity;
            this.f16606b = abVar;
            this.f16607c = view;
            this.f16608d = arrayList;
            this.e = i;
            this.f = dVar;
            this.g = dVar2;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            final Calendar calendar = Calendar.getInstance();
            new c.a(this.f16605a).a(this.f16606b, new DialogInterface.OnClickListener() { // from class: id.anteraja.maa.common.utils.m.w.1
                /* JADX WARN: Type inference failed for: r1v3, types: [T, java.util.Date] */
                /* JADX WARN: Type inference failed for: r4v8, types: [T, java.util.Date] */
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    ((TextInputEditText) w.this.f16607c.findViewById(a.b.Q)).setText((CharSequence) w.this.f16608d.get(i));
                    StringUtils stringUtils = StringUtils.f16651a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i);
                    sb.append(' ');
                    sb.append(w.this.e);
                    Date dateA = stringUtils.a(sb.toString(), "MM yyyy", (Locale) null);
                    Calendar calendar2 = calendar;
                    kotlin.jvm.internal.j.a((Object) calendar2, "c");
                    calendar2.setTime(dateA);
                    calendar.set(5, 1);
                    s.d dVar = w.this.f;
                    Calendar calendar3 = calendar;
                    kotlin.jvm.internal.j.a((Object) calendar3, "c");
                    dVar.f17401a = calendar3.getTime();
                    Calendar calendar4 = calendar;
                    calendar4.set(5, calendar4.getActualMaximum(5));
                    s.d dVar2 = w.this.g;
                    Calendar calendar5 = calendar;
                    kotlin.jvm.internal.j.a((Object) calendar5, "c");
                    dVar2.f17401a = calendar5.getTime();
                }
            }).b().show();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class x implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f16611a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ad f16612b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f16613c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ s.d f16614d;
        final /* synthetic */ s.d e;
        final /* synthetic */ s.d f;

        x(Activity activity, ad adVar, View view, s.d dVar, s.d dVar2, s.d dVar3) {
            this.f16611a = activity;
            this.f16612b = adVar;
            this.f16613c = view;
            this.f16614d = dVar;
            this.e = dVar2;
            this.f = dVar3;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            new c.a(this.f16611a).a(this.f16612b, new DialogInterface.OnClickListener() { // from class: id.anteraja.maa.common.utils.m.x.1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r3v2, types: [T, java.lang.String] */
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    ((TextInputEditText) x.this.f16613c.findViewById(a.b.S)).setText((CharSequence) ((ArrayList) x.this.f16614d.f17401a).get(i));
                    s.d dVar = x.this.e;
                    Object obj = ((ArrayList) x.this.f.f17401a).get(i);
                    kotlin.jvm.internal.j.a(obj, "serviceCodeList[which]");
                    dVar.f17401a = (String) obj;
                }
            }).b().show();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class y implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f16616a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ac f16617b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f16618c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ s.d f16619d;

        y(Activity activity, ac acVar, View view, s.d dVar) {
            this.f16616a = activity;
            this.f16617b = acVar;
            this.f16618c = view;
            this.f16619d = dVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            new c.a(this.f16616a).a(this.f16617b, new DialogInterface.OnClickListener() { // from class: id.anteraja.maa.common.utils.m.y.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    ((TextInputEditText) y.this.f16618c.findViewById(a.b.R)).setText((CharSequence) ((ArrayList) y.this.f16619d.f17401a).get(i));
                }
            }).b().show();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class z implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s.d f16621a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s.d f16622b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f16623c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ FilterHistoryDialogListener f16624d;
        final /* synthetic */ s.d e;
        final /* synthetic */ androidx.appcompat.app.c f;

        z(s.d dVar, s.d dVar2, View view, FilterHistoryDialogListener filterHistoryDialogListener, s.d dVar3, androidx.appcompat.app.c cVar) {
            this.f16621a = dVar;
            this.f16622b = dVar2;
            this.f16623c = view;
            this.f16624d = filterHistoryDialogListener;
            this.e = dVar3;
            this.f = cVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (((Date) this.f16621a.f17401a) == null || ((Date) this.f16622b.f17401a) == null) {
                UiHelper.f16652a.a(this.f16623c, "Belum memilih filter bulan");
                return;
            }
            FilterHistoryDialogListener filterHistoryDialogListener = this.f16624d;
            if (filterHistoryDialogListener != null) {
                Date date = (Date) this.f16621a.f17401a;
                if (date == null) {
                    kotlin.jvm.internal.j.a();
                }
                Date date2 = (Date) this.f16622b.f17401a;
                if (date2 == null) {
                    kotlin.jvm.internal.j.a();
                }
                TextInputEditText textInputEditText = (TextInputEditText) this.f16623c.findViewById(a.b.Q);
                kotlin.jvm.internal.j.a((Object) textInputEditText, "layoutCustomDialog.filterMonth");
                String strValueOf = String.valueOf(textInputEditText.getText());
                String str = (String) this.e.f17401a;
                TextInputEditText textInputEditText2 = (TextInputEditText) this.f16623c.findViewById(a.b.R);
                kotlin.jvm.internal.j.a((Object) textInputEditText2, "layoutCustomDialog.filterPayment");
                filterHistoryDialogListener.a(date, date2, strValueOf, str, String.valueOf(textInputEditText2.getText()));
            }
            this.f.dismiss();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class aa implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s.d f16528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Date f16529b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ s.d f16530c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Date f16531d;
        final /* synthetic */ View e;
        final /* synthetic */ ArrayList f;
        final /* synthetic */ int g;
        final /* synthetic */ s.d h;

        aa(s.d dVar, Date date, s.d dVar2, Date date2, View view, ArrayList arrayList, int i, s.d dVar3) {
            this.f16528a = dVar;
            this.f16529b = date;
            this.f16530c = dVar2;
            this.f16531d = date2;
            this.e = view;
            this.f = arrayList;
            this.g = i;
            this.h = dVar3;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.Date] */
        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.util.Date] */
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f16528a.f17401a = this.f16529b;
            this.f16530c.f17401a = this.f16531d;
            ((TextInputEditText) this.e.findViewById(a.b.Q)).setText((CharSequence) this.f.get(this.g + 1));
            TextInputEditText textInputEditText = (TextInputEditText) this.e.findViewById(a.b.S);
            kotlin.jvm.internal.j.a((Object) textInputEditText, "layoutCustomDialog.filterService");
            CharSequence charSequence = (CharSequence) null;
            textInputEditText.setText(charSequence);
            this.h.f17401a = BuildConfig.FLAVOR;
            TextInputEditText textInputEditText2 = (TextInputEditText) this.e.findViewById(a.b.R);
            kotlin.jvm.internal.j.a((Object) textInputEditText2, "layoutCustomDialog.filterPayment");
            textInputEditText2.setText(charSequence);
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.util.Date] */
    /* JADX WARN: Type inference failed for: r0v20, types: [T, java.util.Date] */
    /* JADX WARN: Type inference failed for: r2v32, types: [T, java.util.Date] */
    public static final void a(Activity activity, boolean z2, CustomFilterCommisionDialogListener customFilterCommisionDialogListener) {
        kotlin.jvm.internal.j.c(activity, "context");
        Activity activity2 = activity;
        View viewInflate = LayoutInflater.from(activity2).inflate(a.c.n, (ViewGroup) null);
        kotlin.jvm.internal.j.a((Object) viewInflate, "LayoutInflater.from(cont…lter_komisi_dialog, null)");
        boolean zA = com.d.a.a.a.a("IS_PICKUP_ENABLED", false);
        boolean zA2 = com.d.a.a.a.a("IS_DELIVERY_ENABLED", false);
        int i2 = Calendar.getInstance().get(1);
        int i3 = Calendar.getInstance().get(2);
        ArrayList arrayListD = kotlin.collections.j.d("Pilih Bulan", "Januari " + i2, "Februari " + i2, "Maret " + i2, "April " + i2, "Mei " + i2, "Juni " + i2, "Juli " + i2, "Agustus " + i2, "September " + i2, "Oktober " + i2, "November " + i2, "Desember " + i2);
        l lVar = new l(activity, arrayListD, activity2, a.c.C, arrayListD);
        if (zA) {
            CheckBox checkBox = (CheckBox) viewInflate.findViewById(a.b.A);
            kotlin.jvm.internal.j.a((Object) checkBox, "layoutCustomDialog.cbPickup");
            checkBox.setVisibility(0);
        }
        if (zA2) {
            CheckBox checkBox2 = (CheckBox) viewInflate.findViewById(a.b.y);
            kotlin.jvm.internal.j.a((Object) checkBox2, "layoutCustomDialog.cbDelivery");
            checkBox2.setVisibility(0);
        }
        c.a aVar = new c.a(activity2);
        aVar.b(viewInflate);
        androidx.appcompat.app.c cVarB = aVar.b();
        kotlin.jvm.internal.j.a((Object) cVarB, "builder.create()");
        s.d dVar = new s.d();
        ?? r0 = (Date) 0;
        dVar.f17401a = r0;
        s.d dVar2 = new s.d();
        dVar2.f17401a = r0;
        ((TextInputEditText) viewInflate.findViewById(a.b.av)).setOnClickListener(new i(activity, lVar, viewInflate, arrayListD, i2, dVar, dVar2));
        Calendar calendar = Calendar.getInstance();
        int i4 = i3 + 1;
        ((TextInputEditText) viewInflate.findViewById(a.b.av)).setText((CharSequence) arrayListD.get(i4));
        StringUtils stringUtils = StringUtils.f16651a;
        StringBuilder sb = new StringBuilder();
        sb.append(i4);
        sb.append(' ');
        sb.append(i2);
        Date dateA = stringUtils.a(sb.toString(), "MM yyyy", (Locale) null);
        kotlin.jvm.internal.j.a((Object) calendar, "c");
        calendar.setTime(dateA);
        calendar.set(5, 1);
        dVar.f17401a = calendar.getTime();
        calendar.set(5, calendar.getActualMaximum(5));
        dVar2.f17401a = calendar.getTime();
        ((FontButton) viewInflate.findViewById(a.b.m)).setOnClickListener(new j(dVar, dVar2, viewInflate, customFilterCommisionDialogListener, cVarB));
        ((FontButton) viewInflate.findViewById(a.b.k)).setOnClickListener(new k(dVar, dVar2, viewInflate));
        Window window = cVarB.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        cVarB.setCancelable(z2);
        cVarB.show();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\f"}, d2 = {"id/anteraja/maa/common/utils/DialogUtilKt$showCustomFilterComisionDialog$spinnerArrayAdapter$1", "Landroid/widget/ArrayAdapter;", BuildConfig.FLAVOR, "getView", "Landroid/view/View;", "position", BuildConfig.FLAVOR, "convertView", "parent", "Landroid/view/ViewGroup;", "isEnabled", BuildConfig.FLAVOR, "common_release"}, k = 1, mv = {1, 1, 15})
    public static final class l extends ArrayAdapter<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f16582a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f16583b;

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int position) {
            return position != 0;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(Activity activity, ArrayList arrayList, Context context, int i, List list) {
            super(context, i, list);
            this.f16582a = activity;
            this.f16583b = arrayList;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            kotlin.jvm.internal.j.c(parent, "parent");
            View view = super.getView(position, convertView, parent);
            kotlin.jvm.internal.j.a((Object) view, "super.getView(position, convertView, parent)");
            if (view != null) {
                FontTextView fontTextView = (FontTextView) view;
                if (position == 0) {
                    fontTextView.setTextColor(-7829368);
                } else {
                    fontTextView.setTextColor(-16777216);
                }
                return view;
            }
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.common.utils.ui.FontTextView");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class i implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f16569a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l f16570b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f16571c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ArrayList f16572d;
        final /* synthetic */ int e;
        final /* synthetic */ s.d f;
        final /* synthetic */ s.d g;

        i(Activity activity, l lVar, View view, ArrayList arrayList, int i, s.d dVar, s.d dVar2) {
            this.f16569a = activity;
            this.f16570b = lVar;
            this.f16571c = view;
            this.f16572d = arrayList;
            this.e = i;
            this.f = dVar;
            this.g = dVar2;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            final Calendar calendar = Calendar.getInstance();
            new c.a(this.f16569a).a(this.f16570b, new DialogInterface.OnClickListener() { // from class: id.anteraja.maa.common.utils.m.i.1
                /* JADX WARN: Type inference failed for: r1v3, types: [T, java.util.Date] */
                /* JADX WARN: Type inference failed for: r4v8, types: [T, java.util.Date] */
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    ((TextInputEditText) i.this.f16571c.findViewById(a.b.av)).setText((CharSequence) i.this.f16572d.get(i));
                    StringUtils stringUtils = StringUtils.f16651a;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i);
                    sb.append(' ');
                    sb.append(i.this.e);
                    Date dateA = stringUtils.a(sb.toString(), "MM yyyy", (Locale) null);
                    Calendar calendar2 = calendar;
                    kotlin.jvm.internal.j.a((Object) calendar2, "c");
                    calendar2.setTime(dateA);
                    calendar.set(5, 1);
                    s.d dVar = i.this.f;
                    Calendar calendar3 = calendar;
                    kotlin.jvm.internal.j.a((Object) calendar3, "c");
                    dVar.f17401a = calendar3.getTime();
                    Calendar calendar4 = calendar;
                    calendar4.set(5, calendar4.getActualMaximum(5));
                    s.d dVar2 = i.this.g;
                    Calendar calendar5 = calendar;
                    kotlin.jvm.internal.j.a((Object) calendar5, "c");
                    dVar2.f17401a = calendar5.getTime();
                }
            }).b().show();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class j implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s.d f16575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s.d f16576b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f16577c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CustomFilterCommisionDialogListener f16578d;
        final /* synthetic */ androidx.appcompat.app.c e;

        j(s.d dVar, s.d dVar2, View view, CustomFilterCommisionDialogListener customFilterCommisionDialogListener, androidx.appcompat.app.c cVar) {
            this.f16575a = dVar;
            this.f16576b = dVar2;
            this.f16577c = view;
            this.f16578d = customFilterCommisionDialogListener;
            this.e = cVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (((Date) this.f16575a.f17401a) == null || ((Date) this.f16576b.f17401a) == null) {
                UiHelper.f16652a.a(this.f16577c, "Belum memilih filter bulan");
                return;
            }
            CheckBox checkBox = (CheckBox) this.f16577c.findViewById(a.b.z);
            kotlin.jvm.internal.j.a((Object) checkBox, "layoutCustomDialog.cbDropoff");
            if (!checkBox.isChecked()) {
                CheckBox checkBox2 = (CheckBox) this.f16577c.findViewById(a.b.y);
                kotlin.jvm.internal.j.a((Object) checkBox2, "layoutCustomDialog.cbDelivery");
                if (!checkBox2.isChecked()) {
                    CheckBox checkBox3 = (CheckBox) this.f16577c.findViewById(a.b.A);
                    kotlin.jvm.internal.j.a((Object) checkBox3, "layoutCustomDialog.cbPickup");
                    if (!checkBox3.isChecked()) {
                        UiHelper.f16652a.a(this.f16577c, "Belum memilih checkbox");
                        return;
                    }
                }
            }
            CustomFilterCommisionDialogListener customFilterCommisionDialogListener = this.f16578d;
            if (customFilterCommisionDialogListener != null) {
                Date date = (Date) this.f16575a.f17401a;
                if (date == null) {
                    kotlin.jvm.internal.j.a();
                }
                Date date2 = (Date) this.f16576b.f17401a;
                if (date2 == null) {
                    kotlin.jvm.internal.j.a();
                }
                TextInputEditText textInputEditText = (TextInputEditText) this.f16577c.findViewById(a.b.av);
                kotlin.jvm.internal.j.a((Object) textInputEditText, "layoutCustomDialog.startDate");
                String strValueOf = String.valueOf(textInputEditText.getText());
                CheckBox checkBox4 = (CheckBox) this.f16577c.findViewById(a.b.A);
                kotlin.jvm.internal.j.a((Object) checkBox4, "layoutCustomDialog.cbPickup");
                boolean zIsChecked = checkBox4.isChecked();
                CheckBox checkBox5 = (CheckBox) this.f16577c.findViewById(a.b.y);
                kotlin.jvm.internal.j.a((Object) checkBox5, "layoutCustomDialog.cbDelivery");
                boolean zIsChecked2 = checkBox5.isChecked();
                CheckBox checkBox6 = (CheckBox) this.f16577c.findViewById(a.b.z);
                kotlin.jvm.internal.j.a((Object) checkBox6, "layoutCustomDialog.cbDropoff");
                customFilterCommisionDialogListener.a(date, date2, strValueOf, zIsChecked, zIsChecked2, checkBox6.isChecked());
            }
            this.e.dismiss();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class k implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s.d f16579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s.d f16580b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f16581c;

        k(s.d dVar, s.d dVar2, View view) {
            this.f16579a = dVar;
            this.f16580b = dVar2;
            this.f16581c = view;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [T, java.util.Date] */
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ?? r1 = (Date) 0;
            this.f16579a.f17401a = r1;
            this.f16580b.f17401a = r1;
            TextInputEditText textInputEditText = (TextInputEditText) this.f16581c.findViewById(a.b.av);
            kotlin.jvm.internal.j.a((Object) textInputEditText, "layoutCustomDialog.startDate");
            textInputEditText.setText((CharSequence) null);
            CheckBox checkBox = (CheckBox) this.f16581c.findViewById(a.b.y);
            kotlin.jvm.internal.j.a((Object) checkBox, "layoutCustomDialog.cbDelivery");
            checkBox.setChecked(false);
            CheckBox checkBox2 = (CheckBox) this.f16581c.findViewById(a.b.A);
            kotlin.jvm.internal.j.a((Object) checkBox2, "layoutCustomDialog.cbPickup");
            checkBox2.setChecked(false);
            CheckBox checkBox3 = (CheckBox) this.f16581c.findViewById(a.b.z);
            kotlin.jvm.internal.j.a((Object) checkBox3, "layoutCustomDialog.cbDropoff");
            checkBox3.setChecked(false);
        }
    }

    public static final void a(Activity activity, boolean z2, String str, String str2, int i2, SingleEditextDialogListener singleEditextDialogListener) {
        kotlin.jvm.internal.j.c(activity, "context");
        kotlin.jvm.internal.j.c(str, "titleDesc");
        kotlin.jvm.internal.j.c(str2, "buttonText");
        Activity activity2 = activity;
        View viewInflate = LayoutInflater.from(activity2).inflate(a.c.v, (ViewGroup) null);
        kotlin.jvm.internal.j.a((Object) viewInflate, "LayoutInflater.from(cont…le_edittext_dialog, null)");
        c.a aVar = new c.a(activity2);
        aVar.b(viewInflate);
        FontButton fontButton = (FontButton) viewInflate.findViewById(a.b.m);
        kotlin.jvm.internal.j.a((Object) fontButton, "layoutCustomDialog.btnYes");
        fontButton.setText(str2);
        AppCompatTextView appCompatTextView = (AppCompatTextView) viewInflate.findViewById(a.b.ap);
        kotlin.jvm.internal.j.a((Object) appCompatTextView, "layoutCustomDialog.labelTitleDialog");
        appCompatTextView.setText(str);
        TextInputEditText textInputEditText = (TextInputEditText) viewInflate.findViewById(a.b.O);
        kotlin.jvm.internal.j.a((Object) textInputEditText, "layoutCustomDialog.etPhone");
        textInputEditText.setInputType(i2);
        if (i2 == 3) {
            ((TextInputEditText) viewInflate.findViewById(a.b.O)).setText(CommonLib.f16471b.a().getString(a.d.g));
            TextInputEditText textInputEditText2 = (TextInputEditText) viewInflate.findViewById(a.b.O);
            kotlin.jvm.internal.j.a((Object) textInputEditText2, "layoutCustomDialog.etPhone");
            Editable text = textInputEditText2.getText();
            TextInputEditText textInputEditText3 = (TextInputEditText) viewInflate.findViewById(a.b.O);
            kotlin.jvm.internal.j.a((Object) textInputEditText3, "layoutCustomDialog.etPhone");
            Editable text2 = textInputEditText3.getText();
            if (text2 == null) {
                kotlin.jvm.internal.j.a();
            }
            Selection.setSelection(text, text2.length());
            TextInputEditText textInputEditText4 = (TextInputEditText) viewInflate.findViewById(a.b.O);
            TextInputEditText textInputEditText5 = (TextInputEditText) viewInflate.findViewById(a.b.O);
            kotlin.jvm.internal.j.a((Object) textInputEditText5, "layoutCustomDialog.etPhone");
            textInputEditText4.addTextChangedListener(new PhoneNumberTextWatcher(textInputEditText5));
        } else {
            TextInputEditText textInputEditText6 = (TextInputEditText) viewInflate.findViewById(a.b.O);
            kotlin.jvm.internal.j.a((Object) textInputEditText6, "layoutCustomDialog.etPhone");
            textInputEditText6.setHint("Alamat Email");
        }
        androidx.appcompat.app.c cVarB = aVar.b();
        kotlin.jvm.internal.j.a((Object) cVarB, "builder.create()");
        ((FontButton) viewInflate.findViewById(a.b.m)).setOnClickListener(new ae(viewInflate, i2, singleEditextDialogListener, cVarB));
        Window window = cVarB.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        cVarB.setCancelable(z2);
        cVarB.show();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class ae implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f16538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f16539b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SingleEditextDialogListener f16540c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.app.c f16541d;

        ae(View view, int i, SingleEditextDialogListener singleEditextDialogListener, androidx.appcompat.app.c cVar) {
            this.f16538a = view;
            this.f16539b = i;
            this.f16540c = singleEditextDialogListener;
            this.f16541d = cVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x007f  */
        @Override // android.view.View.OnClickListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void onClick(android.view.View r14) {
            /*
                r13 = this;
                android.view.View r14 = r13.f16538a
                int r0 = id.anteraja.maa.common.a.b.O
                android.view.View r14 = r14.findViewById(r0)
                com.google.android.material.textfield.TextInputEditText r14 = (com.google.android.material.textfield.TextInputEditText) r14
                java.lang.String r0 = "layoutCustomDialog.etPhone"
                kotlin.jvm.internal.j.a(r14, r0)
                android.text.Editable r14 = r14.getText()
                java.lang.String r0 = java.lang.String.valueOf(r14)
                int r14 = r13.f16539b
                r6 = 3
                if (r14 != r6) goto L87
                r3 = 0
                r4 = 4
                r5 = 0
                java.lang.String r1 = "+"
                java.lang.String r2 = ""
                java.lang.String r7 = kotlin.text.n.a(r0, r1, r2, r3, r4, r5)
                r10 = 0
                r11 = 4
                r12 = 0
                java.lang.String r8 = "-"
                java.lang.String r9 = ""
                java.lang.String r0 = kotlin.text.n.a(r7, r8, r9, r10, r11, r12)
                java.lang.String r1 = " "
                java.lang.String r2 = ""
                java.lang.String r7 = kotlin.text.n.a(r0, r1, r2, r3, r4, r5)
                java.lang.String r14 = "620"
                r0 = 0
                r1 = 2
                r2 = 0
                boolean r14 = kotlin.text.n.b(r7, r14, r0, r1, r2)
                java.lang.String r3 = "(this as java.lang.Strin…ing(startIndex, endIndex)"
                java.lang.String r4 = "null cannot be cast to non-null type java.lang.String"
                if (r14 == 0) goto L5e
                java.util.Objects.requireNonNull(r7, r4)
                java.lang.String r8 = r7.substring(r0, r6)
                kotlin.jvm.internal.j.b(r8, r3)
                r10 = 0
                r11 = 4
                r12 = 0
                java.lang.String r9 = "0"
                java.lang.String r14 = kotlin.text.n.a(r7, r8, r9, r10, r11, r12)
            L5c:
                r0 = r14
                goto L7b
            L5e:
                java.lang.String r14 = "62"
                boolean r14 = kotlin.text.n.b(r7, r14, r0, r1, r2)
                if (r14 == 0) goto L7a
                java.util.Objects.requireNonNull(r7, r4)
                java.lang.String r8 = r7.substring(r0, r1)
                kotlin.jvm.internal.j.b(r8, r3)
                r10 = 0
                r11 = 4
                r12 = 0
                java.lang.String r9 = "0"
                java.lang.String r14 = kotlin.text.n.a(r7, r8, r9, r10, r11, r12)
                goto L5c
            L7a:
                r0 = r7
            L7b:
                id.anteraja.maa.common.utils.v r14 = r13.f16540c
                if (r14 == 0) goto L82
                r14.a(r0)
            L82:
                androidx.appcompat.app.c r14 = r13.f16541d
                r14.dismiss()
            L87:
                int r14 = r13.f16539b
                if (r14 == r6) goto Lb0
                java.util.regex.Pattern r14 = android.util.Patterns.EMAIL_ADDRESS
                r1 = r0
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                java.util.regex.Matcher r14 = r14.matcher(r1)
                boolean r14 = r14.matches()
                if (r14 != 0) goto La4
                id.anteraja.maa.common.utils.y r14 = id.anteraja.maa.common.utils.UiHelper.f16652a
                android.view.View r0 = r13.f16538a
                java.lang.String r1 = "Invalid Email Address"
                r14.a(r0, r1)
                goto Lb0
            La4:
                id.anteraja.maa.common.utils.v r14 = r13.f16540c
                if (r14 == 0) goto Lab
                r14.a(r0)
            Lab:
                androidx.appcompat.app.c r14 = r13.f16541d
                r14.dismiss()
            Lb0:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.common.utils.m.ae.onClick(android.view.View):void");
        }
    }

    public static final void a(Activity activity, boolean z2, CustomSpinnerDialogListener customSpinnerDialogListener) {
        kotlin.jvm.internal.j.c(activity, "context");
        Activity activity2 = activity;
        View viewInflate = LayoutInflater.from(activity2).inflate(a.c.u, (ViewGroup) null);
        kotlin.jvm.internal.j.a((Object) viewInflate, "LayoutInflater.from(cont…tom_spinner_dialog, null)");
        c.a aVar = new c.a(activity2);
        aVar.b(viewInflate);
        androidx.appcompat.app.c cVarB = aVar.b();
        kotlin.jvm.internal.j.a((Object) cVarB, "builder.create()");
        MaaPackagingAdapter maaPackagingAdapter = new MaaPackagingAdapter(new ArrayList(), new r(customSpinnerDialogListener, cVarB));
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(a.b.au);
        recyclerView.setLayoutManager(new LinearLayoutManager(activity2, 1, false));
        recyclerView.setAdapter(maaPackagingAdapter);
        List<MaaPackaging> listA = MaaPackagingsRepository.f16687a.a().a().a();
        if (listA == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<id.anteraja.maa.db.service.model.MaaPackaging> /* = java.util.ArrayList<id.anteraja.maa.db.service.model.MaaPackaging> */");
        }
        ArrayList arrayList = (ArrayList) listA;
        arrayList.add(new MaaPackaging("-", "0", "-"));
        maaPackagingAdapter.a(arrayList);
        Window window = cVarB.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        cVarB.setCancelable(z2);
        cVarB.show();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/common/utils/DialogUtilKt$showCustomSpinnerDialog$listener$1", "Lid/anteraja/maa/common/utils/ui/MaaPackagingAdapter$ItemListListener;", "onClickedListener", BuildConfig.FLAVOR, "packaging", "Lid/anteraja/maa/db/service/model/MaaPackaging;", "common_release"}, k = 1, mv = {1, 1, 15})
    public static final class r implements MaaPackagingAdapter.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CustomSpinnerDialogListener f16595a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.app.c f16596b;

        r(CustomSpinnerDialogListener customSpinnerDialogListener, androidx.appcompat.app.c cVar) {
            this.f16595a = customSpinnerDialogListener;
            this.f16596b = cVar;
        }

        @Override // id.anteraja.maa.common.utils.ui.MaaPackagingAdapter.a
        public void a(MaaPackaging maaPackaging) {
            kotlin.jvm.internal.j.c(maaPackaging, "packaging");
            CustomSpinnerDialogListener customSpinnerDialogListener = this.f16595a;
            if (customSpinnerDialogListener != null) {
                customSpinnerDialogListener.a(maaPackaging);
            }
            this.f16596b.dismiss();
        }
    }

    public static final void a(Activity activity, boolean z2, String str, String str2, CustomReprintDialogListener customReprintDialogListener) {
        kotlin.jvm.internal.j.c(activity, "context");
        kotlin.jvm.internal.j.c(str, "titleText");
        kotlin.jvm.internal.j.c(str2, "buttonText");
        Activity activity2 = activity;
        View viewInflate = LayoutInflater.from(activity2).inflate(a.c.r, (ViewGroup) null);
        kotlin.jvm.internal.j.a((Object) viewInflate, "LayoutInflater.from(cont…tom_reprint_dialog, null)");
        c.a aVar = new c.a(activity2);
        aVar.b(viewInflate);
        AppCompatTextView appCompatTextView = (AppCompatTextView) viewInflate.findViewById(a.b.ap);
        kotlin.jvm.internal.j.a((Object) appCompatTextView, "layoutCustomDialog.labelTitleDialog");
        appCompatTextView.setText(str);
        FontButton fontButton = (FontButton) viewInflate.findViewById(a.b.m);
        kotlin.jvm.internal.j.a((Object) fontButton, "layoutCustomDialog.btnYes");
        fontButton.setText(str2);
        androidx.appcompat.app.c cVarB = aVar.b();
        kotlin.jvm.internal.j.a((Object) cVarB, "builder.create()");
        ((FontButton) viewInflate.findViewById(a.b.m)).setOnClickListener(new o(viewInflate, customReprintDialogListener, cVarB));
        Window window = cVarB.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        cVarB.setCancelable(z2);
        cVarB.show();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class o implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f16588a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CustomReprintDialogListener f16589b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.app.c f16590c;

        o(View view, CustomReprintDialogListener customReprintDialogListener, androidx.appcompat.app.c cVar) {
            this.f16588a = view;
            this.f16589b = customReprintDialogListener;
            this.f16590c = cVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CheckBox checkBox = (CheckBox) this.f16588a.findViewById(a.b.x);
            kotlin.jvm.internal.j.a((Object) checkBox, "layoutCustomDialog.cbAwb");
            if (!checkBox.isChecked()) {
                CheckBox checkBox2 = (CheckBox) this.f16588a.findViewById(a.b.B);
                kotlin.jvm.internal.j.a((Object) checkBox2, "layoutCustomDialog.cbResi");
                if (!checkBox2.isChecked()) {
                    UiHelper.f16652a.a(this.f16588a, "Anda belum memilih label");
                    return;
                }
            }
            CustomReprintDialogListener customReprintDialogListener = this.f16589b;
            if (customReprintDialogListener != null) {
                CheckBox checkBox3 = (CheckBox) this.f16588a.findViewById(a.b.x);
                kotlin.jvm.internal.j.a((Object) checkBox3, "layoutCustomDialog.cbAwb");
                boolean zIsChecked = checkBox3.isChecked();
                CheckBox checkBox4 = (CheckBox) this.f16588a.findViewById(a.b.B);
                kotlin.jvm.internal.j.a((Object) checkBox4, "layoutCustomDialog.cbResi");
                customReprintDialogListener.a(zIsChecked, checkBox4.isChecked());
            }
            this.f16590c.dismiss();
        }
    }

    public static final void a(Activity activity, boolean z2, CharSequence charSequence, CharSequence charSequence2, String str, String str2, boolean z3, CustomNoIconDialogListener customNoIconDialogListener) {
        kotlin.jvm.internal.j.c(activity, "context");
        kotlin.jvm.internal.j.c(charSequence, "titleText");
        kotlin.jvm.internal.j.c(charSequence2, "descText");
        kotlin.jvm.internal.j.c(str, "btnYesText");
        kotlin.jvm.internal.j.c(str2, "btnNoText");
        Activity activity2 = activity;
        View viewInflate = LayoutInflater.from(activity2).inflate(a.c.p, (ViewGroup) null);
        kotlin.jvm.internal.j.a((Object) viewInflate, "LayoutInflater.from(cont…tom_no_icon_dialog, null)");
        boolean zA = kotlin.jvm.internal.j.a((Object) charSequence, (Object) BuildConfig.FLAVOR);
        if (zA) {
            AppCompatTextView appCompatTextView = (AppCompatTextView) viewInflate.findViewById(a.b.ap);
            kotlin.jvm.internal.j.a((Object) appCompatTextView, "layoutCustomDialog.labelTitleDialog");
            appCompatTextView.setVisibility(8);
        } else if (!zA) {
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) viewInflate.findViewById(a.b.ap);
            kotlin.jvm.internal.j.a((Object) appCompatTextView2, "layoutCustomDialog.labelTitleDialog");
            appCompatTextView2.setVisibility(0);
        }
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) viewInflate.findViewById(a.b.ap);
        kotlin.jvm.internal.j.a((Object) appCompatTextView3, "layoutCustomDialog.labelTitleDialog");
        appCompatTextView3.setText(charSequence);
        AppCompatTextView appCompatTextView4 = (AppCompatTextView) viewInflate.findViewById(a.b.am);
        kotlin.jvm.internal.j.a((Object) appCompatTextView4, "layoutCustomDialog.labelMessageDialog");
        appCompatTextView4.setText(charSequence2);
        FontButton fontButton = (FontButton) viewInflate.findViewById(a.b.m);
        kotlin.jvm.internal.j.a((Object) fontButton, "layoutCustomDialog.btnYes");
        fontButton.setText(str);
        if (z2) {
            FontButton fontButton2 = (FontButton) viewInflate.findViewById(a.b.k);
            kotlin.jvm.internal.j.a((Object) fontButton2, "layoutCustomDialog.btnNo");
            fontButton2.setText(str2);
        } else if (!z2) {
            FontButton fontButton3 = (FontButton) viewInflate.findViewById(a.b.k);
            kotlin.jvm.internal.j.a((Object) fontButton3, "layoutCustomDialog.btnNo");
            fontButton3.setVisibility(8);
        }
        c.a aVar = new c.a(activity2);
        aVar.b(viewInflate);
        androidx.appcompat.app.c cVarB = aVar.b();
        kotlin.jvm.internal.j.a((Object) cVarB, "builder.create()");
        ((FontButton) viewInflate.findViewById(a.b.m)).setOnClickListener(new ViewOnClickListenerC0249m(customNoIconDialogListener, cVarB));
        ((FontButton) viewInflate.findViewById(a.b.k)).setOnClickListener(new n(customNoIconDialogListener, cVarB));
        Window window = cVarB.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        cVarB.setCancelable(z3);
        cVarB.show();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.common.utils.m$m, reason: collision with other inner class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class ViewOnClickListenerC0249m implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CustomNoIconDialogListener f16584a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.app.c f16585b;

        ViewOnClickListenerC0249m(CustomNoIconDialogListener customNoIconDialogListener, androidx.appcompat.app.c cVar) {
            this.f16584a = customNoIconDialogListener;
            this.f16585b = cVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CustomNoIconDialogListener customNoIconDialogListener = this.f16584a;
            if (customNoIconDialogListener != null) {
                customNoIconDialogListener.a(Button.YES);
            }
            this.f16585b.dismiss();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class n implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CustomNoIconDialogListener f16586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.app.c f16587b;

        n(CustomNoIconDialogListener customNoIconDialogListener, androidx.appcompat.app.c cVar) {
            this.f16586a = customNoIconDialogListener;
            this.f16587b = cVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CustomNoIconDialogListener customNoIconDialogListener = this.f16586a;
            if (customNoIconDialogListener != null) {
                customNoIconDialogListener.a(Button.NO);
            }
            this.f16587b.dismiss();
        }
    }

    public static final void a(Activity activity, boolean z2, Integer num, CharSequence charSequence, String str, String str2, boolean z3, CustomDialogListener customDialogListener) {
        kotlin.jvm.internal.j.c(activity, "context");
        kotlin.jvm.internal.j.c(charSequence, "titleText");
        kotlin.jvm.internal.j.c(str, "btnYesText");
        kotlin.jvm.internal.j.c(str2, "btnNoText");
        Activity activity2 = activity;
        View viewInflate = LayoutInflater.from(activity2).inflate(a.c.j, (ViewGroup) null);
        kotlin.jvm.internal.j.a((Object) viewInflate, "LayoutInflater.from(cont…ayout_error_dialog, null)");
        if (num == null) {
            AppCompatImageView appCompatImageView = (AppCompatImageView) viewInflate.findViewById(a.b.al);
            kotlin.jvm.internal.j.a((Object) appCompatImageView, "layoutCustomDialog.labelIcon");
            appCompatImageView.setVisibility(8);
        } else {
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) viewInflate.findViewById(a.b.al);
            kotlin.jvm.internal.j.a((Object) appCompatImageView2, "layoutCustomDialog.labelIcon");
            appCompatImageView2.setVisibility(0);
            ((AppCompatImageView) viewInflate.findViewById(a.b.al)).setImageResource(num.intValue());
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) viewInflate.findViewById(a.b.ap);
        kotlin.jvm.internal.j.a((Object) appCompatTextView, "layoutCustomDialog.labelTitleDialog");
        appCompatTextView.setText(charSequence);
        FontButton fontButton = (FontButton) viewInflate.findViewById(a.b.m);
        kotlin.jvm.internal.j.a((Object) fontButton, "layoutCustomDialog.btnYes");
        fontButton.setText(str);
        if (z2) {
            FontButton fontButton2 = (FontButton) viewInflate.findViewById(a.b.k);
            kotlin.jvm.internal.j.a((Object) fontButton2, "layoutCustomDialog.btnNo");
            fontButton2.setText(str2);
        } else if (!z2) {
            FontButton fontButton3 = (FontButton) viewInflate.findViewById(a.b.k);
            kotlin.jvm.internal.j.a((Object) fontButton3, "layoutCustomDialog.btnNo");
            fontButton3.setVisibility(8);
        }
        c.a aVar = new c.a(activity2);
        aVar.b(viewInflate);
        androidx.appcompat.app.c cVarB = aVar.b();
        kotlin.jvm.internal.j.a((Object) cVarB, "builder.create()");
        ((FontButton) viewInflate.findViewById(a.b.m)).setOnClickListener(new u(customDialogListener, cVarB));
        ((FontButton) viewInflate.findViewById(a.b.k)).setOnClickListener(new v(customDialogListener, cVarB));
        Window window = cVarB.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        cVarB.setCancelable(z3);
        cVarB.show();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class u implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CustomDialogListener f16601a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.app.c f16602b;

        u(CustomDialogListener customDialogListener, androidx.appcompat.app.c cVar) {
            this.f16601a = customDialogListener;
            this.f16602b = cVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CustomDialogListener customDialogListener = this.f16601a;
            if (customDialogListener != null) {
                customDialogListener.a(Button.YES);
            }
            this.f16602b.dismiss();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class v implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CustomDialogListener f16603a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.app.c f16604b;

        v(CustomDialogListener customDialogListener, androidx.appcompat.app.c cVar) {
            this.f16603a = customDialogListener;
            this.f16604b = cVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CustomDialogListener customDialogListener = this.f16603a;
            if (customDialogListener != null) {
                customDialogListener.a(Button.NO);
            }
            this.f16604b.dismiss();
        }
    }

    public static final void a(Activity activity, boolean z2, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, String str, String str2, boolean z3, CustomDialogScanListener customDialogScanListener) {
        kotlin.jvm.internal.j.c(activity, "context");
        kotlin.jvm.internal.j.c(charSequence, "titleText");
        kotlin.jvm.internal.j.c(charSequence2, "labelText");
        kotlin.jvm.internal.j.c(charSequence3, "infoText");
        Activity activity2 = activity;
        id.anteraja.maa.common.b.h hVarA = id.anteraja.maa.common.b.h.a(LayoutInflater.from(activity2));
        kotlin.jvm.internal.j.a((Object) hVarA, "LayoutVerticalBtnDialogB…utInflater.from(context))");
        TextView textView = hVarA.g;
        kotlin.jvm.internal.j.a((Object) textView, "binding.tvBtnYes");
        String str3 = str;
        textView.setText(str3);
        AppCompatTextView appCompatTextView = hVarA.e;
        kotlin.jvm.internal.j.a((Object) appCompatTextView, "binding.labelTitleDialog");
        appCompatTextView.setText(charSequence);
        AppCompatTextView appCompatTextView2 = hVarA.f16500c;
        kotlin.jvm.internal.j.a((Object) appCompatTextView2, "binding.labelMsg1");
        appCompatTextView2.setText(charSequence2);
        AppCompatTextView appCompatTextView3 = hVarA.f16501d;
        kotlin.jvm.internal.j.a((Object) appCompatTextView3, "binding.labelMsg2");
        appCompatTextView3.setText(charSequence3);
        TextView textView2 = hVarA.g;
        kotlin.jvm.internal.j.a((Object) textView2, "binding.tvBtnYes");
        textView2.setText(str3);
        FontButton fontButton = hVarA.f16498a;
        kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnNo");
        String str4 = str2;
        fontButton.setText(str4);
        if (z2) {
            FontButton fontButton2 = hVarA.f16498a;
            kotlin.jvm.internal.j.a((Object) fontButton2, "binding.btnNo");
            fontButton2.setText(str4);
        } else if (!z2) {
            FontButton fontButton3 = hVarA.f16498a;
            kotlin.jvm.internal.j.a((Object) fontButton3, "binding.btnNo");
            fontButton3.setVisibility(8);
        }
        c.a aVar = new c.a(activity2);
        aVar.b(hVarA.a());
        androidx.appcompat.app.c cVarB = aVar.b();
        kotlin.jvm.internal.j.a((Object) cVarB, "builder.create()");
        hVarA.f16499b.setOnClickListener(new s(customDialogScanListener, cVarB));
        hVarA.f16498a.setOnClickListener(new t(customDialogScanListener, cVarB));
        Window window = cVarB.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        cVarB.setCancelable(z3);
        cVarB.show();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class s implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CustomDialogScanListener f16597a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.app.c f16598b;

        s(CustomDialogScanListener customDialogScanListener, androidx.appcompat.app.c cVar) {
            this.f16597a = customDialogScanListener;
            this.f16598b = cVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CustomDialogScanListener customDialogScanListener = this.f16597a;
            if (customDialogScanListener != null) {
                customDialogScanListener.a(Button.YES);
            }
            this.f16598b.dismiss();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class t implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CustomDialogScanListener f16599a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.app.c f16600b;

        t(CustomDialogScanListener customDialogScanListener, androidx.appcompat.app.c cVar) {
            this.f16599a = customDialogScanListener;
            this.f16600b = cVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CustomDialogScanListener customDialogScanListener = this.f16599a;
            if (customDialogScanListener != null) {
                customDialogScanListener.a(Button.NO);
            }
            this.f16600b.dismiss();
        }
    }

    public static final void a(Activity activity, CharSequence charSequence, String str, String str2, String str3, boolean z2, String str4, String str5, CustomDialogContactListener customDialogContactListener) {
        kotlin.jvm.internal.j.c(activity, "context");
        kotlin.jvm.internal.j.c(charSequence, "titleText");
        kotlin.jvm.internal.j.c(str, "btnB1Label");
        kotlin.jvm.internal.j.c(str2, "btnB2Label");
        kotlin.jvm.internal.j.c(str3, "btnB3Label");
        kotlin.jvm.internal.j.c(str4, "phoneNumber");
        kotlin.jvm.internal.j.c(str5, "waybill");
        Activity activity2 = activity;
        id.anteraja.maa.common.b.c cVarA = id.anteraja.maa.common.b.c.a(LayoutInflater.from(activity2));
        kotlin.jvm.internal.j.a((Object) cVarA, "LayoutConfirmWhatsappDia…utInflater.from(context))");
        AppCompatTextView appCompatTextView = cVarA.f16483d;
        kotlin.jvm.internal.j.a((Object) appCompatTextView, "binding.labelTitleDialog");
        appCompatTextView.setText(charSequence);
        TextView textView = cVarA.f;
        kotlin.jvm.internal.j.a((Object) textView, "binding.tvB1");
        textView.setText(str);
        TextView textView2 = cVarA.g;
        kotlin.jvm.internal.j.a((Object) textView2, "binding.tvB2");
        textView2.setText(str2);
        FontButton fontButton = cVarA.f16482c;
        kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnB3");
        fontButton.setText(str3);
        c.a aVar = new c.a(activity2);
        aVar.b(cVarA.a());
        androidx.appcompat.app.c cVarB = aVar.b();
        kotlin.jvm.internal.j.a((Object) cVarB, "builder.create()");
        cVarA.f16480a.setOnClickListener(new b(customDialogContactListener, str4, str5, cVarB));
        cVarA.f16481b.setOnClickListener(new c(customDialogContactListener, str4, str5, cVarB));
        cVarA.f16482c.setOnClickListener(new d(customDialogContactListener, str4, str5, cVarB));
        Window window = cVarB.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        cVarB.setCancelable(z2);
        cVarB.show();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CustomDialogContactListener f16549a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f16550b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f16551c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.app.c f16552d;

        b(CustomDialogContactListener customDialogContactListener, String str, String str2, androidx.appcompat.app.c cVar) {
            this.f16549a = customDialogContactListener;
            this.f16550b = str;
            this.f16551c = str2;
            this.f16552d = cVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CustomDialogContactListener customDialogContactListener = this.f16549a;
            if (customDialogContactListener != null) {
                customDialogContactListener.a(Button.CALL, this.f16550b, this.f16551c);
            }
            this.f16552d.dismiss();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CustomDialogContactListener f16553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f16554b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f16555c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.app.c f16556d;

        c(CustomDialogContactListener customDialogContactListener, String str, String str2, androidx.appcompat.app.c cVar) {
            this.f16553a = customDialogContactListener;
            this.f16554b = str;
            this.f16555c = str2;
            this.f16556d = cVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CustomDialogContactListener customDialogContactListener = this.f16553a;
            if (customDialogContactListener != null) {
                customDialogContactListener.a(Button.WHATSAPP, this.f16554b, this.f16555c);
            }
            this.f16556d.dismiss();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CustomDialogContactListener f16557a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f16558b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f16559c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.app.c f16560d;

        d(CustomDialogContactListener customDialogContactListener, String str, String str2, androidx.appcompat.app.c cVar) {
            this.f16557a = customDialogContactListener;
            this.f16558b = str;
            this.f16559c = str2;
            this.f16560d = cVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CustomDialogContactListener customDialogContactListener = this.f16557a;
            if (customDialogContactListener != null) {
                customDialogContactListener.a(Button.NO, this.f16558b, this.f16559c);
            }
            this.f16560d.dismiss();
        }
    }

    public static final void a(Activity activity, boolean z2, CharSequence charSequence, String str, String str2, boolean z3, CustomDialogScanListener customDialogScanListener) {
        kotlin.jvm.internal.j.c(activity, "context");
        kotlin.jvm.internal.j.c(charSequence, "titleText");
        kotlin.jvm.internal.j.c(str, "btnYesText");
        kotlin.jvm.internal.j.c(str2, "btnNoText");
        Activity activity2 = activity;
        View viewInflate = LayoutInflater.from(activity2).inflate(a.c.t, (ViewGroup) null);
        kotlin.jvm.internal.j.a((Object) viewInflate, "LayoutInflater.from(cont…custom_scan_dialog, null)");
        AppCompatTextView appCompatTextView = (AppCompatTextView) viewInflate.findViewById(a.b.ap);
        kotlin.jvm.internal.j.a((Object) appCompatTextView, "layoutCustomDialog.labelTitleDialog");
        appCompatTextView.setText(charSequence);
        FontButton fontButton = (FontButton) viewInflate.findViewById(a.b.m);
        kotlin.jvm.internal.j.a((Object) fontButton, "layoutCustomDialog.btnYes");
        fontButton.setText(str);
        if (z2) {
            FontButton fontButton2 = (FontButton) viewInflate.findViewById(a.b.k);
            kotlin.jvm.internal.j.a((Object) fontButton2, "layoutCustomDialog.btnNo");
            fontButton2.setText(str2);
        } else if (!z2) {
            FontButton fontButton3 = (FontButton) viewInflate.findViewById(a.b.k);
            kotlin.jvm.internal.j.a((Object) fontButton3, "layoutCustomDialog.btnNo");
            fontButton3.setVisibility(8);
        }
        c.a aVar = new c.a(activity2);
        aVar.b(viewInflate);
        androidx.appcompat.app.c cVarB = aVar.b();
        kotlin.jvm.internal.j.a((Object) cVarB, "builder.create()");
        ((FontButton) viewInflate.findViewById(a.b.m)).setOnClickListener(new p(customDialogScanListener, cVarB));
        ((FontButton) viewInflate.findViewById(a.b.k)).setOnClickListener(new q(customDialogScanListener, cVarB));
        Window window = cVarB.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        cVarB.setCancelable(z3);
        cVarB.show();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class p implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CustomDialogScanListener f16591a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.app.c f16592b;

        p(CustomDialogScanListener customDialogScanListener, androidx.appcompat.app.c cVar) {
            this.f16591a = customDialogScanListener;
            this.f16592b = cVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CustomDialogScanListener customDialogScanListener = this.f16591a;
            if (customDialogScanListener != null) {
                customDialogScanListener.a(Button.YES);
            }
            this.f16592b.dismiss();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class q implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CustomDialogScanListener f16593a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.app.c f16594b;

        q(CustomDialogScanListener customDialogScanListener, androidx.appcompat.app.c cVar) {
            this.f16593a = customDialogScanListener;
            this.f16594b = cVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CustomDialogScanListener customDialogScanListener = this.f16593a;
            if (customDialogScanListener != null) {
                customDialogScanListener.a(Button.NO);
            }
            this.f16594b.dismiss();
        }
    }

    public static final void a(Activity activity, Integer num, CharSequence charSequence, boolean z2) {
        kotlin.jvm.internal.j.c(activity, "context");
        kotlin.jvm.internal.j.c(charSequence, "titleText");
        Activity activity2 = activity;
        View viewInflate = LayoutInflater.from(activity2).inflate(a.c.l, (ViewGroup) null);
        kotlin.jvm.internal.j.a((Object) viewInflate, "LayoutInflater.from(cont…custom_dialog_info, null)");
        if (num == null) {
            AppCompatImageView appCompatImageView = (AppCompatImageView) viewInflate.findViewById(a.b.al);
            kotlin.jvm.internal.j.a((Object) appCompatImageView, "layoutCustomDialog.labelIcon");
            appCompatImageView.setVisibility(8);
        } else {
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) viewInflate.findViewById(a.b.al);
            kotlin.jvm.internal.j.a((Object) appCompatImageView2, "layoutCustomDialog.labelIcon");
            appCompatImageView2.setVisibility(0);
            ((AppCompatImageView) viewInflate.findViewById(a.b.al)).setImageResource(num.intValue());
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) viewInflate.findViewById(a.b.ap);
        kotlin.jvm.internal.j.a((Object) appCompatTextView, "layoutCustomDialog.labelTitleDialog");
        appCompatTextView.setText(charSequence);
        c.a aVar = new c.a(activity2);
        aVar.b(viewInflate);
        androidx.appcompat.app.c cVarB = aVar.b();
        kotlin.jvm.internal.j.a((Object) cVarB, "builder.create()");
        Window window = cVarB.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        cVarB.setCancelable(z2);
        cVarB.show();
    }

    public static final void a(Activity activity, boolean z2, Integer num, String str, ArrayList<String> arrayList, String str2, String str3, boolean z3, CustomSubmissionDialogListener customSubmissionDialogListener) {
        kotlin.jvm.internal.j.c(activity, "context");
        kotlin.jvm.internal.j.c(arrayList, "listDetails");
        Activity activity2 = activity;
        View viewInflate = LayoutInflater.from(activity2).inflate(a.c.h, (ViewGroup) null);
        kotlin.jvm.internal.j.a((Object) viewInflate, "LayoutInflater.from(cont…_submission_dialog, null)");
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -847466697) {
                if (iHashCode != -798256624) {
                    if (iHashCode == -296599785 && str.equals("STORE_CLOSING")) {
                        FontTextView fontTextView = (FontTextView) viewInflate.findViewById(a.b.aT);
                        kotlin.jvm.internal.j.a((Object) fontTextView, "layoutCustomDialog.tvInfo1");
                        fontTextView.setText(StringUtils.f16651a.c(arrayList.get(0)));
                        FontTextView fontTextView2 = (FontTextView) viewInflate.findViewById(a.b.aU);
                        kotlin.jvm.internal.j.a((Object) fontTextView2, "layoutCustomDialog.tvInfo2");
                        fontTextView2.setText(arrayList.get(1));
                        FontTextView fontTextView3 = (FontTextView) viewInflate.findViewById(a.b.ah);
                        kotlin.jvm.internal.j.a((Object) fontTextView3, "layoutCustomDialog.label3");
                        fontTextView3.setText(CommonLib.f16471b.a().getString(a.d.e));
                        FontTextView fontTextView4 = (FontTextView) viewInflate.findViewById(a.b.aV);
                        kotlin.jvm.internal.j.a((Object) fontTextView4, "layoutCustomDialog.tvInfo3");
                        fontTextView4.setText(arrayList.get(2));
                        FontTextView fontTextView5 = (FontTextView) viewInflate.findViewById(a.b.ai);
                        kotlin.jvm.internal.j.a((Object) fontTextView5, "layoutCustomDialog.label4");
                        fontTextView5.setText("Alasan");
                        FontTextView fontTextView6 = (FontTextView) viewInflate.findViewById(a.b.aW);
                        kotlin.jvm.internal.j.a((Object) fontTextView6, "layoutCustomDialog.tvInfo4");
                        fontTextView6.setText(arrayList.get(3));
                        FontTextView fontTextView7 = (FontTextView) viewInflate.findViewById(a.b.aj);
                        kotlin.jvm.internal.j.a((Object) fontTextView7, "layoutCustomDialog.label5");
                        fontTextView7.setVisibility(8);
                        FontButton fontButton = (FontButton) viewInflate.findViewById(a.b.m);
                        kotlin.jvm.internal.j.a((Object) fontButton, "layoutCustomDialog.btnYes");
                        fontButton.setText(str2);
                        FontButton fontButton2 = (FontButton) viewInflate.findViewById(a.b.k);
                        kotlin.jvm.internal.j.a((Object) fontButton2, "layoutCustomDialog.btnNo");
                        fontButton2.setText(str3);
                    }
                } else if (str.equals("AWB_ROLL")) {
                    FontTextView fontTextView8 = (FontTextView) viewInflate.findViewById(a.b.aT);
                    kotlin.jvm.internal.j.a((Object) fontTextView8, "layoutCustomDialog.tvInfo1");
                    fontTextView8.setText(StringUtils.f16651a.c(arrayList.get(0)));
                    FontTextView fontTextView9 = (FontTextView) viewInflate.findViewById(a.b.aU);
                    kotlin.jvm.internal.j.a((Object) fontTextView9, "layoutCustomDialog.tvInfo2");
                    fontTextView9.setText(arrayList.get(1));
                    FontTextView fontTextView10 = (FontTextView) viewInflate.findViewById(a.b.aV);
                    kotlin.jvm.internal.j.a((Object) fontTextView10, "layoutCustomDialog.tvInfo3");
                    fontTextView10.setText(arrayList.get(2));
                    FontTextView fontTextView11 = (FontTextView) viewInflate.findViewById(a.b.aW);
                    kotlin.jvm.internal.j.a((Object) fontTextView11, "layoutCustomDialog.tvInfo4");
                    fontTextView11.setText(arrayList.get(3));
                    FontTextView fontTextView12 = (FontTextView) viewInflate.findViewById(a.b.aX);
                    kotlin.jvm.internal.j.a((Object) fontTextView12, "layoutCustomDialog.tvInfo5");
                    fontTextView12.setText(arrayList.get(4));
                    FontButton fontButton3 = (FontButton) viewInflate.findViewById(a.b.k);
                    kotlin.jvm.internal.j.a((Object) fontButton3, "layoutCustomDialog.btnNo");
                    fontButton3.setVisibility(8);
                    FontButton fontButton4 = (FontButton) viewInflate.findViewById(a.b.m);
                    kotlin.jvm.internal.j.a((Object) fontButton4, "layoutCustomDialog.btnYes");
                    fontButton4.setText(str3);
                }
            } else if (str.equals("CONTRACT_TERMINATION")) {
                FontTextView fontTextView13 = (FontTextView) viewInflate.findViewById(a.b.aT);
                kotlin.jvm.internal.j.a((Object) fontTextView13, "layoutCustomDialog.tvInfo1");
                fontTextView13.setText(StringUtils.f16651a.c(arrayList.get(0)));
                FontTextView fontTextView14 = (FontTextView) viewInflate.findViewById(a.b.aU);
                kotlin.jvm.internal.j.a((Object) fontTextView14, "layoutCustomDialog.tvInfo2");
                fontTextView14.setText(arrayList.get(1));
                FontTextView fontTextView15 = (FontTextView) viewInflate.findViewById(a.b.ah);
                kotlin.jvm.internal.j.a((Object) fontTextView15, "layoutCustomDialog.label3");
                fontTextView15.setText("Alasan");
                FontTextView fontTextView16 = (FontTextView) viewInflate.findViewById(a.b.aV);
                kotlin.jvm.internal.j.a((Object) fontTextView16, "layoutCustomDialog.tvInfo3");
                fontTextView16.setText(arrayList.get(2));
                FontTextView fontTextView17 = (FontTextView) viewInflate.findViewById(a.b.ai);
                kotlin.jvm.internal.j.a((Object) fontTextView17, "layoutCustomDialog.label4");
                fontTextView17.setVisibility(8);
                FontTextView fontTextView18 = (FontTextView) viewInflate.findViewById(a.b.aj);
                kotlin.jvm.internal.j.a((Object) fontTextView18, "layoutCustomDialog.label5");
                fontTextView18.setVisibility(8);
                FontButton fontButton5 = (FontButton) viewInflate.findViewById(a.b.m);
                kotlin.jvm.internal.j.a((Object) fontButton5, "layoutCustomDialog.btnYes");
                fontButton5.setText(str2);
                FontButton fontButton6 = (FontButton) viewInflate.findViewById(a.b.k);
                kotlin.jvm.internal.j.a((Object) fontButton6, "layoutCustomDialog.btnNo");
                fontButton6.setText(str3);
            }
        }
        c.a aVar = new c.a(activity2);
        aVar.b(viewInflate);
        androidx.appcompat.app.c cVarB = aVar.b();
        kotlin.jvm.internal.j.a((Object) cVarB, "builder.create()");
        ((FontButton) viewInflate.findViewById(a.b.m)).setOnClickListener(new af(customSubmissionDialogListener, cVarB));
        ((FontButton) viewInflate.findViewById(a.b.k)).setOnClickListener(new ag(customSubmissionDialogListener, cVarB));
        Window window = cVarB.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        cVarB.setCancelable(z3);
        cVarB.show();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class af implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CustomSubmissionDialogListener f16542a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.app.c f16543b;

        af(CustomSubmissionDialogListener customSubmissionDialogListener, androidx.appcompat.app.c cVar) {
            this.f16542a = customSubmissionDialogListener;
            this.f16543b = cVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CustomSubmissionDialogListener customSubmissionDialogListener = this.f16542a;
            if (customSubmissionDialogListener != null) {
                customSubmissionDialogListener.a(Button.YES);
            }
            this.f16543b.dismiss();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class ag implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CustomSubmissionDialogListener f16544a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.app.c f16545b;

        ag(CustomSubmissionDialogListener customSubmissionDialogListener, androidx.appcompat.app.c cVar) {
            this.f16544a = customSubmissionDialogListener;
            this.f16545b = cVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CustomSubmissionDialogListener customSubmissionDialogListener = this.f16544a;
            if (customSubmissionDialogListener != null) {
                customSubmissionDialogListener.a(Button.NO);
            }
            this.f16545b.dismiss();
        }
    }

    public static final void b(Activity activity, boolean z2, Integer num, CharSequence charSequence, String str, String str2, boolean z3, CustomDialogListener customDialogListener) {
        kotlin.jvm.internal.j.c(activity, "context");
        kotlin.jvm.internal.j.c(charSequence, "titleText");
        kotlin.jvm.internal.j.c(str, "btnYesText");
        kotlin.jvm.internal.j.c(str2, "btnNoText");
        Activity activity2 = activity;
        View viewInflate = LayoutInflater.from(activity2).inflate(a.c.k, (ViewGroup) null);
        kotlin.jvm.internal.j.a((Object) viewInflate, "LayoutInflater.from(cont…maa_custom_dialog2, null)");
        if (num == null) {
            AppCompatImageView appCompatImageView = (AppCompatImageView) viewInflate.findViewById(a.b.al);
            kotlin.jvm.internal.j.a((Object) appCompatImageView, "layoutCustomDialog.labelIcon");
            appCompatImageView.setVisibility(8);
        } else {
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) viewInflate.findViewById(a.b.al);
            kotlin.jvm.internal.j.a((Object) appCompatImageView2, "layoutCustomDialog.labelIcon");
            appCompatImageView2.setVisibility(0);
            ((AppCompatImageView) viewInflate.findViewById(a.b.al)).setImageResource(num.intValue());
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) viewInflate.findViewById(a.b.ap);
        kotlin.jvm.internal.j.a((Object) appCompatTextView, "layoutCustomDialog.labelTitleDialog");
        appCompatTextView.setText(charSequence);
        FontButton fontButton = (FontButton) viewInflate.findViewById(a.b.m);
        kotlin.jvm.internal.j.a((Object) fontButton, "layoutCustomDialog.btnYes");
        fontButton.setText(str);
        if (z2) {
            FontButton fontButton2 = (FontButton) viewInflate.findViewById(a.b.k);
            kotlin.jvm.internal.j.a((Object) fontButton2, "layoutCustomDialog.btnNo");
            fontButton2.setText(str2);
        } else if (!z2) {
            FontButton fontButton3 = (FontButton) viewInflate.findViewById(a.b.k);
            kotlin.jvm.internal.j.a((Object) fontButton3, "layoutCustomDialog.btnNo");
            fontButton3.setVisibility(8);
        }
        c.a aVar = new c.a(activity2);
        aVar.b(viewInflate);
        androidx.appcompat.app.c cVarB = aVar.b();
        kotlin.jvm.internal.j.a((Object) cVarB, "builder.create()");
        ((FontButton) viewInflate.findViewById(a.b.m)).setOnClickListener(new e(customDialogListener, cVarB));
        ((FontButton) viewInflate.findViewById(a.b.k)).setOnClickListener(new f(customDialogListener, cVarB));
        Window window = cVarB.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        cVarB.setCancelable(z3);
        cVarB.show();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CustomDialogListener f16561a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.app.c f16562b;

        e(CustomDialogListener customDialogListener, androidx.appcompat.app.c cVar) {
            this.f16561a = customDialogListener;
            this.f16562b = cVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CustomDialogListener customDialogListener = this.f16561a;
            if (customDialogListener != null) {
                customDialogListener.a(Button.YES);
            }
            this.f16562b.dismiss();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CustomDialogListener f16563a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.app.c f16564b;

        f(CustomDialogListener customDialogListener, androidx.appcompat.app.c cVar) {
            this.f16563a = customDialogListener;
            this.f16564b = cVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CustomDialogListener customDialogListener = this.f16563a;
            if (customDialogListener != null) {
                customDialogListener.a(Button.NO);
            }
            this.f16564b.dismiss();
        }
    }

    public static /* synthetic */ void a(Activity activity, ArrayList arrayList, boolean z2, String str, String str2, boolean z3, CashOpnameListener cashOpnameListener, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            arrayList = (ArrayList) null;
        }
        ArrayList arrayList2 = arrayList;
        if ((i2 & 8) != 0) {
            str = "Yes";
        }
        String str3 = str;
        if ((i2 & 16) != 0) {
            str2 = "No";
        }
        a(activity, (ArrayList<String>) arrayList2, z2, str3, str2, (i2 & 32) != 0 ? true : z3, cashOpnameListener);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void a(Activity activity, ArrayList<String> arrayList, boolean z2, String str, String str2, boolean z3, CashOpnameListener cashOpnameListener) {
        kotlin.jvm.internal.j.c(activity, "context");
        kotlin.jvm.internal.j.c(str, "btnYesText");
        kotlin.jvm.internal.j.c(str2, "btnNoText");
        Activity activity2 = activity;
        View viewInflate = LayoutInflater.from(activity2).inflate(a.c.f16459c, (ViewGroup) null);
        kotlin.jvm.internal.j.a((Object) viewInflate, "LayoutInflater.from(cont…cash_opname_dialog, null)");
        c.a aVar = new c.a(activity2);
        aVar.b(viewInflate);
        androidx.appcompat.app.c cVarB = aVar.b();
        kotlin.jvm.internal.j.a((Object) cVarB, "builder.create()");
        if (arrayList != null) {
            for (String str3 : arrayList) {
                switch (str3.hashCode()) {
                    case 48625:
                        if (str3.equals("100")) {
                            CheckBox checkBox = (CheckBox) viewInflate.findViewById(a.b.n);
                            kotlin.jvm.internal.j.a((Object) checkBox, "layoutCustomDialog.cb100");
                            checkBox.setChecked(true);
                        }
                        break;
                    case 49586:
                        if (str3.equals("200")) {
                            CheckBox checkBox2 = (CheckBox) viewInflate.findViewById(a.b.r);
                            kotlin.jvm.internal.j.a((Object) checkBox2, "layoutCustomDialog.cb200");
                            checkBox2.setChecked(true);
                        }
                        break;
                    case 52469:
                        if (str3.equals("500")) {
                            CheckBox checkBox3 = (CheckBox) viewInflate.findViewById(a.b.u);
                            kotlin.jvm.internal.j.a((Object) checkBox3, "layoutCustomDialog.cb500");
                            checkBox3.setChecked(true);
                        }
                        break;
                    case 46670579:
                        if (str3.equals("1.000")) {
                            CheckBox checkBox4 = (CheckBox) viewInflate.findViewById(a.b.q);
                            kotlin.jvm.internal.j.a((Object) checkBox4, "layoutCustomDialog.cb1k");
                            checkBox4.setChecked(true);
                        }
                        break;
                    case 47594100:
                        if (str3.equals("2.000")) {
                            CheckBox checkBox5 = (CheckBox) viewInflate.findViewById(a.b.t);
                            kotlin.jvm.internal.j.a((Object) checkBox5, "layoutCustomDialog.cb2k");
                            checkBox5.setChecked(true);
                        }
                        break;
                    case 50364663:
                        if (str3.equals("5.000")) {
                            CheckBox checkBox6 = (CheckBox) viewInflate.findViewById(a.b.w);
                            kotlin.jvm.internal.j.a((Object) checkBox6, "layoutCustomDialog.cb5k");
                            checkBox6.setChecked(true);
                        }
                        break;
                    case 1448575457:
                        if (str3.equals("10.000")) {
                            CheckBox checkBox7 = (CheckBox) viewInflate.findViewById(a.b.p);
                            kotlin.jvm.internal.j.a((Object) checkBox7, "layoutCustomDialog.cb10k");
                            checkBox7.setChecked(true);
                        }
                        break;
                    case 1477204608:
                        if (str3.equals("20.000")) {
                            CheckBox checkBox8 = (CheckBox) viewInflate.findViewById(a.b.s);
                            kotlin.jvm.internal.j.a((Object) checkBox8, "layoutCustomDialog.cb20k");
                            checkBox8.setChecked(true);
                        }
                        break;
                    case 1563092061:
                        if (str3.equals("50.000")) {
                            CheckBox checkBox9 = (CheckBox) viewInflate.findViewById(a.b.v);
                            kotlin.jvm.internal.j.a((Object) checkBox9, "layoutCustomDialog.cb50k");
                            checkBox9.setChecked(true);
                        }
                        break;
                    case 1957953715:
                        if (str3.equals("100.000")) {
                            CheckBox checkBox10 = (CheckBox) viewInflate.findViewById(a.b.o);
                            kotlin.jvm.internal.j.a((Object) checkBox10, "layoutCustomDialog.cb100k");
                            checkBox10.setChecked(true);
                        }
                        break;
                }
            }
        }
        ((FontButton) viewInflate.findViewById(a.b.m)).setOnClickListener(new a(kotlin.collections.j.d((CheckBox) viewInflate.findViewById(a.b.o), (CheckBox) viewInflate.findViewById(a.b.v), (CheckBox) viewInflate.findViewById(a.b.s), (CheckBox) viewInflate.findViewById(a.b.p), (CheckBox) viewInflate.findViewById(a.b.w), (CheckBox) viewInflate.findViewById(a.b.t), (CheckBox) viewInflate.findViewById(a.b.q), (CheckBox) viewInflate.findViewById(a.b.u), (CheckBox) viewInflate.findViewById(a.b.r), (CheckBox) viewInflate.findViewById(a.b.n)), new ArrayList(), kotlin.collections.j.d((FontTextView) viewInflate.findViewById(a.b.V), (FontTextView) viewInflate.findViewById(a.b.ac), (FontTextView) viewInflate.findViewById(a.b.Z), (FontTextView) viewInflate.findViewById(a.b.W), (FontTextView) viewInflate.findViewById(a.b.ad), (FontTextView) viewInflate.findViewById(a.b.aa), (FontTextView) viewInflate.findViewById(a.b.X), (FontTextView) viewInflate.findViewById(a.b.ab), (FontTextView) viewInflate.findViewById(a.b.Y), (FontTextView) viewInflate.findViewById(a.b.U)), cashOpnameListener, cVarB));
        Window window = cVarB.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        cVarB.setCancelable(z3);
        cVarB.show();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f16524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f16525b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ArrayList f16526c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CashOpnameListener f16527d;
        final /* synthetic */ androidx.appcompat.app.c e;

        a(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, CashOpnameListener cashOpnameListener, androidx.appcompat.app.c cVar) {
            this.f16524a = arrayList;
            this.f16525b = arrayList2;
            this.f16526c = arrayList3;
            this.f16527d = cashOpnameListener;
            this.e = cVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int i = 0;
            for (Object obj : this.f16524a) {
                int i2 = i + 1;
                if (i < 0) {
                    kotlin.collections.j.b();
                }
                CheckBox checkBox = (CheckBox) obj;
                kotlin.jvm.internal.j.a((Object) checkBox, "checkBox");
                if (checkBox.isChecked()) {
                    ArrayList arrayList = this.f16525b;
                    Object obj2 = this.f16526c.get(i);
                    kotlin.jvm.internal.j.a(obj2, "ftList.get(index)");
                    arrayList.add(((FontTextView) obj2).getText().toString());
                }
                i = i2;
            }
            CashOpnameListener cashOpnameListener = this.f16527d;
            if (cashOpnameListener != null) {
                cashOpnameListener.a(this.f16525b);
            }
            this.e.dismiss();
        }
    }

    public static final void c(Activity activity, boolean z2, Integer num, CharSequence charSequence, String str, String str2, boolean z3, CustomDialogListener customDialogListener) {
        kotlin.jvm.internal.j.c(activity, "context");
        kotlin.jvm.internal.j.c(charSequence, "titleText");
        kotlin.jvm.internal.j.c(str, "btnYesText");
        kotlin.jvm.internal.j.c(str2, "btnNoText");
        Activity activity2 = activity;
        View viewInflate = LayoutInflater.from(activity2).inflate(a.c.k, (ViewGroup) null);
        kotlin.jvm.internal.j.a((Object) viewInflate, "LayoutInflater.from(cont…maa_custom_dialog2, null)");
        if (num == null) {
            AppCompatImageView appCompatImageView = (AppCompatImageView) viewInflate.findViewById(a.b.al);
            kotlin.jvm.internal.j.a((Object) appCompatImageView, "layoutCustomDialog.labelIcon");
            appCompatImageView.setVisibility(8);
        } else {
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) viewInflate.findViewById(a.b.al);
            kotlin.jvm.internal.j.a((Object) appCompatImageView2, "layoutCustomDialog.labelIcon");
            appCompatImageView2.setVisibility(0);
            ((AppCompatImageView) viewInflate.findViewById(a.b.al)).setImageResource(num.intValue());
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) viewInflate.findViewById(a.b.ap);
        kotlin.jvm.internal.j.a((Object) appCompatTextView, "layoutCustomDialog.labelTitleDialog");
        appCompatTextView.setText(charSequence);
        FontButton fontButton = (FontButton) viewInflate.findViewById(a.b.m);
        kotlin.jvm.internal.j.a((Object) fontButton, "layoutCustomDialog.btnYes");
        fontButton.setText(str);
        if (z2) {
            FontButton fontButton2 = (FontButton) viewInflate.findViewById(a.b.k);
            kotlin.jvm.internal.j.a((Object) fontButton2, "layoutCustomDialog.btnNo");
            fontButton2.setText(str2);
        } else if (!z2) {
            FontButton fontButton3 = (FontButton) viewInflate.findViewById(a.b.k);
            kotlin.jvm.internal.j.a((Object) fontButton3, "layoutCustomDialog.btnNo");
            fontButton3.setVisibility(8);
        }
        c.a aVar = new c.a(activity2);
        aVar.b(viewInflate);
        androidx.appcompat.app.c cVarB = aVar.b();
        kotlin.jvm.internal.j.a((Object) cVarB, "builder.create()");
        ((FontButton) viewInflate.findViewById(a.b.m)).setOnClickListener(new g(customDialogListener, cVarB));
        ((FontButton) viewInflate.findViewById(a.b.k)).setOnClickListener(new h(customDialogListener, cVarB));
        Window window = cVarB.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        cVarB.setCancelable(z3);
        cVarB.show();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CustomDialogListener f16565a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.app.c f16566b;

        g(CustomDialogListener customDialogListener, androidx.appcompat.app.c cVar) {
            this.f16565a = customDialogListener;
            this.f16566b = cVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CustomDialogListener customDialogListener = this.f16565a;
            if (customDialogListener != null) {
                customDialogListener.a(Button.YES);
            }
            this.f16566b.dismiss();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class h implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CustomDialogListener f16567a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.app.c f16568b;

        h(CustomDialogListener customDialogListener, androidx.appcompat.app.c cVar) {
            this.f16567a = customDialogListener;
            this.f16568b = cVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CustomDialogListener customDialogListener = this.f16567a;
            if (customDialogListener != null) {
                customDialogListener.a(Button.NO);
            }
            this.f16568b.dismiss();
        }
    }
}
