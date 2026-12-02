package p397t5;

import p033D6.InterfaceC0639a;
import p390s5.InterfaceC10889a;

/* renamed from: t5.a */
/* loaded from: classes3.dex */
public final class C11134a implements InterfaceC0639a, InterfaceC10889a {

    /* renamed from: o */
    public static final Object f47410o = new Object();

    /* renamed from: m */
    public volatile InterfaceC11135b f47411m;

    /* renamed from: n */
    public volatile Object f47412n = f47410o;

    public C11134a(InterfaceC11135b interfaceC11135b) {
        this.f47411m = interfaceC11135b;
    }

    /* renamed from: a */
    public static InterfaceC0639a m18397a(InterfaceC11135b interfaceC11135b) {
        return interfaceC11135b instanceof C11134a ? interfaceC11135b : new C11134a(interfaceC11135b);
    }

    @Override // p033D6.InterfaceC0639a
    public final Object get() {
        Object obj;
        Object obj2 = this.f47412n;
        Object obj3 = f47410o;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f47412n;
                if (obj == obj3) {
                    obj = this.f47411m.get();
                    Object obj4 = this.f47412n;
                    if (obj4 != obj3 && obj4 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.f47412n = obj;
                    this.f47411m = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
