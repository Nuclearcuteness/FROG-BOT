package p035E;

import java.util.LinkedHashMap;
import p004A3.C0126S;
import p004A3.C0149w;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p261e0.C6928a;
import p268f0.InterfaceC7061c;

/* renamed from: E.M */
/* loaded from: classes.dex */
public final class C0656M {

    /* renamed from: a */
    public final InterfaceC7061c f2330a;

    /* renamed from: b */
    public final C0126S f2331b;

    /* renamed from: c */
    public final LinkedHashMap f2332c = new LinkedHashMap();

    public C0656M(InterfaceC7061c interfaceC7061c, C0126S c0126s) {
        this.f2330a = interfaceC7061c;
        this.f2331b = c0126s;
    }

    /* renamed from: a */
    public final InterfaceC5044e m1529a(Object obj, int i8, Object obj2) {
        LinkedHashMap linkedHashMap = this.f2332c;
        C0655L c0655l = (C0655L) linkedHashMap.get(obj);
        if (c0655l != null && c0655l.f2327c == i8 && AbstractC5444k.m9023c(c0655l.f2326b, obj2)) {
            C6928a c6928a = c0655l.f2328d;
            if (c6928a != null) {
                return c6928a;
            }
            C6928a c6928a2 = new C6928a(new C0149w(c0655l.f2329e, 4, c0655l), true, 1403994769);
            c0655l.f2328d = c6928a2;
            return c6928a2;
        }
        C0655L c0655l2 = new C0655L(this, i8, obj, obj2);
        linkedHashMap.put(obj, c0655l2);
        C6928a c6928a3 = c0655l2.f2328d;
        if (c6928a3 != null) {
            return c6928a3;
        }
        C6928a c6928a4 = new C6928a(new C0149w(this, 4, c0655l2), true, 1403994769);
        c0655l2.f2328d = c6928a4;
        return c6928a4;
    }

    /* renamed from: b */
    public final Object m1530b(Object obj) {
        if (obj == null) {
            return null;
        }
        C0655L c0655l = (C0655L) this.f2332c.get(obj);
        if (c0655l != null) {
            return c0655l.f2326b;
        }
        InterfaceC0658O interfaceC0658O = (InterfaceC0658O) this.f2331b.mo15a();
        int mo991b = interfaceC0658O.mo991b(obj);
        if (mo991b != -1) {
            return interfaceC0658O.mo993d(mo991b);
        }
        return null;
    }
}
