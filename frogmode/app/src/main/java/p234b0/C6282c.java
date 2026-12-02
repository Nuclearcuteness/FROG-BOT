package p234b0;

import p042E7.C0943p;
import p050F6.AbstractC1138g;
import p214Z.InterfaceC5783d;
import p243c0.C6443a;

/* renamed from: b0.c */
/* loaded from: classes.dex */
public class C6282c extends AbstractC1138g implements InterfaceC5783d {

    /* renamed from: o */
    public static final C6282c f25442o = new C6282c(C6294o.f25464e, 0);

    /* renamed from: m */
    public final C6294o f25443m;

    /* renamed from: n */
    public final int f25444n;

    public C6282c(C6294o c6294o, int i8) {
        this.f25443m = c6294o;
        this.f25444n = i8;
    }

    @Override // p214Z.InterfaceC5783d
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C6284e builder() {
        return new C6284e(this);
    }

    /* renamed from: c */
    public final C6282c m10840c(Object obj, C6443a c6443a) {
        C0943p m10866u = this.f25443m.m10866u(obj, obj != null ? obj.hashCode() : 0, c6443a, 0);
        return m10866u == null ? this : new C6282c((C6294o) m10866u.f3376o, this.f25444n + m10866u.f3375n);
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f25443m.m10850d(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.f25443m.m10853g(obj != null ? obj.hashCode() : 0, obj, 0);
    }
}
