package p320k5;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p349o.AbstractC10303E;

/* renamed from: k5.M1 */
/* loaded from: classes3.dex */
public final class C9104M1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C9193W1 f38218q;

    /* renamed from: r */
    public final /* synthetic */ List f38219r;

    /* renamed from: s */
    public final /* synthetic */ C9199W7 f38220s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9104M1(C9193W1 c9193w1, List list, C9199W7 c9199w7, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38218q = c9193w1;
        this.f38219r = list;
        this.f38220s = c9199w7;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C9104M1 c9104m1 = (C9104M1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c9104m1.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9104M1(this.f38218q, this.f38219r, this.f38220s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C9193W1 c9193w1 = this.f38218q;
        EnumC9062H4 enumC9062H4 = c9193w1.f38727a;
        EnumC9062H4 enumC9062H42 = EnumC9062H4.f37942w;
        C9199W7 c9199w7 = this.f38220s;
        if (enumC9062H4 == enumC9062H42) {
            List list = this.f38219r;
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (AbstractC10303E.m16444H(((C9132P2) obj2).f38350a, hashSet)) {
                    arrayList.add(obj2);
                }
            }
            c9193w1.f38730d.setValue(AbstractC1147p.m2326l1(arrayList, 600));
            List m15346n = c9193w1.m15346n();
            int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(m15346n, 10));
            if (m2224c0 < 16) {
                m2224c0 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
            for (Object obj3 : m15346n) {
                linkedHashMap.put(new Integer(((C9132P2) obj3).f38350a), obj3);
            }
            c9193w1.f38731e.setValue(linkedHashMap);
            c9193w1.f38719D.setValue(c9193w1.m15344k(c9193w1.m15346n()));
            c9193w1.f38720E = C9193W1.m15337l(c9193w1.m15346n());
        } else {
            C9193W1.m15330a(c9193w1, c9199w7.f38779e);
        }
        if (!c9199w7.f38779e.isEmpty()) {
            if (c9193w1.f38727a == EnumC9062H4.f37942w) {
                c9199w7 = null;
            }
            c9193w1.f38717B.setValue(c9199w7);
        }
        c9193w1.f38716A.setValue(null);
        return C0900B.f3255a;
    }
}
