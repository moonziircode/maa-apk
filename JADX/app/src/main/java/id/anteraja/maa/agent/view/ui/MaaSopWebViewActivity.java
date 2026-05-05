package id.anteraja.maa.agent.view.ui;

import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.databinding.ViewDataBinding;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.el;
import id.anteraja.maa.common.utils.LocaleHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \"2\u00020\u0001:\u0002!\"B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u0019H\u0002J\u0012\u0010\u001d\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0015J\b\u0010 \u001a\u00020\u0019H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006#"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaSopWebViewActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaWebViewBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaWebViewBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaWebViewBinding;)V", "titlePage", BuildConfig.FLAVOR, "getTitlePage", "()Ljava/lang/String;", "setTitlePage", "(Ljava/lang/String;)V", "url", "getUrl", "setUrl", "webView", "Landroid/webkit/WebView;", "getWebView", "()Landroid/webkit/WebView;", "setWebView", "(Landroid/webkit/WebView;)V", "clearCookies", BuildConfig.FLAVOR, "context", "Landroid/content/Context;", "onBindViewEvent", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "setDownloadListener", "AppWebViewClients", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaSopWebViewActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f13981b = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public el f13982a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WebView f13983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f13984d;
    private String e;
    private HashMap f;

    public View a(int i) {
        if (this.f == null) {
            this.f = new HashMap();
        }
        View view = (View) this.f.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this.f.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final WebView getF13983c() {
        return this.f13983c;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaSopWebViewActivity$Companion;", BuildConfig.FLAVOR, "()V", "INTENT_WEBVIEW_URL", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Bundle extras;
        Bundle extras2;
        Object obj;
        super.onCreate(savedInstanceState);
        setContentView(b.g.aA);
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.aA);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…ut.activity_maa_web_view)");
        this.f13982a = (el) viewDataBindingA;
        Intent intent = getIntent();
        String string = null;
        this.f13984d = (intent == null || (extras2 = intent.getExtras()) == null || (obj = extras2.get("WebViewActivity.INTENT_WEBVIEW_URL")) == null) ? null : obj.toString();
        Intent intent2 = getIntent();
        if (intent2 != null && (extras = intent2.getExtras()) != null) {
            string = extras.getString("titlePage");
        }
        this.e = string;
        el elVar = this.f13982a;
        if (elVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        FontTextView fontTextView = elVar.f;
        kotlin.jvm.internal.j.a((Object) fontTextView, "binding.titleWeb");
        fontTextView.setText(this.e);
        WebView webView = (WebView) findViewById(b.f.uD);
        this.f13983c = webView;
        if (webView == null) {
            kotlin.jvm.internal.j.a();
        }
        webView.setWebViewClient(new a());
        WebView webView2 = this.f13983c;
        if (webView2 == null) {
            kotlin.jvm.internal.j.a();
        }
        webView2.setWebViewClient(new a());
        WebView webView3 = this.f13983c;
        if (webView3 == null) {
            kotlin.jvm.internal.j.a();
        }
        webView3.setWebChromeClient(new d());
        a(this);
        deleteDatabase("webviewCache.db");
        deleteDatabase("webview.db");
        WebView webView4 = this.f13983c;
        if (webView4 == null) {
            kotlin.jvm.internal.j.a();
        }
        WebSettings settings = webView4.getSettings();
        kotlin.jvm.internal.j.a((Object) settings, "webView!!.settings");
        settings.setLoadsImagesAutomatically(true);
        WebView webView5 = this.f13983c;
        if (webView5 == null) {
            kotlin.jvm.internal.j.a();
        }
        WebSettings settings2 = webView5.getSettings();
        kotlin.jvm.internal.j.a((Object) settings2, "webView!!.settings");
        settings2.setJavaScriptEnabled(true);
        WebView webView6 = this.f13983c;
        if (webView6 == null) {
            kotlin.jvm.internal.j.a();
        }
        webView6.setScrollBarStyle(0);
        WebView webView7 = this.f13983c;
        if (webView7 == null) {
            kotlin.jvm.internal.j.a();
        }
        WebSettings settings3 = webView7.getSettings();
        kotlin.jvm.internal.j.a((Object) settings3, "webView!!.settings");
        settings3.setUseWideViewPort(true);
        WebView webView8 = this.f13983c;
        if (webView8 == null) {
            kotlin.jvm.internal.j.a();
        }
        WebSettings settings4 = webView8.getSettings();
        kotlin.jvm.internal.j.a((Object) settings4, "webView!!.settings");
        settings4.setDomStorageEnabled(true);
        WebView webView9 = this.f13983c;
        if (webView9 == null) {
            kotlin.jvm.internal.j.a();
        }
        WebSettings settings5 = webView9.getSettings();
        kotlin.jvm.internal.j.a((Object) settings5, "webView!!.settings");
        settings5.setAllowContentAccess(true);
        WebView webView10 = this.f13983c;
        if (webView10 == null) {
            kotlin.jvm.internal.j.a();
        }
        WebSettings settings6 = webView10.getSettings();
        kotlin.jvm.internal.j.a((Object) settings6, "webView!!.settings");
        settings6.setJavaScriptCanOpenWindowsAutomatically(true);
        WebView webView11 = this.f13983c;
        if (webView11 == null) {
            kotlin.jvm.internal.j.a();
        }
        webView11.clearCache(true);
        WebView webView12 = this.f13983c;
        if (webView12 == null) {
            kotlin.jvm.internal.j.a();
        }
        webView12.clearHistory();
        WebView webView13 = this.f13983c;
        if (webView13 == null) {
            kotlin.jvm.internal.j.a();
        }
        webView13.clearFormData();
        WebView webView14 = this.f13983c;
        if (webView14 == null) {
            kotlin.jvm.internal.j.a();
        }
        webView14.destroyDrawingCache();
        WebView webView15 = this.f13983c;
        if (webView15 == null) {
            kotlin.jvm.internal.j.a();
        }
        webView15.loadUrl(this.f13984d);
        if (kotlin.jvm.internal.j.a((Object) this.e, (Object) "Download Update")) {
            c();
        }
        b();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaSopWebViewActivity$onCreate$1", "Landroid/webkit/WebChromeClient;", "onProgressChanged", BuildConfig.FLAVOR, "view", "Landroid/webkit/WebView;", "newProgress", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class d extends WebChromeClient {
        d() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView view, int newProgress) {
            ProgressBar progressBar;
            kotlin.jvm.internal.j.c(view, "view");
            ProgressBar progressBar2 = (ProgressBar) MaaSopWebViewActivity.this.a(b.f.ls);
            if (progressBar2 != null) {
                progressBar2.setProgress(newProgress);
            }
            if (newProgress != 100 || (progressBar = (ProgressBar) MaaSopWebViewActivity.this.a(b.f.ls)) == null) {
                return;
            }
            progressBar.setVisibility(8);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaSopWebViewActivity.this.onBackPressed();
        }
    }

    private final void b() {
        el elVar = this.f13982a;
        if (elVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        elVar.f11381c.setOnClickListener(new c());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0006\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0007\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\b\u001a\u00020\tH\n¢\u0006\u0002\b\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "url", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "userAgent", "contentDisposition", "mimeType", "contentLength", BuildConfig.FLAVOR, "onDownloadStart"}, k = 3, mv = {1, 1, 15})
    static final class e implements DownloadListener {
        e() {
        }

        @Override // android.webkit.DownloadListener
        public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
            request.setMimeType("application/vnd.android.package-archive");
            request.addRequestHeader("cookie", CookieManager.getInstance().getCookie(str));
            request.addRequestHeader("User-Agent", str2);
            request.setDescription("Downloading File...");
            request.setTitle(URLUtil.guessFileName(str, str3, "apk"));
            request.allowScanningByMediaScanner();
            request.setNotificationVisibility(1);
            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, URLUtil.guessFileName(str, str3, "apk"));
            Object systemService = MaaSopWebViewActivity.this.getSystemService("download");
            if (systemService == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.app.DownloadManager");
            }
            ((DownloadManager) systemService).enqueue(request);
            Toast.makeText(MaaSopWebViewActivity.this.getApplicationContext(), "Downloading File", 1).show();
            MaaSopWebViewActivity.this.finish();
        }
    }

    private final void c() {
        WebView webView = this.f13983c;
        if (webView == null) {
            kotlin.jvm.internal.j.a();
        }
        webView.setDownloadListener(new e());
    }

    private final void a(Context context) {
        if (Build.VERSION.SDK_INT >= 22) {
            Log.d(">>>wv os >= Lolipop", "Using clearCookies code for API >=22");
            CookieManager.getInstance().removeAllCookies(null);
            CookieManager.getInstance().flush();
            return;
        }
        Log.d(">>>wv os < Lolipop", "Using clearCookies code for API <22");
        CookieSyncManager cookieSyncManagerCreateInstance = CookieSyncManager.createInstance(context);
        cookieSyncManagerCreateInstance.startSync();
        CookieManager cookieManager = CookieManager.getInstance();
        kotlin.jvm.internal.j.a((Object) cookieManager, "CookieManager.getInstance()");
        cookieManager.removeAllCookie();
        cookieManager.removeSessionCookie();
        cookieSyncManagerCreateInstance.stopSync();
        cookieSyncManagerCreateInstance.sync();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\"\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\f"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaSopWebViewActivity$AppWebViewClients;", "Landroid/webkit/WebViewClient;", "(Lid/anteraja/maa/agent/view/ui/MaaSopWebViewActivity;)V", "onPageFinished", BuildConfig.FLAVOR, "view", "Landroid/webkit/WebView;", "url", BuildConfig.FLAVOR, "onPageStarted", "favicon", "Landroid/graphics/Bitmap;", "agent_release"}, k = 1, mv = {1, 1, 15})
    private final class a extends WebViewClient {
        public a() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            kotlin.jvm.internal.j.c(view, "view");
            kotlin.jvm.internal.j.c(url, "url");
            ProgressBar progressBar = (ProgressBar) MaaSopWebViewActivity.this.a(b.f.ls);
            if (progressBar != null) {
                progressBar.setVisibility(0);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            kotlin.jvm.internal.j.c(view, "view");
            kotlin.jvm.internal.j.c(url, "url");
            if (kotlin.jvm.internal.j.a((Object) new LocaleHelper().b(MaaSopWebViewActivity.this), (Object) "en")) {
                WebView f13983c = MaaSopWebViewActivity.this.getF13983c();
                if (f13983c == null) {
                    kotlin.jvm.internal.j.a();
                }
                f13983c.loadUrl("javascript:(function() { document.getElementById(\"languageEN\").click(); })()");
            } else {
                WebView f13983c2 = MaaSopWebViewActivity.this.getF13983c();
                if (f13983c2 == null) {
                    kotlin.jvm.internal.j.a();
                }
                f13983c2.loadUrl("javascript:(function() { document.getElementById(\"languageID\").click(); })()");
            }
            WebView f13983c3 = MaaSopWebViewActivity.this.getF13983c();
            if (f13983c3 == null) {
                kotlin.jvm.internal.j.a();
            }
            f13983c3.loadUrl("javascript:(function() { var head = document.getElementsByClassName('navbar')[0].style.display='none'; })()");
            WebView f13983c4 = MaaSopWebViewActivity.this.getF13983c();
            if (f13983c4 == null) {
                kotlin.jvm.internal.j.a();
            }
            f13983c4.loadUrl("javascript:(function() { var head = document.getElementsByClassName('footer')[0].style.display='none'; })()");
        }
    }
}
