package p273f5;

import java.util.LinkedHashMap;
import p041E6.C0900B;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1149r;
import p050F6.C1134c;
import p093K6.InterfaceC2717d;
import p100L4.EnumC2904i2;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p119N6.C3208b;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p282g5.AbstractC7502h;
import p282g5.C7511q;
import p293h7.InterfaceC7631D;

/* renamed from: f5.D1 */
/* loaded from: classes3.dex */
public final class C7195D1 extends AbstractC3103i implements InterfaceC5044e {
    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7195D1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7195D1(2, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C3208b c3208b = EnumC2904i2.f10457s;
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(c3208b, 10));
        if (m2224c0 < 16) {
            m2224c0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
        C1134c c1134c = new C1134c(0, c3208b);
        while (c1134c.hasNext()) {
            Object next = c1134c.next();
            EnumC2904i2 enumC2904i2 = (EnumC2904i2) next;
            linkedHashMap.put(next, AbstractC7502h.m13019a(new C7511q(enumC2904i2.f10459n, enumC2904i2.f10460o, enumC2904i2.f10461p, enumC2904i2.f10462q, 48), null));
        }
        return linkedHashMap;
    }
}
