package id.anteraja.maa.view.ui;

import android.app.Dialog;
import android.app.DownloadManager;
import android.database.Cursor;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.URLUtil;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.b.ad;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.t;
import kotlin.reflect.KProperty;
import kotlin.v;

/* JADX INFO: renamed from: id.anteraja.maa.view.ui.k, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 82\u00020\u0001:\u00018B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020 H\u0002J\u0006\u0010\"\u001a\u00020\u0014J\u0012\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J$\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\b\u0010-\u001a\u00020 H\u0016J\b\u0010.\u001a\u00020 H\u0016J\u001a\u0010/\u001a\u00020 2\u0006\u00100\u001a\u00020(2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\b\u00101\u001a\u00020 H\u0002J\b\u00102\u001a\u00020 H\u0002J&\u00103\u001a\u00020 2\u0006\u00104\u001a\u00020\u001e2\u0006\u00105\u001a\u00020\u001e2\u0006\u00106\u001a\u0002072\u0006\u0010\u0013\u001a\u00020\u0014R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lid/anteraja/maa/view/ui/UpdateProgressDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "()V", "UPDATE_DOWNLOAD_PROGRESS", BuildConfig.FLAVOR, "getUPDATE_DOWNLOAD_PROGRESS", "()I", "binding", "Lid/anteraja/maa/databinding/FragmentUpdateProgressDialogBinding;", "getBinding", "()Lid/anteraja/maa/databinding/FragmentUpdateProgressDialogBinding;", "binding$delegate", "Lkotlin/Lazy;", "downloadId", BuildConfig.FLAVOR, "getDownloadId", "()J", "setDownloadId", "(J)V", "downloadManager", "Landroid/app/DownloadManager;", "getDownloadManager", "()Landroid/app/DownloadManager;", "setDownloadManager", "(Landroid/app/DownloadManager;)V", "executor", "Ljava/util/concurrent/ExecutorService;", "mainHandler", "Landroid/os/Handler;", "updateUrl", BuildConfig.FLAVOR, "checkPermission", BuildConfig.FLAVOR, "checkStoragePermission", "enqueueDownload", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroy", "onStart", "onViewCreated", "view", "requestPermission", "requestStoragePermission", "showInstallOption", "publicDest", "destination", "uri", "Landroid/net/Uri;", "Companion", "app_release"}, k = 1, mv = {1, 1, 15})
public final class UpdateProgressDialogFragment extends androidx.fragment.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f17051a = {t.a(new r(t.b(UpdateProgressDialogFragment.class), "binding", "getBinding()Lid/anteraja/maa/databinding/FragmentUpdateProgressDialogBinding;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f17052b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f17053c = kotlin.i.a(new b());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f17054d;
    private DownloadManager e;
    private long f;
    private final ExecutorService g;
    private final int h;
    private final Handler i;
    private HashMap j;

    /* JADX INFO: Access modifiers changed from: private */
    public final ad j() {
        Lazy lazy = this.f17053c;
        KProperty kProperty = f17051a[0];
        return (ad) lazy.b();
    }

    public void i() {
        HashMap map = this.j;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        i();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.k$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class e extends Lambda implements Function1<View, v> {
        e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ v a(View view) {
            a2(view);
            return v.f17480a;
        }

        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
        public final void a2(View view) {
            kotlin.jvm.internal.j.c(view, "it");
            id.anteraja.maa.utils.a.a(UpdateProgressDialogFragment.this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 0);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.k$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/databinding/FragmentUpdateProgressDialogBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class b extends Lambda implements Function0<ad> {
        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ad a() {
            return ad.a(UpdateProgressDialogFragment.this.getLayoutInflater());
        }
    }

    public UpdateProgressDialogFragment() {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(1);
        kotlin.jvm.internal.j.a((Object) executorServiceNewFixedThreadPool, "Executors.newFixedThreadPool(1)");
        this.g = executorServiceNewFixedThreadPool;
        this.h = 1;
        this.i = new Handler(Looper.getMainLooper(), new d());
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getH() {
        return this.h;
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.k$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/view/ui/UpdateProgressDialogFragment$mainHandler$1", "Landroid/os/Handler$Callback;", "handleMessage", BuildConfig.FLAVOR, "msg", "Landroid/os/Message;", "app_release"}, k = 1, mv = {1, 1, 15})
    public static final class d implements Handler.Callback {
        d() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message msg) {
            String strValueOf;
            String strValueOf2;
            kotlin.jvm.internal.j.c(msg, "msg");
            if (msg.what != UpdateProgressDialogFragment.this.getH()) {
                return true;
            }
            Object obj = msg.obj;
            if (obj != null) {
                DownloadProgress downloadProgress = (DownloadProgress) obj;
                UpdateProgressDialogFragment.this.j().f16407b.setProgress(downloadProgress.getF16959a());
                UpdateProgressDialogFragment.this.j().f16409d.setText(String.valueOf(downloadProgress.getF16959a()) + "%");
                long j = (long) 1048576;
                if (downloadProgress.getF16961c() >= j) {
                    strValueOf = String.valueOf((int) (downloadProgress.getF16961c() / j)) + " MB";
                } else {
                    long j2 = 1024;
                    if (downloadProgress.getF16961c() >= j2) {
                        strValueOf = String.valueOf((int) (downloadProgress.getF16961c() / j2)) + " KB";
                    } else {
                        strValueOf = String.valueOf(downloadProgress.getF16961c());
                    }
                }
                if (downloadProgress.getF16960b() >= j) {
                    strValueOf2 = String.valueOf((int) (downloadProgress.getF16960b() / j)) + " MB";
                } else {
                    long j3 = 1024;
                    if (downloadProgress.getF16960b() >= j3) {
                        strValueOf2 = String.valueOf((int) (downloadProgress.getF16960b() / j3)) + " KB";
                    } else {
                        strValueOf2 = String.valueOf(downloadProgress.getF16960b());
                    }
                }
                UpdateProgressDialogFragment.this.j().e.setText(strValueOf + " of " + strValueOf2);
                return true;
            }
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.view.ui.DownloadProgress");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.k$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lid/anteraja/maa/view/ui/UpdateProgressDialogFragment$Companion;", BuildConfig.FLAVOR, "()V", "APP_INSTALL_PATH", BuildConfig.FLAVOR, "FILE_BASE_PATH", "MIME_TYPE", "PERMISSION_REQUEST_STORAGE", BuildConfig.FLAVOR, "app_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // androidx.fragment.app.d
    public Dialog a(Bundle bundle) {
        Dialog dialogA = super.a(bundle);
        kotlin.jvm.internal.j.a((Object) dialogA, "super.onCreateDialog(savedInstanceState)");
        Window window = dialogA.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        return dialogA;
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public void onStart() {
        super.onStart();
        Dialog dialogC = c();
        if (dialogC != null) {
            Window window = dialogC.getWindow();
            Point point = new Point();
            if (window == null) {
                kotlin.jvm.internal.j.a();
            }
            WindowManager windowManager = window.getWindowManager();
            kotlin.jvm.internal.j.a((Object) windowManager, "window!!.windowManager");
            windowManager.getDefaultDisplay().getSize(point);
            window.setLayout((int) (((double) point.x) * 0.9d), -2);
            window.setGravity(17);
            Window window2 = dialogC.getWindow();
            if (window2 == null) {
                kotlin.jvm.internal.j.a();
            }
            window2.setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("UpdateUrl");
            if (string == null) {
                string = BuildConfig.FLAVOR;
            }
            this.f17054d = string;
        }
        a(false);
        ad adVarJ = j();
        kotlin.jvm.internal.j.a((Object) adVarJ, "binding");
        RelativeLayout relativeLayoutA = adVarJ.a();
        kotlin.jvm.internal.j.a((Object) relativeLayoutA, "binding.root");
        return relativeLayoutA;
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        k();
    }

    private final void k() {
        if (androidx.core.content.a.b(requireActivity(), "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            l();
        } else {
            m();
        }
    }

    private final void l() {
        if (androidx.core.content.a.b(requireActivity(), "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            androidx.core.app.a.a(requireActivity(), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1015);
        }
    }

    private final void m() {
        if (id.anteraja.maa.utils.a.a(this, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            h();
        } else {
            n();
        }
    }

    private final void n() {
        if (id.anteraja.maa.utils.a.b(this, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            ad adVarJ = j();
            kotlin.jvm.internal.j.a((Object) adVarJ, "binding");
            RelativeLayout relativeLayoutA = adVarJ.a();
            kotlin.jvm.internal.j.a((Object) relativeLayoutA, "binding.root");
            id.anteraja.maa.utils.a.a(relativeLayoutA, "Storage access is required to downloading the file.", -2, "OK", new e());
            return;
        }
        id.anteraja.maa.utils.a.a(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 0);
    }

    public final DownloadManager h() {
        String str = this.f17054d;
        if (str == null) {
            kotlin.jvm.internal.j.b("updateUrl");
        }
        String strGuessFileName = URLUtil.guessFileName(str, null, null);
        String str2 = (Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).toString() + "/") + strGuessFileName;
        String str3 = (String.valueOf(requireContext().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS)) + "/") + strGuessFileName;
        Uri uri = Uri.parse("file://" + str3);
        File file = new File(str3);
        if (file.exists()) {
            file.delete();
        }
        Object systemService = requireContext().getSystemService("download");
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.app.DownloadManager");
        }
        DownloadManager downloadManager = (DownloadManager) systemService;
        String str4 = this.f17054d;
        if (str4 == null) {
            kotlin.jvm.internal.j.b("updateUrl");
        }
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str4));
        request.setMimeType("application/vnd.android.package-archive");
        String str5 = this.f17054d;
        if (str5 == null) {
            kotlin.jvm.internal.j.b("updateUrl");
        }
        request.setTitle(URLUtil.guessFileName(str5, null, null));
        request.setDescription("Downloading Mitraaja...");
        request.setDestinationUri(uri);
        request.setNotificationVisibility(1);
        long jEnqueue = downloadManager.enqueue(request);
        kotlin.jvm.internal.j.a((Object) uri, "uri");
        a(str2, str3, uri, downloadManager);
        this.g.execute(new c(downloadManager, jEnqueue));
        this.g.shutdown();
        this.i.removeCallbacksAndMessages(null);
        Toast.makeText(getContext(), "Downloading Mitraaja...", 1).show();
        Toast.makeText(getContext(), "Menutup aplikasi akan menghentikan proses download", 1).show();
        return downloadManager;
    }

    /* JADX INFO: renamed from: id.anteraja.maa.view.ui.k$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DownloadManager f17057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f17058c;

        c(DownloadManager downloadManager, long j) {
            this.f17057b = downloadManager;
            this.f17058c = j;
        }

        @Override // java.lang.Runnable
        public final void run() {
            long j;
            int i;
            long j2;
            int i2 = 0;
            long j3 = 0;
            long j4 = 0;
            boolean z = false;
            int i3 = 0;
            while (!z) {
                DownloadManager downloadManager = this.f17057b;
                DownloadManager.Query query = new DownloadManager.Query();
                long[] jArr = new long[1];
                jArr[i2] = this.f17058c;
                Cursor cursorQuery = downloadManager.query(query.setFilterById(jArr));
                kotlin.jvm.internal.j.a((Object) cursorQuery, "downloadManager.query(Do…etFilterById(downloadId))");
                if (cursorQuery.moveToFirst()) {
                    int i4 = cursorQuery.getInt(cursorQuery.getColumnIndex("status"));
                    if (i4 != 2) {
                        if (i4 != 8) {
                            i = i4 == 16 ? i3 : 100;
                        } else {
                            UpdateProgressDialogFragment.this.getParentFragmentManager().a("submitDialog", androidx.core.c.a.a(new Pair[i2]));
                            UpdateProgressDialogFragment.this.a();
                        }
                        j2 = j3;
                        j = j4;
                        z = true;
                        Message messageObtain = Message.obtain();
                        kotlin.jvm.internal.j.a((Object) messageObtain, "Message.obtain()");
                        messageObtain.what = UpdateProgressDialogFragment.this.getH();
                        messageObtain.arg1 = i;
                        messageObtain.obj = new DownloadProgress(i, j2, j2 - j);
                        UpdateProgressDialogFragment.this.i.sendMessage(messageObtain);
                        j3 = j2;
                        i3 = i;
                        j4 = j;
                    } else {
                        j3 = cursorQuery.getLong(cursorQuery.getColumnIndex("total_size")) < 1 ? 0L : cursorQuery.getLong(cursorQuery.getColumnIndex("total_size"));
                        if (j3 > 0) {
                            j4 = cursorQuery.getLong(cursorQuery.getColumnIndex("bytes_so_far")) < 1 ? 0L : cursorQuery.getLong(cursorQuery.getColumnIndex("bytes_so_far"));
                            i3 = (int) ((((long) 100) * j4) / j3);
                        }
                    }
                    i = i3;
                    j2 = j3;
                    j = j4;
                    Message messageObtain2 = Message.obtain();
                    kotlin.jvm.internal.j.a((Object) messageObtain2, "Message.obtain()");
                    messageObtain2.what = UpdateProgressDialogFragment.this.getH();
                    messageObtain2.arg1 = i;
                    messageObtain2.obj = new DownloadProgress(i, j2, j2 - j);
                    UpdateProgressDialogFragment.this.i.sendMessage(messageObtain2);
                    j3 = j2;
                    i3 = i;
                    j4 = j;
                }
                i2 = 0;
            }
        }
    }

    public final void a(String str, String str2, Uri uri, DownloadManager downloadManager) {
        kotlin.jvm.internal.j.c(str, "publicDest");
        kotlin.jvm.internal.j.c(str2, "destination");
        kotlin.jvm.internal.j.c(uri, "uri");
        kotlin.jvm.internal.j.c(downloadManager, "downloadManager");
        com.d.a.a.a.b("FILEPATH_DESTINATION", str2);
        com.d.a.a.a.b("PUBLIC_FILEPATH_DESTINATION", str);
    }

    @Override // androidx.fragment.app.e
    public void onDestroy() {
        super.onDestroy();
        DownloadManager downloadManager = this.e;
        if (downloadManager != null) {
            downloadManager.remove(this.f);
        }
    }
}
