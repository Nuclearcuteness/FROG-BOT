package p085J7;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLSocket;
import p050F6.AbstractC1149r;
import p195W6.AbstractC5444k;
import p449z7.EnumC12471E;

/* renamed from: J7.j */
/* loaded from: classes3.dex */
public final class C1963j extends C1967n {

    /* renamed from: c */
    public final Method f7085c;

    /* renamed from: d */
    public final Method f7086d;

    /* renamed from: e */
    public final Method f7087e;

    /* renamed from: f */
    public final Class f7088f;

    /* renamed from: g */
    public final Class f7089g;

    public C1963j(Method method, Method method2, Method method3, Class cls, Class cls2) {
        this.f7085c = method;
        this.f7086d = method2;
        this.f7087e = method3;
        this.f7088f = cls;
        this.f7089g = cls2;
    }

    @Override // p085J7.C1967n
    /* renamed from: a */
    public final void mo4098a(SSLSocket sSLSocket) {
        try {
            this.f7087e.invoke(null, sSLSocket);
        } catch (IllegalAccessException e3) {
            throw new AssertionError("failed to remove ALPN", e3);
        } catch (InvocationTargetException e8) {
            throw new AssertionError("failed to remove ALPN", e8);
        }
    }

    @Override // p085J7.C1967n
    /* renamed from: d */
    public final void mo4032d(SSLSocket sSLSocket, String str, List list) {
        AbstractC5444k.m9028h(list, "protocols");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((EnumC12471E) obj) != EnumC12471E.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj2 = arrayList.get(i8);
            i8++;
            arrayList2.add(((EnumC12471E) obj2).f52578m);
        }
        try {
            this.f7085c.invoke(null, sSLSocket, Proxy.newProxyInstance(C1967n.class.getClassLoader(), new Class[]{this.f7088f, this.f7089g}, new C1962i(arrayList2)));
        } catch (IllegalAccessException e3) {
            throw new AssertionError("failed to set ALPN", e3);
        } catch (InvocationTargetException e8) {
            throw new AssertionError("failed to set ALPN", e8);
        }
    }

    @Override // p085J7.C1967n
    /* renamed from: f */
    public final String mo4033f(SSLSocket sSLSocket) {
        try {
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(this.f7086d.invoke(null, sSLSocket));
            AbstractC5444k.m9026f(invocationHandler, "null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");
            C1962i c1962i = (C1962i) invocationHandler;
            boolean z8 = c1962i.f7083b;
            if (!z8 && c1962i.f7084c == null) {
                C1967n.m4132j(this, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", 6);
                return null;
            }
            if (z8) {
                return null;
            }
            return c1962i.f7084c;
        } catch (IllegalAccessException e3) {
            throw new AssertionError("failed to get ALPN selected protocol", e3);
        } catch (InvocationTargetException e8) {
            throw new AssertionError("failed to get ALPN selected protocol", e8);
        }
    }
}
