package p329l5;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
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
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p304j$.time.Instant;
import p304j$.time.LocalDate;
import p320k5.C9132P2;
import p320k5.C9150R3;
import p320k5.C9352m4;
import p349o.AbstractC10303E;

/* renamed from: l5.I4 */
/* loaded from: classes3.dex */
public final class C9665I4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ List f40791q;

    /* renamed from: r */
    public final /* synthetic */ LocalDate f40792r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9665I4(List list, LocalDate localDate, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40791q = list;
        this.f40792r = localDate;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9665I4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9665I4(this.f40791q, this.f40792r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        List list = this.f40791q;
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(list, 10));
        if (m2224c0 < 16) {
            m2224c0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
        for (Object obj2 : list) {
            LocalDate localDate = this.f40792r;
            AbstractC5444k.m9025e(localDate);
            linkedHashMap.put(AbstractC9674J4.m15910h((C9150R3) obj2, localDate, null), obj2);
        }
        List m15908f = AbstractC9674J4.m15908f(Instant.now().getEpochSecond(), AbstractC1147p.m2332r1(linkedHashMap.keySet()));
        ArrayList arrayList = new ArrayList();
        Iterator it = m15908f.iterator();
        while (it.hasNext()) {
            C9150R3 c9150r3 = (C9150R3) linkedHashMap.get((C9765T6) it.next());
            if (c9150r3 != null) {
                arrayList.add(c9150r3);
            }
        }
        LinkedHashMap m15576D = C9352m4.f39410a.m15576D(true, arrayList);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj3 = arrayList.get(i9);
            i9++;
            C9132P2 c9132p2 = (C9132P2) m15576D.get((C9150R3) obj3);
            if (c9132p2 != null) {
                arrayList2.add(c9132p2);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i8 < size2) {
            Object obj4 = arrayList2.get(i8);
            i8++;
            if (AbstractC10303E.m16444H(((C9132P2) obj4).f38350a, hashSet)) {
                arrayList3.add(obj4);
            }
        }
        return arrayList3;
    }
}
