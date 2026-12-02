package p103L7;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;
import p174U3.AbstractC4759u;

/* renamed from: L7.a */
/* loaded from: classes3.dex */
public final class C2980a extends ProxySelector {

    /* renamed from: a */
    public static final C2980a f10734a = new C2980a();

    @Override // java.net.ProxySelector
    public final List select(URI uri) {
        if (uri != null) {
            return AbstractC4759u.m7871M(Proxy.NO_PROXY);
        }
        throw new IllegalArgumentException("uri must not be null");
    }

    @Override // java.net.ProxySelector
    public final void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
    }
}
