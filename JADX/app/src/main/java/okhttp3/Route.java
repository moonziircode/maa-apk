package okhttp3;

import com.karumi.dexter.BuildConfig;
import java.net.InetSocketAddress;
import java.net.Proxy;
import kotlin.Metadata;

/* JADX INFO: renamed from: okhttp3.af, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\r\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\b\fJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\r\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\b\u0012J\u0006\u0010\u0013\u001a\u00020\u000eJ\r\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\b\u0014J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0013\u0010\u0004\u001a\u00020\u00058\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0013\u0010\u0006\u001a\u00020\u00078\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000b¨\u0006\u0017"}, d2 = {"Lokhttp3/Route;", BuildConfig.FLAVOR, "address", "Lokhttp3/Address;", "proxy", "Ljava/net/Proxy;", "socketAddress", "Ljava/net/InetSocketAddress;", "(Lokhttp3/Address;Ljava/net/Proxy;Ljava/net/InetSocketAddress;)V", "()Lokhttp3/Address;", "()Ljava/net/Proxy;", "()Ljava/net/InetSocketAddress;", "-deprecated_address", "equals", BuildConfig.FLAVOR, "other", "hashCode", BuildConfig.FLAVOR, "-deprecated_proxy", "requiresTunnel", "-deprecated_socketAddress", "toString", BuildConfig.FLAVOR, "okhttp"}, k = 1, mv = {1, 4, 0})
public final class Route {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Address f17727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Proxy f17728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InetSocketAddress f17729c;

    public Route(Address address, Proxy proxy, InetSocketAddress inetSocketAddress) {
        kotlin.jvm.internal.j.d(address, "address");
        kotlin.jvm.internal.j.d(proxy, "proxy");
        kotlin.jvm.internal.j.d(inetSocketAddress, "socketAddress");
        this.f17727a = address;
        this.f17728b = proxy;
        this.f17729c = inetSocketAddress;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Address getF17727a() {
        return this.f17727a;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Proxy getF17728b() {
        return this.f17728b;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final InetSocketAddress getF17729c() {
        return this.f17729c;
    }

    public final boolean a() {
        return this.f17727a.getF() != null && this.f17728b.type() == Proxy.Type.HTTP;
    }

    public boolean equals(Object other) {
        if (other instanceof Route) {
            Route route = (Route) other;
            if (kotlin.jvm.internal.j.a(route.f17727a, this.f17727a) && kotlin.jvm.internal.j.a(route.f17728b, this.f17728b) && kotlin.jvm.internal.j.a(route.f17729c, this.f17729c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((527 + this.f17727a.hashCode()) * 31) + this.f17728b.hashCode()) * 31) + this.f17729c.hashCode();
    }

    public String toString() {
        return "Route{" + this.f17729c + '}';
    }
}
