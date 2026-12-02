package p001A0;

import p062H0.AbstractC1382g;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5445l;
import p244c1.C6462q;
import p293h7.InterfaceC7631D;

/* renamed from: A0.e */
/* loaded from: classes.dex */
public final class C0023e {

    /* renamed from: a */
    public C0026h f31a;

    /* renamed from: b */
    public AbstractC5445l f32b = new C0020b(0, this);

    /* renamed from: c */
    public InterfaceC7631D f33c;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m16a(long j8, long j9, AbstractC3097c abstractC3097c) {
        C0021c c0021c;
        int i8;
        long j10;
        if (abstractC3097c instanceof C0021c) {
            c0021c = (C0021c) abstractC3097c;
            int i9 = c0021c.f27r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c0021c.f27r = i9 - Integer.MIN_VALUE;
                C0021c c0021c2 = c0021c;
                Object obj = c0021c2.f25p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c0021c2.f27r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C0026h c0026h = this.f31a;
                    C0026h c0026h2 = null;
                    if (c0026h != null && c0026h.f31637y) {
                        c0026h2 = (C0026h) AbstractC1382g.m3007h(c0026h);
                    }
                    if (c0026h2 == null) {
                        j10 = 0;
                        return C6462q.m11157a(j10);
                    }
                    c0021c2.f27r = 1;
                    obj = c0026h2.mo13x(j8, j9, c0021c2);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                j10 = ((C6462q) obj).m11166j();
                return C6462q.m11157a(j10);
            }
        }
        c0021c = new C0021c(this, abstractC3097c);
        C0021c c0021c22 = c0021c;
        Object obj2 = c0021c22.f25p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c0021c22.f27r;
        if (i8 != 0) {
        }
        j10 = ((C6462q) obj2).m11166j();
        return C6462q.m11157a(j10);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m17b(long j8, AbstractC3097c abstractC3097c) {
        C0022d c0022d;
        int i8;
        long j9;
        if (abstractC3097c instanceof C0022d) {
            c0022d = (C0022d) abstractC3097c;
            int i9 = c0022d.f30r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c0022d.f30r = i9 - Integer.MIN_VALUE;
                Object obj = c0022d.f28p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c0022d.f30r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C0026h c0026h = this.f31a;
                    C0026h c0026h2 = null;
                    if (c0026h != null && c0026h.f31637y) {
                        c0026h2 = (C0026h) AbstractC1382g.m3007h(c0026h);
                    }
                    if (c0026h2 == null) {
                        j9 = 0;
                        return C6462q.m11157a(j9);
                    }
                    c0022d.f30r = 1;
                    obj = c0026h2.mo12h0(j8, c0022d);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                j9 = ((C6462q) obj).m11166j();
                return C6462q.m11157a(j9);
            }
        }
        c0022d = new C0022d(this, abstractC3097c);
        Object obj2 = c0022d.f28p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c0022d.f30r;
        if (i8 != 0) {
        }
        j9 = ((C6462q) obj2).m11166j();
        return C6462q.m11157a(j9);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [V6.a, W6.l] */
    /* renamed from: c */
    public final InterfaceC7631D m18c() {
        InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f32b.mo15a();
        if (interfaceC7631D != null) {
            return interfaceC7631D;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }
}
