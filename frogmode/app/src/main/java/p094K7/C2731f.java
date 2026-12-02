package p094K7;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;
import p002A1.C0027a;
import p085J7.AbstractC1965l;
import p085J7.C1956c;
import p085J7.C1967n;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;

/* renamed from: K7.f */
/* loaded from: classes.dex */
public class C2731f implements InterfaceC2739n {

    /* renamed from: f */
    public static final C2730e f9714f = new C2730e();

    /* renamed from: a */
    public final Class f9715a;

    /* renamed from: b */
    public final Method f9716b;

    /* renamed from: c */
    public final Method f9717c;

    /* renamed from: d */
    public final Method f9718d;

    /* renamed from: e */
    public final Method f9719e;

    public C2731f(Class cls) {
        this.f9715a = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        AbstractC5444k.m9027g(declaredMethod, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
        this.f9716b = declaredMethod;
        this.f9717c = cls.getMethod("setHostname", String.class);
        this.f9718d = cls.getMethod("getAlpnSelectedProtocol", null);
        this.f9719e = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // p094K7.InterfaceC2739n
    /* renamed from: a */
    public final boolean mo4916a(SSLSocket sSLSocket) {
        return this.f9715a.isInstance(sSLSocket);
    }

    @Override // p094K7.InterfaceC2739n
    /* renamed from: b */
    public final String mo4917b(SSLSocket sSLSocket) {
        if (this.f9715a.isInstance(sSLSocket)) {
            try {
                byte[] bArr = (byte[]) this.f9718d.invoke(sSLSocket, null);
                if (bArr != null) {
                    return new String(bArr, AbstractC7034a.f28352a);
                }
            } catch (IllegalAccessException e3) {
                throw new AssertionError(e3);
            } catch (InvocationTargetException e8) {
                Throwable cause = e8.getCause();
                if (!(cause instanceof NullPointerException) || !AbstractC5444k.m9023c(((NullPointerException) cause).getMessage(), "ssl == null")) {
                    throw new AssertionError(e8);
                }
            }
        }
        return null;
    }

    @Override // p094K7.InterfaceC2739n
    /* renamed from: c */
    public final boolean mo4918c() {
        boolean z8 = C1956c.f7063e;
        return AbstractC1965l.m4102D();
    }

    @Override // p094K7.InterfaceC2739n
    /* renamed from: d */
    public final void mo4919d(SSLSocket sSLSocket, String str, List list) {
        AbstractC5444k.m9028h(list, "protocols");
        if (this.f9715a.isInstance(sSLSocket)) {
            try {
                this.f9716b.invoke(sSLSocket, Boolean.TRUE);
                if (str != null) {
                    this.f9717c.invoke(sSLSocket, str);
                }
                Method method = this.f9719e;
                C1967n c1967n = C1967n.f7104a;
                method.invoke(sSLSocket, C0027a.m27g(list));
            } catch (IllegalAccessException e3) {
                throw new AssertionError(e3);
            } catch (InvocationTargetException e8) {
                throw new AssertionError(e8);
            }
        }
    }
}
