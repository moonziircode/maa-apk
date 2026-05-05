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
import android.view.View;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.response.DocumentState;
import id.anteraja.maa.agent.model.response.MaaDocument;
import id.anteraja.maa.agent.view.adapter.DocumentClickListener;
import id.anteraja.maa.agent.view.adapter.MaaDocumentListAdapter;
import id.anteraja.maa.agent.viewmodel.MaaDocumentListViewModel;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.db.service.model.Partner;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.text.Regex;
import net.sqlcipher.database.SQLiteDatabase;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000M\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0016\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\r\u0010\u0015\u001a\u00020\u0016H\u0002¢\u0006\u0002\u0010\u0017J\b\u0010\u0018\u001a\u00020\u0010H\u0002J\u0012\u0010\u0019\u001a\u00020\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u0010H\u0014J\b\u0010\u001d\u001a\u00020\u0010H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaDocumentListActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaDocumentListBinding;", "documentAdapter", "Lid/anteraja/maa/agent/view/adapter/MaaDocumentListAdapter;", "downloadId", BuildConfig.FLAVOR, "downloadManager", "Landroid/app/DownloadManager;", "onDownloadDocComplete", "Landroid/content/BroadcastReceiver;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaDocumentListViewModel;", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "doDownloadDocument", "document", "Lid/anteraja/maa/agent/model/response/MaaDocument;", "handleDocumentClick", "id/anteraja/maa/agent/view/ui/MaaDocumentListActivity$handleDocumentClick$1", "()Lid/anteraja/maa/agent/view/ui/MaaDocumentListActivity$handleDocumentClick$1;", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "requestPermission", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDocumentListActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static androidx.appcompat.app.c f13467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f13468b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private id.anteraja.maa.agent.b.ao f13469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MaaDocumentListViewModel f13470d;
    private MaaDocumentListAdapter e;
    private DownloadManager g;
    private long f = -1;
    private BroadcastReceiver h = new j();

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "onRefresh"}, k = 3, mv = {1, 1, 15})
    static final class c implements SwipeRefreshLayout.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f13472a = new c();

        c() {
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.b
        public final void a() {
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaDocumentListActivity$Companion;", BuildConfig.FLAVOR, "()V", "dialog", "Landroidx/appcompat/app/AlertDialog;", "getDialog", "()Landroidx/appcompat/app/AlertDialog;", "setDialog", "(Landroidx/appcompat/app/AlertDialog;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final androidx.appcompat.app.c a() {
            androidx.appcompat.app.c cVar = MaaDocumentListActivity.f13467a;
            if (cVar == null) {
                kotlin.jvm.internal.j.b("dialog");
            }
            return cVar;
        }
    }

    public static final /* synthetic */ MaaDocumentListAdapter a(MaaDocumentListActivity maaDocumentListActivity) {
        MaaDocumentListAdapter maaDocumentListAdapter = maaDocumentListActivity.e;
        if (maaDocumentListAdapter == null) {
            kotlin.jvm.internal.j.b("documentAdapter");
        }
        return maaDocumentListAdapter;
    }

    public static final /* synthetic */ id.anteraja.maa.agent.b.ao c(MaaDocumentListActivity maaDocumentListActivity) {
        id.anteraja.maa.agent.b.ao aoVar = maaDocumentListActivity.f13469c;
        if (aoVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return aoVar;
    }

    public static final /* synthetic */ MaaDocumentListViewModel d(MaaDocumentListActivity maaDocumentListActivity) {
        MaaDocumentListViewModel maaDocumentListViewModel = maaDocumentListActivity.f13470d;
        if (maaDocumentListViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaDocumentListViewModel;
    }

    public static final /* synthetic */ DownloadManager f(MaaDocumentListActivity maaDocumentListActivity) {
        DownloadManager downloadManager = maaDocumentListActivity.g;
        if (downloadManager == null) {
            kotlin.jvm.internal.j.b("downloadManager");
        }
        return downloadManager;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDocumentListActivity$handleDocumentClick$1", "Lid/anteraja/maa/agent/view/adapter/DocumentClickListener;", "onDownloadClick", BuildConfig.FLAVOR, "document", "Lid/anteraja/maa/agent/model/response/MaaDocument;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class i implements DocumentClickListener {
        i() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.DocumentClickListener
        public void a(MaaDocument maaDocument) {
            kotlin.jvm.internal.j.c(maaDocument, "document");
            maaDocument.setDocumentState(DocumentState.DOWNLOAD);
            MaaDocumentListActivity.this.a(maaDocument);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final i b() {
        return new i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaDocument maaDocument) {
        String authToken;
        String name = maaDocument.getName();
        if (name == null) {
            name = "document.pdf";
        }
        try {
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(maaDocument.getDownloadPath()));
            MaaDocumentListViewModel maaDocumentListViewModel = this.f13470d;
            if (maaDocumentListViewModel == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            Partner partnerA = maaDocumentListViewModel.h().a();
            if (partnerA == null || (authToken = partnerA.getAuthToken()) == null) {
                authToken = BuildConfig.FLAVOR;
            }
            request.addRequestHeader("token", authToken);
            request.setTitle(name);
            request.setMimeType("application/pdf");
            request.setAllowedOverMetered(true);
            request.setNotificationVisibility(1);
            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, name);
            Object systemService = getSystemService("download");
            if (systemService == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.app.DownloadManager");
            }
            DownloadManager downloadManager = (DownloadManager) systemService;
            this.g = downloadManager;
            if (downloadManager == null) {
                kotlin.jvm.internal.j.b("downloadManager");
            }
            this.f = downloadManager.enqueue(request);
            Toast.makeText(this, "Mulai mengunduh", 0).show();
        } catch (Exception unused) {
            MaaDocumentListViewModel maaDocumentListViewModel2 = this.f13470d;
            if (maaDocumentListViewModel2 == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            maaDocumentListViewModel2.e().b("Gagal mengunduh dokumen");
        }
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaDocumentListViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…istViewModel::class.java)");
        this.f13470d = (MaaDocumentListViewModel) aeVarA;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.z);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…tivity_maa_document_list)");
        this.f13469c = (id.anteraja.maa.agent.b.ao) viewDataBindingA;
        f();
        c();
        d();
        e();
    }

    private final void c() {
        f13467a = UiHelper.f16652a.b(this);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaDocumentListActivity.this.onBackPressed();
        }
    }

    private final void d() {
        id.anteraja.maa.agent.b.ao aoVar = this.f13469c;
        if (aoVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        aoVar.f11245c.setOnClickListener(new b());
        id.anteraja.maa.agent.b.ao aoVar2 = this.f13469c;
        if (aoVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        aoVar2.f.setOnRefreshListener(c.f13472a);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004 \u0005*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/response/MaaDocument;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements androidx.lifecycle.x<List<? extends MaaDocument>> {
        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(List<MaaDocument> list) {
            if (list == null || !(!list.isEmpty())) {
                return;
            }
            MaaDocumentListActivity maaDocumentListActivity = MaaDocumentListActivity.this;
            maaDocumentListActivity.e = new MaaDocumentListAdapter(list, maaDocumentListActivity.b());
            RecyclerView recyclerView = MaaDocumentListActivity.c(MaaDocumentListActivity.this).e;
            recyclerView.setLayoutManager(new LinearLayoutManager(MaaDocumentListActivity.this, 1, false));
            recyclerView.setAdapter(MaaDocumentListActivity.a(MaaDocumentListActivity.this));
        }
    }

    private final void e() {
        MaaDocumentListViewModel maaDocumentListViewModel = this.f13470d;
        if (maaDocumentListViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaDocumentListActivity maaDocumentListActivity = this;
        maaDocumentListViewModel.f().a(maaDocumentListActivity, new d());
        MaaDocumentListViewModel maaDocumentListViewModel2 = this.f13470d;
        if (maaDocumentListViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDocumentListViewModel2.g().a(maaDocumentListActivity, new e());
        MaaDocumentListViewModel maaDocumentListViewModel3 = this.f13470d;
        if (maaDocumentListViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDocumentListViewModel3.c().a(maaDocumentListActivity, f.f13475a);
        MaaDocumentListViewModel maaDocumentListViewModel4 = this.f13470d;
        if (maaDocumentListViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDocumentListViewModel4.b().a(maaDocumentListActivity, new g());
        MaaDocumentListViewModel maaDocumentListViewModel5 = this.f13470d;
        if (maaDocumentListViewModel5 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDocumentListViewModel5.e().a(maaDocumentListActivity, new h());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "document", "Lid/anteraja/maa/agent/model/response/MaaDocument;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements androidx.lifecycle.x<MaaDocument> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(MaaDocument maaDocument) {
            if (maaDocument != null) {
                if (maaDocument.getDocumentState() == DocumentState.DOWNLOAD) {
                    MaaDocumentListActivity.this.a(maaDocument);
                }
                MaaDocumentListActivity.d(MaaDocumentListActivity.this).g().b((MaaDocument) null);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f13475a = new f();

        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                MaaDocumentListActivity.f13468b.a().show();
            } else {
                MaaDocumentListActivity.f13468b.a().dismiss();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements androidx.lifecycle.x<Boolean> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            SwipeRefreshLayout swipeRefreshLayout = MaaDocumentListActivity.c(MaaDocumentListActivity.this).f;
            kotlin.jvm.internal.j.a((Object) swipeRefreshLayout, "binding.swipeRefreshLayout");
            kotlin.jvm.internal.j.a((Object) bool, "it");
            swipeRefreshLayout.setRefreshing(bool.booleanValue());
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements androidx.lifecycle.x<String> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaDocumentListActivity.c(MaaDocumentListActivity.this).d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = MaaDocumentListActivity.d(MaaDocumentListActivity.this).e().a();
            if (strA == null) {
                strA = "Error";
            }
            uiHelper.a(viewD, strA);
        }
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onResume() {
        super.onResume();
        registerReceiver(this.h, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"));
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDocumentListActivity$onDownloadDocComplete$1", "Landroid/content/BroadcastReceiver;", "onReceive", BuildConfig.FLAVOR, "ctxt", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class j extends BroadcastReceiver {
        j() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context ctxt, Intent intent) {
            kotlin.jvm.internal.j.c(ctxt, "ctxt");
            kotlin.jvm.internal.j.c(intent, "intent");
            long longExtra = intent.getLongExtra("extra_download_id", -1L);
            if (MaaDocumentListActivity.this.f != longExtra || longExtra == -1) {
                return;
            }
            DownloadManager downloadManagerF = MaaDocumentListActivity.f(MaaDocumentListActivity.this);
            DownloadManager.Query query = new DownloadManager.Query();
            query.setFilterById(longExtra);
            Cursor cursorQuery = downloadManagerF.query(query);
            cursorQuery.moveToFirst();
            int i = cursorQuery.getInt(cursorQuery.getColumnIndex("status"));
            if (i != 8) {
                if (i == 16) {
                    Toast.makeText(MaaDocumentListActivity.this, "Gagal mengunduh dokumen", 0).show();
                    cursorQuery.close();
                    return;
                } else {
                    cursorQuery.close();
                    return;
                }
            }
            String string = cursorQuery.getString(cursorQuery.getColumnIndex("local_uri"));
            cursorQuery.close();
            if (string != null) {
                Uri uriA = FileProvider.a(ctxt, ctxt.getPackageName() + ".provider", new File(new Regex("^(file://)").a(string, BuildConfig.FLAVOR)));
                Intent intent2 = new Intent("android.intent.action.VIEW");
                intent2.setDataAndType(uriA, "application/pdf");
                intent2.addFlags(1);
                Intent intentCreateChooser = Intent.createChooser(intent2, ctxt.getString(b.l.u));
                intentCreateChooser.addFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
                ctxt.getApplicationContext().startActivity(intentCreateChooser);
            }
        }
    }

    private final void f() {
        if (androidx.core.content.a.b(this, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
            androidx.core.app.a.a(this, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 1017);
        }
    }
}
