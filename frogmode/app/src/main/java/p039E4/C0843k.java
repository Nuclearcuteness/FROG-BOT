package p039E4;

import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0913l;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;
import p446z4.EnumC12436d;

/* renamed from: E4.k */
/* loaded from: classes3.dex */
public final class C0843k extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Object f3004q;

    /* renamed from: r */
    public Object f3005r;

    /* renamed from: s */
    public int f3006s;

    /* renamed from: t */
    public /* synthetic */ Object f3007t;

    /* renamed from: u */
    public final /* synthetic */ EnumC12436d f3008u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0843k(EnumC12436d enumC12436d, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f3008u = enumC12436d;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0843k) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C0843k c0843k = new C0843k(this.f3008u, interfaceC2717d);
        c0843k.f3007t = obj;
        return c0843k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c1 A[Catch: all -> 0x0105, TryCatch #1 {all -> 0x0105, blocks: (B:11:0x00bd, B:13:0x00c1, B:14:0x00c6, B:17:0x00d6, B:18:0x00d7, B:20:0x00ff, B:23:0x0108, B:24:0x0109, B:30:0x010a, B:32:0x0110, B:42:0x006c, B:16:0x00c7), top: B:41:0x006c, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0110 A[Catch: all -> 0x0105, TRY_LEAVE, TryCatch #1 {all -> 0x0105, blocks: (B:11:0x00bd, B:13:0x00c1, B:14:0x00c6, B:17:0x00d6, B:18:0x00d7, B:20:0x00ff, B:23:0x0108, B:24:0x0109, B:30:0x010a, B:32:0x0110, B:42:0x006c, B:16:0x00c7), top: B:41:0x006c, inners: #2 }] */
    /* JADX WARN: Type inference failed for: r13v14, types: [E4.h, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [E4.h] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Enum, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r8v0, types: [E4.h] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC10723a interfaceC10723a;
        Object m7903z;
        InterfaceC10723a interfaceC10723a2;
        EnumC12436d enumC12436d;
        ?? r12;
        Throwable m1988a;
        int ordinal;
        C0837h c0837h;
        InterfaceC10723a interfaceC10723a3;
        C0837h c0837h2;
        InterfaceC10723a interfaceC10723a4;
        EnumC12436d enumC12436d2;
        EnumC12436d enumC12436d3;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        ?? r22 = this.f3006s;
        ?? r3 = 3;
        try {
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (r22 == 0) {
                AbstractC4759u.m7881Y(obj);
                InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f3007t;
                C10725c c10725c = C0853p.f3038e;
                EnumC12436d enumC12436d4 = this.f3008u;
                this.f3007t = interfaceC7631D;
                this.f3004q = c10725c;
                this.f3005r = enumC12436d4;
                this.f3006s = 1;
                if (c10725c.m17199d(this) != enumC2975a) {
                    interfaceC10723a = c10725c;
                    r22 = enumC12436d4;
                }
                return enumC2975a;
            }
            if (r22 != 1) {
                if (r22 == 2) {
                    C0837h c0837h3 = (C0837h) this.f3005r;
                    EnumC12436d enumC12436d5 = (EnumC12436d) this.f3004q;
                    InterfaceC10723a interfaceC10723a5 = (InterfaceC10723a) this.f3007t;
                    AbstractC4759u.m7881Y(obj);
                    c0837h = c0837h3;
                    enumC12436d2 = enumC12436d5;
                    interfaceC10723a3 = interfaceC10723a5;
                    m7903z = (C0837h) obj;
                    r12 = c0837h;
                    enumC12436d = enumC12436d2;
                    interfaceC10723a2 = interfaceC10723a3;
                    interfaceC10723a = interfaceC10723a2;
                    if (!(m7903z instanceof C0913l)) {
                    }
                    m1988a = C0914m.m1988a(m7903z);
                    if (m1988a != null) {
                    }
                    ((C10725c) interfaceC10723a).m17201f(null);
                    return C0900B.f3255a;
                }
                if (r22 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C0837h c0837h4 = (C0837h) this.f3005r;
                EnumC12436d enumC12436d6 = (EnumC12436d) this.f3004q;
                InterfaceC10723a interfaceC10723a6 = (InterfaceC10723a) this.f3007t;
                AbstractC4759u.m7881Y(obj);
                c0837h2 = c0837h4;
                enumC12436d3 = enumC12436d6;
                interfaceC10723a4 = interfaceC10723a6;
                m7903z = (C0837h) obj;
                r12 = c0837h2;
                enumC12436d = enumC12436d3;
                interfaceC10723a2 = interfaceC10723a4;
                interfaceC10723a = interfaceC10723a2;
                if (!(m7903z instanceof C0913l)) {
                    C0837h c0837h5 = (C0837h) m7903z;
                    synchronized (C0853p.f3034a) {
                        C0853p.f3043j = C0853p.f3043j.m1898f(r12, c0837h5);
                        C0853p.f3044k = C0853p.f3043j;
                        C0853p.m1912l();
                    }
                    C3057n0.f11008a.m5415e(enumC12436d.f52431m + " custom lists pushed outstanding=" + (!C0853p.f3043j.m1897e()));
                    if (!r12.equals(c0837h5)) {
                        C0812O.f2913a.m1868q(true);
                    }
                }
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    C3057n0.f11008a.m5419t(enumC12436d.f52431m.concat(" custom list push failed"), m1988a);
                }
                ((C10725c) interfaceC10723a).m17201f(null);
                return C0900B.f3255a;
            }
            EnumC12436d enumC12436d7 = (EnumC12436d) this.f3005r;
            interfaceC10723a = (InterfaceC10723a) this.f3004q;
            AbstractC4759u.m7881Y(obj);
            r22 = enumC12436d7;
            ?? r13 = C0853p.f3043j;
            if (!r13.m1897e()) {
                try {
                    ordinal = r22.ordinal();
                } catch (Throwable th2) {
                    enumC2975a = r13;
                    th = th2;
                    r3 = interfaceC10723a;
                    try {
                        m7903z = AbstractC4759u.m7903z(th);
                        r12 = enumC2975a;
                        enumC12436d = r22;
                        interfaceC10723a2 = r3;
                        interfaceC10723a = interfaceC10723a2;
                        if (!(m7903z instanceof C0913l)) {
                        }
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a != null) {
                        }
                        ((C10725c) interfaceC10723a).m17201f(null);
                        return C0900B.f3255a;
                    } catch (Throwable th3) {
                        th = th3;
                        interfaceC10723a = r3;
                        ((C10725c) interfaceC10723a).m17201f(null);
                        throw th;
                    }
                }
                if (ordinal == 0) {
                    C0853p c0853p = C0853p.f3034a;
                    this.f3007t = interfaceC10723a;
                    this.f3004q = r22;
                    this.f3005r = r13;
                    this.f3006s = 2;
                    Object m1904a = C0853p.m1904a(r13, this);
                    if (m1904a != enumC2975a) {
                        c0837h = r13;
                        obj = m1904a;
                        interfaceC10723a3 = interfaceC10723a;
                        enumC12436d2 = r22;
                        m7903z = (C0837h) obj;
                        r12 = c0837h;
                        enumC12436d = enumC12436d2;
                        interfaceC10723a2 = interfaceC10723a3;
                        interfaceC10723a = interfaceC10723a2;
                        if (!(m7903z instanceof C0913l)) {
                        }
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a != null) {
                        }
                    }
                } else {
                    if (ordinal != 1) {
                        throw new C0907f();
                    }
                    C0853p c0853p2 = C0853p.f3034a;
                    this.f3007t = interfaceC10723a;
                    this.f3004q = r22;
                    this.f3005r = r13;
                    this.f3006s = 3;
                    Object m1905b = C0853p.m1905b(r13, this);
                    if (m1905b != enumC2975a) {
                        c0837h2 = r13;
                        obj = m1905b;
                        interfaceC10723a4 = interfaceC10723a;
                        enumC12436d3 = r22;
                        m7903z = (C0837h) obj;
                        r12 = c0837h2;
                        enumC12436d = enumC12436d3;
                        interfaceC10723a2 = interfaceC10723a4;
                        interfaceC10723a = interfaceC10723a2;
                        if (!(m7903z instanceof C0913l)) {
                        }
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a != null) {
                        }
                    }
                }
                return enumC2975a;
            }
            ((C10725c) interfaceC10723a).m17201f(null);
            return C0900B.f3255a;
        } catch (Throwable th4) {
            th = th4;
            ((C10725c) interfaceC10723a).m17201f(null);
            throw th;
        }
    }
}
