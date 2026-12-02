package p125O4;

import java.util.LinkedHashMap;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0913l;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1149r;
import p050F6.C1119A;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p395t2.C10979b;
import p395t2.C10989l;

/* renamed from: O4.v0 */
/* loaded from: classes.dex */
public final class C3455v0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f12473q;

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3455v0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3455v0 c3455v0 = new C3455v0(2, interfaceC2717d);
        c3455v0.f12473q = obj;
        return c3455v0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [E6.l] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.LinkedHashMap, java.util.Map] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        ?? m7903z;
        C10989l c10989l;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        try {
            c10989l = C3467y0.f12562x;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (c10989l == null) {
            AbstractC5444k.m9032l("manager");
            throw null;
        }
        List list = c10989l.f46711m;
        AbstractC5444k.m9027g(list, "getCurrentDownloads(...)");
        List list2 = list;
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(list2, 10));
        if (m2224c0 < 16) {
            m2224c0 = 16;
        }
        m7903z = new LinkedHashMap(m2224c0);
        for (Object obj2 : list2) {
            m7903z.put(((C10979b) obj2).f46637a.f46720m, obj2);
        }
        return m7903z instanceof C0913l ? C1119A.f3913m : m7903z;
    }
}
