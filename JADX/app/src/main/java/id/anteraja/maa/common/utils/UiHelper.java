package id.anteraja.maa.common.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.c;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.androidadvance.topsnackbar.TSnackbar;
import com.androidadvance.topsnackbar.b;
import com.google.android.material.snackbar.Snackbar;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.common.a;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.maa.db.service.model.District;
import id.anteraja.maa.db.service.repository.MaaDistrictRepository;
import java.io.File;
import kotlin.Metadata;
import kotlin.TypeCastException;

/* JADX INFO: renamed from: id.anteraja.maa.common.utils.y, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J'\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u001e\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u001e\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u0013J\u000e\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u001e\u0010 \u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010!\u001a\u00020\bJ\u001e\u0010\"\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010!\u001a\u00020\bJ\u001e\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020%2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u0013J\u0016\u0010'\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u0013J\u0016\u0010(\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u0013J\u0016\u0010)\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u0013J\u0016\u0010*\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u0013¨\u0006+"}, d2 = {"Lid/anteraja/maa/common/utils/UiHelper;", BuildConfig.FLAVOR, "()V", "customProgressDialog", "Landroidx/appcompat/app/AlertDialog;", "activity", "Landroid/app/Activity;", "titleText", BuildConfig.FLAVOR, "drawableIcon", BuildConfig.FLAVOR, "(Landroid/app/Activity;Ljava/lang/CharSequence;Ljava/lang/Integer;)Landroidx/appcompat/app/AlertDialog;", "customShowMsgError", BuildConfig.FLAVOR, "context", "Landroid/content/Context;", "view", "Landroid/view/View;", "msg", BuildConfig.FLAVOR, "customShowMsgInfo", "customShowMsgSuccess", "deleteCache", "deleteDir", BuildConfig.FLAVOR, "dir", "Ljava/io/File;", "getDistrict", "Lid/anteraja/maa/db/service/model/MaaDistrict;", "districtCode", "hideKeyboard", "progressDialog", "progressDialogPayment", "descText", "retrySearchProgressDialog", "showCustomToast", "layoutInflater", "Landroid/view/LayoutInflater;", "message", "showMessage", "showMessageRsa", "showMsgLong", "toast", "common_release"}, k = 1, mv = {1, 1, 15})
public final class UiHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final UiHelper f16652a = new UiHelper();

    /* JADX INFO: renamed from: id.anteraja.maa.common.utils.y$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f16654a = new b();

        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.common.utils.y$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f16656a = new d();

        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }

    private UiHelper() {
    }

    public final void a(Activity activity) {
        kotlin.jvm.internal.j.c(activity, "activity");
        Object systemService = activity.getSystemService("input_method");
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        }
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        View currentFocus = activity.getCurrentFocus();
        if (currentFocus == null) {
            currentFocus = new View(activity);
        }
        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
    }

    public final void a(View view, String str) {
        kotlin.jvm.internal.j.c(view, "view");
        kotlin.jvm.internal.j.c(str, "message");
        TSnackbar tSnackbarA = TSnackbar.a(view, str, 0);
        kotlin.jvm.internal.j.a((Object) tSnackbarA, "TSnackbar.make(view, mes…e, TSnackbar.LENGTH_LONG)");
        View viewA = tSnackbarA.a();
        kotlin.jvm.internal.j.a((Object) viewA, "snackBar.view");
        viewA.setBackgroundResource(a.C0247a.f16450a);
        View viewFindViewById = viewA.findViewById(b.C0089b.f3691b);
        if (viewFindViewById == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
        }
        ((TextView) viewFindViewById).setTextColor(-1);
        tSnackbarA.b();
    }

    public final void a(Context context, View view, String str) {
        kotlin.jvm.internal.j.c(context, "context");
        kotlin.jvm.internal.j.c(view, "view");
        kotlin.jvm.internal.j.c(str, "msg");
        Snackbar snackbarA = Snackbar.a(view, BuildConfig.FLAVOR, 0).a(BuildConfig.FLAVOR, d.f16656a);
        kotlin.jvm.internal.j.a((Object) snackbarA, "Snackbar.make(view, \"\", ….setAction(\"\"){\n        }");
        View viewInflate = LayoutInflater.from(context).inflate(a.c.g, (ViewGroup) null);
        kotlin.jvm.internal.j.a((Object) viewInflate, "LayoutInflater.from(cont…stom_toast_success, null)");
        snackbarA.d().setBackgroundColor(0);
        View viewD = snackbarA.d();
        if (viewD == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.google.android.material.snackbar.Snackbar.SnackbarLayout");
        }
        Snackbar.SnackbarLayout snackbarLayout = (Snackbar.SnackbarLayout) viewD;
        snackbarLayout.setPadding(0, 0, 0, 0);
        View viewFindViewById = viewInflate.findViewById(a.b.j);
        kotlin.jvm.internal.j.a((Object) viewFindViewById, "customSnackView.findViewById(R.id.btnExit)");
        ((AppCompatImageView) viewFindViewById).setOnClickListener(new c(snackbarA));
        View viewFindViewById2 = viewInflate.findViewById(a.b.aY);
        if (viewFindViewById2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
        }
        ((TextView) viewFindViewById2).setText(str);
        snackbarLayout.addView(viewInflate, 0);
        snackbarA.e();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.common.utils.y$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Snackbar f16655a;

        c(Snackbar snackbar) {
            this.f16655a = snackbar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f16655a.f();
        }
    }

    public final void b(Context context, View view, String str) {
        kotlin.jvm.internal.j.c(context, "context");
        kotlin.jvm.internal.j.c(view, "view");
        kotlin.jvm.internal.j.c(str, "msg");
        Snackbar snackbarA = Snackbar.a(view, BuildConfig.FLAVOR, 0).a(BuildConfig.FLAVOR, b.f16654a);
        kotlin.jvm.internal.j.a((Object) snackbarA, "Snackbar.make(view, \"\", …setAction(\"\"){\n\n        }");
        View viewInflate = LayoutInflater.from(context).inflate(a.c.f, (ViewGroup) null);
        kotlin.jvm.internal.j.a((Object) viewInflate, "LayoutInflater.from(cont…custom_toast_error, null)");
        snackbarA.d().setBackgroundColor(0);
        View viewD = snackbarA.d();
        if (viewD == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.google.android.material.snackbar.Snackbar.SnackbarLayout");
        }
        Snackbar.SnackbarLayout snackbarLayout = (Snackbar.SnackbarLayout) viewD;
        snackbarLayout.setPadding(0, 0, 0, 0);
        View viewFindViewById = viewInflate.findViewById(a.b.j);
        kotlin.jvm.internal.j.a((Object) viewFindViewById, "customSnackView.findViewById(R.id.btnExit)");
        ((AppCompatImageView) viewFindViewById).setOnClickListener(new a(snackbarA));
        View viewFindViewById2 = viewInflate.findViewById(a.b.aY);
        if (viewFindViewById2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
        }
        TextView textView = (TextView) viewFindViewById2;
        textView.setMaxLines(3);
        textView.setText(str);
        snackbarLayout.addView(viewInflate, 0);
        snackbarA.e();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.common.utils.y$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Snackbar f16653a;

        a(Snackbar snackbar) {
            this.f16653a = snackbar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f16653a.f();
        }
    }

    public final void b(View view, String str) {
        kotlin.jvm.internal.j.c(view, "view");
        kotlin.jvm.internal.j.c(str, "message");
        TSnackbar tSnackbarA = TSnackbar.a(view, str, 0);
        kotlin.jvm.internal.j.a((Object) tSnackbarA, "TSnackbar.make(view, mes…e, TSnackbar.LENGTH_LONG)");
        View viewA = tSnackbarA.a();
        kotlin.jvm.internal.j.a((Object) viewA, "snackBar.view");
        ViewGroup.LayoutParams layoutParams = viewA.getLayoutParams();
        if (layoutParams == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 13;
        ViewGroup.LayoutParams layoutParams2 = viewA.getLayoutParams();
        if (layoutParams2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = 5;
        ViewGroup.LayoutParams layoutParams3 = viewA.getLayoutParams();
        if (layoutParams3 == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = 5;
        viewA.setBackgroundResource(a.C0247a.f16451b);
        View viewFindViewById = viewA.findViewById(b.C0089b.f3691b);
        if (viewFindViewById == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
        }
        ((TextView) viewFindViewById).setTextColor(-1);
        tSnackbarA.b();
    }

    public final void a(Context context, String str) {
        kotlin.jvm.internal.j.c(context, "context");
        kotlin.jvm.internal.j.c(str, "message");
        Toast.makeText(context, str, 0).show();
    }

    public final void a(LayoutInflater layoutInflater, Context context, String str) {
        kotlin.jvm.internal.j.c(layoutInflater, "layoutInflater");
        kotlin.jvm.internal.j.c(context, "context");
        kotlin.jvm.internal.j.c(str, "message");
        View viewInflate = layoutInflater.inflate(a.c.e, (ViewGroup) null);
        Toast toast = new Toast(context);
        kotlin.jvm.internal.j.a((Object) viewInflate, "customToastLayout");
        ((AppCompatImageView) viewInflate.findViewById(a.b.j)).setOnClickListener(new e(toast));
        toast.setView(viewInflate);
        View view = toast.getView();
        kotlin.jvm.internal.j.a((Object) view, "customToast.view");
        FontTextView fontTextView = (FontTextView) view.findViewById(a.b.aY);
        kotlin.jvm.internal.j.a((Object) fontTextView, "customToast.view.tvMessage");
        fontTextView.setText(str);
        View view2 = toast.getView();
        kotlin.jvm.internal.j.a((Object) view2, "customToast.view");
        ((AppCompatImageView) view2.findViewById(a.b.j)).setOnClickListener(new f(toast));
        toast.setGravity(80, 0, 0);
        toast.setMargin(0.0f, 0.05f);
        toast.setDuration(0);
        toast.show();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.common.utils.y$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Toast f16657a;

        e(Toast toast) {
            this.f16657a = toast;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f16657a.cancel();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.common.utils.y$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Toast f16658a;

        f(Toast toast) {
            this.f16658a = toast;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f16658a.cancel();
        }
    }

    public final androidx.appcompat.app.c b(Activity activity) {
        kotlin.jvm.internal.j.c(activity, "activity");
        c.a aVar = new c.a(activity);
        aVar.a(false);
        aVar.a(a.c.x);
        androidx.appcompat.app.c cVarB = aVar.b();
        kotlin.jvm.internal.j.a((Object) cVarB, "builder.create()");
        Window window = cVarB.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        return cVarB;
    }

    public final androidx.appcompat.app.c a(Activity activity, CharSequence charSequence, CharSequence charSequence2) {
        kotlin.jvm.internal.j.c(activity, "activity");
        kotlin.jvm.internal.j.c(charSequence, "titleText");
        kotlin.jvm.internal.j.c(charSequence2, "descText");
        Activity activity2 = activity;
        View viewInflate = LayoutInflater.from(activity2).inflate(a.c.s, (ViewGroup) null);
        kotlin.jvm.internal.j.a((Object) viewInflate, "LayoutInflater.from(acti…ch_progress_dialog, null)");
        AppCompatTextView appCompatTextView = (AppCompatTextView) viewInflate.findViewById(a.b.ap);
        kotlin.jvm.internal.j.a((Object) appCompatTextView, "layoutCustomDialog.labelTitleDialog");
        appCompatTextView.setText(charSequence);
        FontTextView fontTextView = (FontTextView) viewInflate.findViewById(a.b.ak);
        kotlin.jvm.internal.j.a((Object) fontTextView, "layoutCustomDialog.labelDescDialog");
        fontTextView.setText(charSequence2);
        c.a aVar = new c.a(activity2);
        aVar.b(viewInflate);
        aVar.a(false);
        androidx.appcompat.app.c cVarB = aVar.b();
        kotlin.jvm.internal.j.a((Object) cVarB, "builder.create()");
        Window window = cVarB.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        return cVarB;
    }

    public final androidx.appcompat.app.c b(Activity activity, CharSequence charSequence, CharSequence charSequence2) {
        kotlin.jvm.internal.j.c(activity, "activity");
        kotlin.jvm.internal.j.c(charSequence, "titleText");
        kotlin.jvm.internal.j.c(charSequence2, "descText");
        Activity activity2 = activity;
        View viewInflate = LayoutInflater.from(activity2).inflate(a.c.q, (ViewGroup) null);
        kotlin.jvm.internal.j.a((Object) viewInflate, "LayoutInflater.from(acti…om_progress_dialog, null)");
        AppCompatTextView appCompatTextView = (AppCompatTextView) viewInflate.findViewById(a.b.ap);
        kotlin.jvm.internal.j.a((Object) appCompatTextView, "layoutCustomDialog.labelTitleDialog");
        appCompatTextView.setText(charSequence);
        FontTextView fontTextView = (FontTextView) viewInflate.findViewById(a.b.ak);
        kotlin.jvm.internal.j.a((Object) fontTextView, "layoutCustomDialog.labelDescDialog");
        fontTextView.setText(charSequence2);
        c.a aVar = new c.a(activity2);
        aVar.b(viewInflate);
        aVar.a(false);
        androidx.appcompat.app.c cVarB = aVar.b();
        kotlin.jvm.internal.j.a((Object) cVarB, "builder.create()");
        Window window = cVarB.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        return cVarB;
    }

    public final androidx.appcompat.app.c a(Activity activity, CharSequence charSequence, Integer num) {
        kotlin.jvm.internal.j.c(activity, "activity");
        kotlin.jvm.internal.j.c(charSequence, "titleText");
        Activity activity2 = activity;
        View viewInflate = LayoutInflater.from(activity2).inflate(a.c.o, (ViewGroup) null);
        kotlin.jvm.internal.j.a((Object) viewInflate, "LayoutInflater.from(acti…on_progress_dialog, null)");
        if (num != null) {
            ((AppCompatImageView) viewInflate.findViewById(a.b.al)).setImageResource(num.intValue());
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) viewInflate.findViewById(a.b.ap);
        kotlin.jvm.internal.j.a((Object) appCompatTextView, "layoutCustomDialog.labelTitleDialog");
        appCompatTextView.setText(charSequence);
        c.a aVar = new c.a(activity2);
        aVar.b(viewInflate);
        aVar.a(false);
        androidx.appcompat.app.c cVarB = aVar.b();
        kotlin.jvm.internal.j.a((Object) cVarB, "builder.create()");
        Window window = cVarB.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        return cVarB;
    }

    public final void a(Context context) {
        kotlin.jvm.internal.j.c(context, "context");
        try {
            File cacheDir = context.getCacheDir();
            kotlin.jvm.internal.j.a((Object) cacheDir, "cache");
            File file = new File(cacheDir.getParent());
            if (file.exists()) {
                for (String str : file.list()) {
                    if (!kotlin.jvm.internal.j.a((Object) str, (Object) "lib")) {
                        a(new File(file, str));
                        d.a.a.a("TAG").b("File /data/data/APP_PACKAGE/" + str + " DELETED", new Object[0]);
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            d.a.a.a(">>>e>>>").c(e2.toString(), new Object[0]);
        }
    }

    private final boolean a(File file) {
        if (file != null && file.isDirectory()) {
            String[] list = file.list();
            kotlin.jvm.internal.j.a((Object) list, "children");
            for (String str : list) {
                if (!a(new File(file, str))) {
                    return false;
                }
            }
            return file.delete();
        }
        if (file == null || !file.isFile()) {
            return false;
        }
        return file.delete();
    }

    public final District a(String str) {
        kotlin.jvm.internal.j.c(str, "districtCode");
        return MaaDistrictRepository.f16679a.a(CommonLib.f16471b.a()).b(str).a();
    }
}
