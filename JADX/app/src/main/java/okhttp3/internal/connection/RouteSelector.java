package okhttp3.internal.connection;

import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.Route;

/* JADX INFO: renamed from: okhttp3.internal.d.k, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 !2\u00020\u0001:\u0002!\"B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0015\u001a\u00020\u0016H\u0086\u0002J\b\u0010\u0017\u001a\u00020\u0016H\u0002J\t\u0010\u0018\u001a\u00020\u0019H\u0086\u0002J\b\u0010\u001a\u001a\u00020\u0014H\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0014H\u0002J\u001a\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020 2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lokhttp3/internal/connection/RouteSelector;", BuildConfig.FLAVOR, "address", "Lokhttp3/Address;", "routeDatabase", "Lokhttp3/internal/connection/RouteDatabase;", "call", "Lokhttp3/Call;", "eventListener", "Lokhttp3/EventListener;", "(Lokhttp3/Address;Lokhttp3/internal/connection/RouteDatabase;Lokhttp3/Call;Lokhttp3/EventListener;)V", "inetSocketAddresses", BuildConfig.FLAVOR, "Ljava/net/InetSocketAddress;", "nextProxyIndex", BuildConfig.FLAVOR, "postponedRoutes", BuildConfig.FLAVOR, "Lokhttp3/Route;", "proxies", "Ljava/net/Proxy;", "hasNext", BuildConfig.FLAVOR, "hasNextProxy", "next", "Lokhttp3/internal/connection/RouteSelector$Selection;", "nextProxy", "resetNextInetSocketAddress", BuildConfig.FLAVOR, "proxy", "resetNextProxy", "url", "Lokhttp3/HttpUrl;", "Companion", "Selection", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class RouteSelector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17887a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<? extends Proxy> f17888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<? extends InetSocketAddress> f17890d;
    private final List<Route> e;
    private final Address f;
    private final RouteDatabase g;
    private final Call h;
    private final EventListener i;

    public RouteSelector(Address address, RouteDatabase routeDatabase, Call call, EventListener eventListener) {
        j.d(address, "address");
        j.d(routeDatabase, "routeDatabase");
        j.d(call, "call");
        j.d(eventListener, "eventListener");
        this.f = address;
        this.g = routeDatabase;
        this.h = call;
        this.i = eventListener;
        this.f17888b = kotlin.collections.j.a();
        this.f17890d = kotlin.collections.j.a();
        this.e = new ArrayList();
        a(address.getF17677a(), address.getJ());
    }

    public final boolean a() {
        return c() || (this.e.isEmpty() ^ true);
    }

    public final b b() throws IOException {
        if (!a()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (c()) {
            Proxy proxyD = d();
            Iterator<? extends InetSocketAddress> it = this.f17890d.iterator();
            while (it.hasNext()) {
                Route route = new Route(this.f, proxyD, it.next());
                if (this.g.c(route)) {
                    this.e.add(route);
                } else {
                    arrayList.add(route);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            kotlin.collections.j.a((Collection) arrayList, (Iterable) this.e);
            this.e.clear();
        }
        return new b(arrayList);
    }

    private final void a(HttpUrl httpUrl, Proxy proxy) {
        c cVar = new c(proxy, httpUrl);
        this.i.a(this.h, httpUrl);
        List<Proxy> listA = cVar.a();
        this.f17888b = listA;
        this.f17889c = 0;
        this.i.a(this.h, httpUrl, listA);
    }

    /* JADX INFO: renamed from: okhttp3.internal.d.k$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"selectProxies", BuildConfig.FLAVOR, "Ljava/net/Proxy;", "invoke"}, k = 3, mv = {1, 4, 0})
    static final class c extends Lambda implements Function0<List<? extends Proxy>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Proxy f17894b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ HttpUrl f17895c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Proxy proxy, HttpUrl httpUrl) {
            super(0);
            this.f17894b = proxy;
            this.f17895c = httpUrl;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List<Proxy> a() {
            Proxy proxy = this.f17894b;
            if (proxy != null) {
                return kotlin.collections.j.a(proxy);
            }
            URI uriC = this.f17895c.c();
            if (uriC.getHost() == null) {
                return okhttp3.internal.b.a(Proxy.NO_PROXY);
            }
            List<Proxy> listSelect = RouteSelector.this.f.getK().select(uriC);
            List<Proxy> list = listSelect;
            return list == null || list.isEmpty() ? okhttp3.internal.b.a(Proxy.NO_PROXY) : okhttp3.internal.b.b(listSelect);
        }
    }

    private final boolean c() {
        return this.f17889c < this.f17888b.size();
    }

    private final Proxy d() throws IOException {
        if (!c()) {
            throw new SocketException("No route to " + this.f.getF17677a().getF() + "; exhausted proxy configurations: " + this.f17888b);
        }
        List<? extends Proxy> list = this.f17888b;
        int i = this.f17889c;
        this.f17889c = i + 1;
        Proxy proxy = list.get(i);
        a(proxy);
        return proxy;
    }

    private final void a(Proxy proxy) throws IOException {
        String f;
        int g;
        ArrayList arrayList = new ArrayList();
        this.f17890d = arrayList;
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            f = this.f.getF17677a().getF();
            g = this.f.getF17677a().getG();
        } else {
            SocketAddress socketAddressAddress = proxy.address();
            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass()).toString());
            }
            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
            f = f17887a.a(inetSocketAddress);
            g = inetSocketAddress.getPort();
        }
        if (1 > g || 65535 < g) {
            throw new SocketException("No route to " + f + ':' + g + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            arrayList.add(InetSocketAddress.createUnresolved(f, g));
            return;
        }
        this.i.a(this.h, f);
        List<InetAddress> listA = this.f.getF17680d().a(f);
        if (listA.isEmpty()) {
            throw new UnknownHostException(this.f.getF17680d() + " returned no addresses for " + f);
        }
        this.i.a(this.h, f, listA);
        Iterator<InetAddress> it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(new InetSocketAddress(it.next(), g));
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.d.k$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\n\u001a\u00020\u000bH\u0086\u0002J\t\u0010\f\u001a\u00020\u0004H\u0086\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lokhttp3/internal/connection/RouteSelector$Selection;", BuildConfig.FLAVOR, "routes", BuildConfig.FLAVOR, "Lokhttp3/Route;", "(Ljava/util/List;)V", "nextRouteIndex", BuildConfig.FLAVOR, "getRoutes", "()Ljava/util/List;", "hasNext", BuildConfig.FLAVOR, "next", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f17891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<Route> f17892b;

        public b(List<Route> list) {
            j.d(list, "routes");
            this.f17892b = list;
        }

        public final List<Route> c() {
            return this.f17892b;
        }

        public final boolean a() {
            return this.f17891a < this.f17892b.size();
        }

        public final Route b() {
            if (!a()) {
                throw new NoSuchElementException();
            }
            List<Route> list = this.f17892b;
            int i = this.f17891a;
            this.f17891a = i + 1;
            return list.get(i);
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.d.k$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0015\u0010\u0003\u001a\u00020\u0004*\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lokhttp3/internal/connection/RouteSelector$Companion;", BuildConfig.FLAVOR, "()V", "socketHost", BuildConfig.FLAVOR, "Ljava/net/InetSocketAddress;", "getSocketHost", "(Ljava/net/InetSocketAddress;)Ljava/lang/String;", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final String a(InetSocketAddress inetSocketAddress) {
            j.d(inetSocketAddress, "$this$socketHost");
            InetAddress address = inetSocketAddress.getAddress();
            if (address == null) {
                String hostName = inetSocketAddress.getHostName();
                j.b(hostName, "hostName");
                return hostName;
            }
            String hostAddress = address.getHostAddress();
            j.b(hostAddress, "address.hostAddress");
            return hostAddress;
        }
    }
}
