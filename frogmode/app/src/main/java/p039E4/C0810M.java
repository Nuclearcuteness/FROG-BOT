package p039E4;

import java.util.LinkedHashSet;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;
import p414v7.C11561E;
import p442z0.AbstractC12295c;
import p446z4.EnumC12436d;

/* renamed from: E4.M */
/* loaded from: classes3.dex */
public final class C0810M extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Object f2903q;

    /* renamed from: r */
    public Object f2904r;

    /* renamed from: s */
    public C0854p0 f2905s;

    /* renamed from: t */
    public boolean f2906t;

    /* renamed from: u */
    public int f2907u;

    /* renamed from: v */
    public /* synthetic */ Object f2908v;

    /* renamed from: w */
    public final /* synthetic */ EnumC12436d f2909w;

    /* renamed from: x */
    public final /* synthetic */ C0854p0 f2910x;

    /* renamed from: y */
    public final /* synthetic */ boolean f2911y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0810M(EnumC12436d enumC12436d, C0854p0 c0854p0, boolean z8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f2909w = enumC12436d;
        this.f2910x = c0854p0;
        this.f2911y = z8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0810M) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C0810M c0810m = new C0810M(this.f2909w, this.f2910x, this.f2911y, interfaceC2717d);
        c0810m.f2908v = obj;
        return c0810m;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|1|(1:(1:(10:5|6|7|8|9|(1:11)|12|(3:14|(1:16)(1:24)|17)|25|26)(2:31|32))(1:33))(3:42|(1:44)|37)|34|35|(8:38|8|9|(0)|12|(0)|25|26)|37|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0088, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0082, code lost:
    
        r3 = r11;
        r11 = r0;
        r0 = r1;
        r1 = r6;
        r6 = r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0092 A[Catch: all -> 0x00a9, TryCatch #2 {all -> 0x00a9, blocks: (B:9:0x008e, B:11:0x0092, B:12:0x00ab, B:14:0x00b1, B:17:0x00de, B:24:0x00d1, B:30:0x008a), top: B:29:0x008a }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00b1 A[Catch: all -> 0x00a9, TryCatch #2 {all -> 0x00a9, blocks: (B:9:0x008e, B:11:0x0092, B:12:0x00ab, B:14:0x00b1, B:17:0x00de, B:24:0x00d1, B:30:0x008a), top: B:29:0x008a }] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC12436d enumC12436d;
        C0854p0 c0854p0;
        InterfaceC10723a interfaceC10723a;
        boolean z8;
        EnumC12436d enumC12436d2;
        boolean z9;
        C0854p0 c0854p02;
        InterfaceC10723a interfaceC10723a2;
        Object m7903z;
        Throwable m1988a;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f2907u;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f2908v;
            C10725c c10725c = C0812O.f2918f;
            this.f2908v = interfaceC7631D;
            this.f2903q = c10725c;
            enumC12436d = this.f2909w;
            this.f2904r = enumC12436d;
            c0854p0 = this.f2910x;
            this.f2905s = c0854p0;
            boolean z10 = this.f2911y;
            this.f2906t = z10;
            this.f2907u = 1;
            if (c10725c.m17199d(this) != enumC2975a) {
                interfaceC10723a = c10725c;
                z8 = z10;
            }
            return enumC2975a;
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z9 = this.f2906t;
            c0854p02 = (C0854p0) this.f2904r;
            enumC12436d2 = (EnumC12436d) this.f2903q;
            interfaceC10723a2 = (InterfaceC10723a) this.f2908v;
            try {
                AbstractC4759u.m7881Y(obj);
                m7903z = c0900b;
            } catch (Throwable th) {
                Throwable th2 = th;
                try {
                    m7903z = AbstractC4759u.m7903z(th2);
                    if (!(m7903z instanceof C0913l)) {
                    }
                    m1988a = C0914m.m1988a(m7903z);
                    if (m1988a != null) {
                    }
                    ((C10725c) interfaceC10723a2).m17201f(null);
                    return c0900b;
                } catch (Throwable th3) {
                    ((C10725c) interfaceC10723a2).m17201f(null);
                    throw th3;
                }
            }
            if (!(m7903z instanceof C0913l)) {
                C0812O c0812o = C0812O.f2913a;
                C0812O.m1845a(AbstractC12295c.m19518M(new Integer(c0854p02.f3045a)));
                c0812o.m1868q(true);
            }
            m1988a = C0914m.m1988a(m7903z);
            if (m1988a != null) {
                C0812O c0812o2 = C0812O.f2913a;
                LinkedHashSet m2242U = AbstractC1130L.m2242U(C0812O.f2930r, AbstractC12295c.m19518M(new Integer(c0854p02.f3045a)));
                if (!m2242U.equals(C0812O.f2930r)) {
                    C0812O.f2930r = m2242U;
                    C0812O.m1858n("pending_saved_sync", AbstractC1147p.m2332r1(m2242U), C11561E.f49173a);
                }
                C3057n0.f11008a.m5419t(enumC12436d2.f52431m + " saved sync failed id=" + c0854p02.f3045a + " saved=" + z9, m1988a);
            }
            ((C10725c) interfaceC10723a2).m17201f(null);
            return c0900b;
        }
        z8 = this.f2906t;
        c0854p0 = this.f2905s;
        EnumC12436d enumC12436d3 = (EnumC12436d) this.f2904r;
        interfaceC10723a = (InterfaceC10723a) this.f2903q;
        AbstractC4759u.m7881Y(obj);
        enumC12436d = enumC12436d3;
        C0812O c0812o3 = C0812O.f2913a;
        int i9 = c0854p0.f3045a;
        this.f2908v = interfaceC10723a;
        this.f2903q = enumC12436d;
        this.f2904r = c0854p0;
        this.f2905s = null;
        this.f2906t = z8;
        this.f2907u = 2;
        if (C0812O.m1846b(enumC12436d, i9, z8, this) != enumC2975a) {
            enumC12436d2 = enumC12436d;
            z9 = z8;
            c0854p02 = c0854p0;
            interfaceC10723a2 = interfaceC10723a;
            m7903z = c0900b;
            if (!(m7903z instanceof C0913l)) {
            }
            m1988a = C0914m.m1988a(m7903z);
            if (m1988a != null) {
            }
            ((C10725c) interfaceC10723a2).m17201f(null);
            return c0900b;
        }
        return enumC2975a;
    }
}
