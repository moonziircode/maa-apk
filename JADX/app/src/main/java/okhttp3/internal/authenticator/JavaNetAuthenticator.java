package okhttp3.internal.authenticator;

import java.io.IOException;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import kotlin.text.n;
import okhttp3.Address;
import okhttp3.Authenticator;
import okhttp3.Challenge;
import okhttp3.Credentials;
import okhttp3.Dns;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;

/* JADX INFO: renamed from: okhttp3.internal.a.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u001c\u0010\u000b\u001a\u00020\f*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lokhttp3/internal/authenticator/JavaNetAuthenticator;", "Lokhttp3/Authenticator;", "defaultDns", "Lokhttp3/Dns;", "(Lokhttp3/Dns;)V", "authenticate", "Lokhttp3/Request;", "route", "Lokhttp3/Route;", "response", "Lokhttp3/Response;", "connectToInetAddress", "Ljava/net/InetAddress;", "Ljava/net/Proxy;", "url", "Lokhttp3/HttpUrl;", "dns", "okhttp"}, k = 1, mv = {1, 4, 0})
public final class JavaNetAuthenticator implements Authenticator {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Dns f17780d;

    public JavaNetAuthenticator() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public JavaNetAuthenticator(Dns dns) {
        j.d(dns, "defaultDns");
        this.f17780d = dns;
    }

    public /* synthetic */ JavaNetAuthenticator(Dns dns, int i, g gVar) {
        this((i & 1) != 0 ? Dns.f18151a : dns);
    }

    @Override // okhttp3.Authenticator
    public Request a(Route route, Response response) throws IOException {
        Proxy f17728b;
        Dns f17680d;
        PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication;
        Address f17727a;
        j.d(response, "response");
        List<Challenge> listC = response.c();
        Request f17711b = response.getF17711b();
        HttpUrl f17695b = f17711b.getF17695b();
        boolean z = response.getCode() == 407;
        if (route == null || (f17728b = route.getF17728b()) == null) {
            f17728b = Proxy.NO_PROXY;
        }
        for (Challenge challenge : listC) {
            if (n.a("Basic", challenge.getF17775b(), true)) {
                if (route == null || (f17727a = route.getF17727a()) == null || (f17680d = f17727a.getF17680d()) == null) {
                    f17680d = this.f17780d;
                }
                if (z) {
                    SocketAddress socketAddressAddress = f17728b.address();
                    Objects.requireNonNull(socketAddressAddress, "null cannot be cast to non-null type java.net.InetSocketAddress");
                    InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                    String hostName = inetSocketAddress.getHostName();
                    j.b(f17728b, "proxy");
                    passwordAuthenticationRequestPasswordAuthentication = java.net.Authenticator.requestPasswordAuthentication(hostName, a(f17728b, f17695b, f17680d), inetSocketAddress.getPort(), f17695b.getF18174c(), challenge.a(), challenge.getF17775b(), f17695b.b(), Authenticator.RequestorType.PROXY);
                } else {
                    String f = f17695b.getF();
                    j.b(f17728b, "proxy");
                    passwordAuthenticationRequestPasswordAuthentication = java.net.Authenticator.requestPasswordAuthentication(f, a(f17728b, f17695b, f17680d), f17695b.getG(), f17695b.getF18174c(), challenge.a(), challenge.getF17775b(), f17695b.b(), Authenticator.RequestorType.SERVER);
                }
                if (passwordAuthenticationRequestPasswordAuthentication != null) {
                    String str = z ? "Proxy-Authorization" : "Authorization";
                    String userName = passwordAuthenticationRequestPasswordAuthentication.getUserName();
                    j.b(userName, "auth.userName");
                    char[] password = passwordAuthenticationRequestPasswordAuthentication.getPassword();
                    j.b(password, "auth.password");
                    return f17711b.b().a(str, Credentials.a(userName, new String(password), challenge.b())).a();
                }
            }
        }
        return null;
    }

    private final InetAddress a(Proxy proxy, HttpUrl httpUrl, Dns dns) throws IOException {
        Proxy.Type type = proxy.type();
        if (type != null && b.$EnumSwitchMapping$0[type.ordinal()] == 1) {
            return (InetAddress) kotlin.collections.j.d((List) dns.a(httpUrl.getF()));
        }
        SocketAddress socketAddressAddress = proxy.address();
        Objects.requireNonNull(socketAddressAddress, "null cannot be cast to non-null type java.net.InetSocketAddress");
        InetAddress address = ((InetSocketAddress) socketAddressAddress).getAddress();
        j.b(address, "(address() as InetSocketAddress).address");
        return address;
    }
}
