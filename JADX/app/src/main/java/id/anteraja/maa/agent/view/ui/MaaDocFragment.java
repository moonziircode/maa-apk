package id.anteraja.maa.agent.view.ui;

import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.response.MaaDocument;
import id.anteraja.maa.agent.view.adapter.MaaDocumentRevampAdapter;
import id.anteraja.maa.agent.viewmodel.MaaDocumentListViewModel;
import id.anteraja.maa.db.service.model.Partner;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.x, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\u0018\u0000 +2\u00020\u0001:\u0001+B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0014H\u0002J&\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010 \u001a\u00020\u0014H\u0016J+\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010'\u001a\u00020(H\u0016¢\u0006\u0002\u0010)J\b\u0010*\u001a\u00020\u0014H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaDocFragment;", "Landroidx/fragment/app/Fragment;", "()V", "adapter", "Lid/anteraja/maa/agent/view/adapter/MaaDocumentRevampAdapter;", "downloadId", BuildConfig.FLAVOR, "downloadManager", "Landroid/app/DownloadManager;", "downloadReceiver", "Landroid/content/BroadcastReceiver;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "swipeRefreshLayout", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaDocumentListViewModel;", "checkStoragePermission", BuildConfig.FLAVOR, "doDownloadDocument", BuildConfig.FLAVOR, "document", "Lid/anteraja/maa/agent/model/response/MaaDocument;", "handleDownloadComplete", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "onRequestPermissionsResult", "requestCode", BuildConfig.FLAVOR, "permissions", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "grantResults", BuildConfig.FLAVOR, "(I[Ljava/lang/String;[I)V", "requestStoragePermission", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDocFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f16371a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RecyclerView f16372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MaaDocumentListViewModel f16373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MaaDocumentRevampAdapter f16374d;
    private SwipeRefreshLayout e;
    private DownloadManager f;
    private long g = -1;
    private BroadcastReceiver h;
    private HashMap i;

    public void a() {
        HashMap map = this.i;
        if (map != null) {
            map.clear();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.x$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "document", "Lid/anteraja/maa/agent/model/response/MaaDocument;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class c extends Lambda implements Function1<MaaDocument, kotlin.v> {
        c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ kotlin.v a(MaaDocument maaDocument) {
            a2(maaDocument);
            return kotlin.v.f17480a;
        }

        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
        public final void a2(MaaDocument maaDocument) {
            if (maaDocument != null) {
                if (MaaDocFragment.this.b()) {
                    MaaDocFragment.this.a(maaDocument);
                } else {
                    MaaDocFragment.this.c();
                }
            }
        }
    }

    public static final /* synthetic */ MaaDocumentListViewModel a(MaaDocFragment maaDocFragment) {
        MaaDocumentListViewModel maaDocumentListViewModel = maaDocFragment.f16373c;
        if (maaDocumentListViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaDocumentListViewModel;
    }

    public static final /* synthetic */ MaaDocumentRevampAdapter d(MaaDocFragment maaDocFragment) {
        MaaDocumentRevampAdapter maaDocumentRevampAdapter = maaDocFragment.f16374d;
        if (maaDocumentRevampAdapter == null) {
            kotlin.jvm.internal.j.b("adapter");
        }
        return maaDocumentRevampAdapter;
    }

    public static final /* synthetic */ SwipeRefreshLayout e(MaaDocFragment maaDocFragment) {
        SwipeRefreshLayout swipeRefreshLayout = maaDocFragment.e;
        if (swipeRefreshLayout == null) {
            kotlin.jvm.internal.j.b("swipeRefreshLayout");
        }
        return swipeRefreshLayout;
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.x$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaDocFragment$Companion;", BuildConfig.FLAVOR, "()V", "REQUEST_WRITE_STORAGE", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        View viewInflate = inflater.inflate(b.g.bR, container, false);
        View viewFindViewById = viewInflate.findViewById(b.f.lF);
        kotlin.jvm.internal.j.a((Object) viewFindViewById, "view.findViewById(R.id.recyclerView)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.f16372b = recyclerView;
        if (recyclerView == null) {
            kotlin.jvm.internal.j.b("recyclerView");
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        View viewFindViewById2 = viewInflate.findViewById(b.f.mS);
        kotlin.jvm.internal.j.a((Object) viewFindViewById2, "view.findViewById(R.id.swipeRefreshLayout)");
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) viewFindViewById2;
        this.e = swipeRefreshLayout;
        if (swipeRefreshLayout == null) {
            kotlin.jvm.internal.j.b("swipeRefreshLayout");
        }
        swipeRefreshLayout.setOnRefreshListener(new b());
        this.f16374d = new MaaDocumentRevampAdapter(kotlin.collections.j.a(), new c());
        RecyclerView recyclerView2 = this.f16372b;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.j.b("recyclerView");
        }
        MaaDocumentRevampAdapter maaDocumentRevampAdapter = this.f16374d;
        if (maaDocumentRevampAdapter == null) {
            kotlin.jvm.internal.j.b("adapter");
        }
        recyclerView2.setAdapter(maaDocumentRevampAdapter);
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaDocumentListViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…istViewModel::class.java)");
        MaaDocumentListViewModel maaDocumentListViewModel = (MaaDocumentListViewModel) aeVarA;
        this.f16373c = maaDocumentListViewModel;
        if (maaDocumentListViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDocumentListViewModel.i();
        MaaDocumentListViewModel maaDocumentListViewModel2 = this.f16373c;
        if (maaDocumentListViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDocumentListViewModel2.f().a(getViewLifecycleOwner(), new d());
        this.h = new e();
        Context contextRequireContext = requireContext();
        BroadcastReceiver broadcastReceiver = this.h;
        if (broadcastReceiver == null) {
            kotlin.jvm.internal.j.b("downloadReceiver");
        }
        contextRequireContext.registerReceiver(broadcastReceiver, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"));
        return viewInflate;
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.x$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "onRefresh"}, k = 3, mv = {1, 1, 15})
    static final class b implements SwipeRefreshLayout.b {
        b() {
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.b
        public final void a() {
            MaaDocFragment.a(MaaDocFragment.this).i();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.x$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004 \u0005*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "documents", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/response/MaaDocument;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements androidx.lifecycle.x<List<? extends MaaDocument>> {
        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(List<MaaDocument> list) {
            MaaDocumentRevampAdapter maaDocumentRevampAdapterD = MaaDocFragment.d(MaaDocFragment.this);
            kotlin.jvm.internal.j.a((Object) list, "documents");
            maaDocumentRevampAdapterD.a(list);
            MaaDocFragment.e(MaaDocFragment.this).setRefreshing(false);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.x$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDocFragment$onCreateView$4", "Landroid/content/BroadcastReceiver;", "onReceive", BuildConfig.FLAVOR, "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class e extends BroadcastReceiver {
        e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (kotlin.jvm.internal.j.a((Object) "android.intent.action.DOWNLOAD_COMPLETE", (Object) (intent != null ? intent.getAction() : null)) && intent.getLongExtra("extra_download_id", 0L) == MaaDocFragment.this.g) {
                MaaDocFragment.this.d();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean b() {
        return androidx.core.content.a.b(requireContext(), "android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        androidx.core.app.a.a(requireActivity(), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, R.styleable.AppCompatTheme_tooltipForegroundColor);
    }

    @Override // androidx.fragment.app.e
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.j.c(permissions, "permissions");
        kotlin.jvm.internal.j.c(grantResults, "grantResults");
        if (requestCode == 112) {
            if ((!(grantResults.length == 0)) && grantResults[0] == 0) {
                Toast.makeText(getContext(), "Permission granted, please retry download", 0).show();
            } else {
                Toast.makeText(getContext(), "Permission denied", 0).show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaDocument maaDocument) {
        String strA;
        String authToken;
        StringBuilder sb = new StringBuilder();
        String name = maaDocument.getName();
        if (name == null || (strA = kotlin.text.n.a(name, "[^a-zA-Z0-9_\\.\\-]", "_", false, 4, (Object) null)) == null) {
            strA = "document";
        }
        sb.append(strA);
        sb.append(".pdf");
        String string = sb.toString();
        try {
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(maaDocument.getDownloadPath()));
            MaaDocumentListViewModel maaDocumentListViewModel = this.f16373c;
            if (maaDocumentListViewModel == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            Partner partnerA = maaDocumentListViewModel.h().a();
            if (partnerA == null || (authToken = partnerA.getAuthToken()) == null) {
                authToken = BuildConfig.FLAVOR;
            }
            request.addRequestHeader("token", authToken);
            request.setTitle(string);
            request.setDescription("Downloading " + string);
            request.setMimeType("application/pdf");
            request.setAllowedOverMetered(true);
            request.setNotificationVisibility(1);
            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, string);
            Context context = getContext();
            Object systemService = context != null ? context.getSystemService("download") : null;
            if (systemService == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.app.DownloadManager");
            }
            DownloadManager downloadManager = (DownloadManager) systemService;
            this.f = downloadManager;
            if (downloadManager == null) {
                kotlin.jvm.internal.j.b("downloadManager");
            }
            this.g = downloadManager.enqueue(request);
            Toast.makeText(getContext(), "Downloading " + string, 0).show();
        } catch (Exception unused) {
            Toast.makeText(getContext(), "Failed to download document", 0).show();
        }
    }

    @Override // androidx.fragment.app.e
    public void onDestroyView() {
        super.onDestroyView();
        Context contextRequireContext = requireContext();
        BroadcastReceiver broadcastReceiver = this.h;
        if (broadcastReceiver == null) {
            kotlin.jvm.internal.j.b("downloadReceiver");
        }
        contextRequireContext.unregisterReceiver(broadcastReceiver);
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        DownloadManager.Query filterById = new DownloadManager.Query().setFilterById(this.g);
        DownloadManager downloadManager = this.f;
        if (downloadManager == null) {
            kotlin.jvm.internal.j.b("downloadManager");
        }
        Cursor cursorQuery = downloadManager.query(filterById);
        if (cursorQuery.moveToFirst()) {
            if (8 == cursorQuery.getInt(cursorQuery.getColumnIndex("status"))) {
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("local_uri"));
                Toast.makeText(getContext(), "Download completed: " + string, 1).show();
                DownloadManager downloadManager2 = this.f;
                if (downloadManager2 == null) {
                    kotlin.jvm.internal.j.b("downloadManager");
                }
                Uri uriForDownloadedFile = downloadManager2.getUriForDownloadedFile(this.g);
                if (uriForDownloadedFile != null) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setDataAndType(uriForDownloadedFile, "application/pdf");
                    intent.setFlags(268435457);
                    startActivity(intent);
                }
            } else {
                int i = cursorQuery.getInt(cursorQuery.getColumnIndex("reason"));
                Toast.makeText(getContext(), "Download failed: " + i, 1).show();
            }
        }
        cursorQuery.close();
    }
}
