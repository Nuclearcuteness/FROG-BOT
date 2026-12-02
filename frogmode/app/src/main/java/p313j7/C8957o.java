package p313j7;

import p008B.AbstractC0203L;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p195W6.AbstractC5458y;
import p293h7.InterfaceC7659R0;

/* renamed from: j7.o */
/* loaded from: classes.dex */
public final class C8957o extends C8947e {

    /* renamed from: w */
    public final EnumC8943a f37519w;

    public C8957o(int i8, EnumC8943a enumC8943a) {
        super(i8);
        this.f37519w = enumC8943a;
        if (enumC8943a != EnumC8943a.f37468m) {
            if (i8 < 1) {
                throw new IllegalArgumentException(AbstractC0203L.m513n("Buffered channel capacity must be at least 1, but ", i8, " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + AbstractC5458y.m9035a(C8947e.class).m9017c() + " instead").toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b8, code lost:
    
        return r8;
     */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m14959K(Object obj, boolean z8) {
        EnumC8943a enumC8943a = EnumC8943a.f37470o;
        C0900B c0900b = C0900B.f3255a;
        if (this.f37519w == enumC8943a) {
            Object mo14943s = super.mo14943s(obj);
            return (!(mo14943s instanceof C8953k) || (mo14943s instanceof C8952j)) ? mo14943s : c0900b;
        }
        Object obj2 = AbstractC8949g.f37495d;
        C8955m c8955m = (C8955m) C8947e.f37485r.get(this);
        while (true) {
            long andIncrement = C8947e.f37481n.getAndIncrement(this);
            long j8 = 1152921504606846975L & andIncrement;
            boolean m14945v = m14945v(andIncrement, false);
            int i8 = AbstractC8949g.f37493b;
            long j9 = i8;
            long j10 = j8 / j9;
            int i9 = (int) (j8 % j9);
            if (c8955m.f43611o != j10) {
                C8955m m14915b = C8947e.m14915b(this, j10, c8955m);
                if (m14915b != null) {
                    c8955m = m14915b;
                } else if (m14945v) {
                    return new C8952j(m14942r());
                }
            }
            int m14917f = C8947e.m14917f(this, c8955m, i9, obj, j8, obj2, m14945v);
            if (m14917f == 0) {
                c8955m.m16313a();
                return c0900b;
            }
            if (m14917f == 1) {
                break;
            }
            if (m14917f != 2) {
                if (m14917f == 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (m14917f == 4) {
                    if (j8 < C8947e.f37482o.get(this)) {
                        c8955m.m16313a();
                    }
                    return new C8952j(m14942r());
                }
                if (m14917f == 5) {
                    c8955m.m16313a();
                }
            } else {
                if (m14945v) {
                    c8955m.m16335i();
                    return new C8952j(m14942r());
                }
                InterfaceC7659R0 interfaceC7659R0 = obj2 instanceof InterfaceC7659R0 ? (InterfaceC7659R0) obj2 : null;
                if (interfaceC7659R0 != null) {
                    interfaceC7659R0.mo13271a(c8955m, i9 + i8);
                }
                m14935k((c8955m.f43611o * j9) + i9);
            }
        }
    }

    @Override // p313j7.C8947e, p313j7.InterfaceC8963u
    /* renamed from: a */
    public final Object mo14928a(InterfaceC2717d interfaceC2717d, Object obj) {
        if (m14959K(obj, true) instanceof C8952j) {
            throw m14942r();
        }
        return C0900B.f3255a;
    }

    @Override // p313j7.C8947e, p313j7.InterfaceC8963u
    /* renamed from: s */
    public final Object mo14943s(Object obj) {
        return m14959K(obj, false);
    }

    @Override // p313j7.C8947e
    /* renamed from: y */
    public final boolean mo14948y() {
        return this.f37519w == EnumC8943a.f37469n;
    }
}
