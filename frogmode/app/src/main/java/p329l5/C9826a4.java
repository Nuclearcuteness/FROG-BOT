package p329l5;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p193W4.C5274J;
import p193W4.C5359i2;
import p193W4.C5399s2;
import p193W4.C5411w;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;

/* renamed from: l5.a4 */
/* loaded from: classes3.dex */
public final class C9826a4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C5274J f41733q;

    /* renamed from: r */
    public final /* synthetic */ int f41734r;

    /* renamed from: s */
    public final /* synthetic */ C5359i2 f41735s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9826a4(C5274J c5274j, int i8, C5359i2 c5359i2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41733q = c5274j;
        this.f41734r = i8;
        this.f41735s = c5359i2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9826a4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9826a4(this.f41733q, this.f41734r, this.f41735s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        List m8791c = this.f41733q.m8791c();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : m8791c) {
            C5399s2 c5399s2 = (C5399s2) obj2;
            if (c5399s2.f21973a.f21844a == this.f41734r && AbstractC5444k.m9023c(c5399s2.f21974b.f21756b, this.f41735s.f21756b)) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj3 = arrayList.get(i9);
            i9++;
            arrayList2.add(((C5399s2) obj3).f21975c);
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i8 < size2) {
            Object obj4 = arrayList2.get(i8);
            i8++;
            if (hashSet.add(((C5411w) obj4).f22018b)) {
                arrayList3.add(obj4);
            }
        }
        return arrayList3;
    }
}
