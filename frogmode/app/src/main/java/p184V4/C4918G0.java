package p184V4;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p039E4.C0799B;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p176U5.AbstractC4802a;
import p186V6.InterfaceC5047h;
import p195W6.AbstractC5444k;

/* renamed from: V4.G0 */
/* loaded from: classes3.dex */
public final class C4918G0 extends AbstractC3103i implements InterfaceC5047h {

    /* renamed from: q */
    public final /* synthetic */ int f19712q;

    /* renamed from: r */
    public /* synthetic */ List f19713r;

    /* renamed from: s */
    public /* synthetic */ Map f19714s;

    /* renamed from: t */
    public /* synthetic */ boolean f19715t;

    /* renamed from: u */
    public /* synthetic */ long f19716u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4918G0() {
        super(5, null);
        this.f19712q = 1;
    }

    @Override // p186V6.InterfaceC5047h
    /* renamed from: b */
    public final Object mo8180b(Object obj, Object obj2, Object obj3, Object obj4, Serializable serializable) {
        int i8 = this.f19712q;
        List list = (List) obj;
        Map map = (Map) obj2;
        boolean booleanValue = ((Boolean) obj3).booleanValue();
        Number number = (Number) obj4;
        switch (i8) {
            case 0:
                long longValue = number.longValue();
                C4918G0 c4918g0 = new C4918G0(5, (InterfaceC2717d) serializable, 0);
                c4918g0.f19713r = list;
                c4918g0.f19714s = map;
                c4918g0.f19715t = booleanValue;
                c4918g0.f19716u = longValue;
                return c4918g0.mo5p(C0900B.f3255a);
            default:
                long longValue2 = number.longValue();
                C4918G0 c4918g02 = new C4918G0(5, (InterfaceC2717d) serializable, 1);
                c4918g02.f19713r = list;
                c4918g02.f19714s = map;
                c4918g02.f19715t = booleanValue;
                c4918g02.f19716u = longValue2;
                return c4918g02.mo5p(C0900B.f3255a);
        }
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        switch (this.f19712q) {
            case 0:
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                AbstractC4759u.m7881Y(obj);
                List list = this.f19713r;
                Map map = this.f19714s;
                boolean z8 = this.f19715t;
                long j8 = this.f19716u;
                if (!z8) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Long m7923E = AbstractC4802a.m7923E((C0799B) it.next(), map, j8);
                    if (m7923E != null) {
                        arrayList.add(m7923E);
                    }
                }
                return (Long) AbstractC1147p.m2313Y0(arrayList);
            default:
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                AbstractC4759u.m7881Y(obj);
                List list2 = this.f19713r;
                Map map2 = this.f19714s;
                boolean z9 = this.f19715t;
                long j9 = this.f19716u;
                if (!z9) {
                    return list2;
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    C0799B c0799b = (C0799B) obj2;
                    AbstractC5444k.m9028h(c0799b, "entry");
                    AbstractC5444k.m9028h(map2, "upcoming");
                    if (AbstractC4802a.m7923E(c0799b, map2, j9) == null) {
                        arrayList2.add(obj2);
                    }
                }
                return arrayList2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4918G0(int i8, InterfaceC2717d interfaceC2717d, int i9) {
        super(i8, interfaceC2717d);
        this.f19712q = i9;
    }
}
