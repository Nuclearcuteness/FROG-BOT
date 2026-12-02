package p437y4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1149r;
import p091K4.C2064F0;
import p091K4.C2078G0;
import p091K4.C2379c1;
import p091K4.C2644v0;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p304j$.time.LocalDate;

/* renamed from: y4.J */
/* loaded from: classes3.dex */
public final class C12142J extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public final /* synthetic */ int f51216q;

    /* renamed from: r */
    public int f51217r;

    /* renamed from: s */
    public final /* synthetic */ C12221l1 f51218s;

    /* renamed from: t */
    public final /* synthetic */ List f51219t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C12142J(C12221l1 c12221l1, List list, InterfaceC2717d interfaceC2717d, int i8) {
        super(1, interfaceC2717d);
        this.f51216q = i8;
        this.f51218s = c12221l1;
        this.f51219t = list;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC2717d interfaceC2717d = (InterfaceC2717d) obj;
        switch (this.f51216q) {
            case 0:
                return new C12142J(this.f51218s, this.f51219t, interfaceC2717d, 0).mo5p(C0900B.f3255a);
            case 1:
                return new C12142J(this.f51218s, this.f51219t, interfaceC2717d, 1).mo5p(C0900B.f3255a);
            case 2:
                return new C12142J(this.f51218s, this.f51219t, interfaceC2717d, 2).mo5p(C0900B.f3255a);
            default:
                return new C12142J(this.f51218s, this.f51219t, interfaceC2717d, 3).mo5p(C0900B.f3255a);
        }
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        switch (this.f51216q) {
            case 0:
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                int i8 = this.f51217r;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C2379c1 c2379c1 = this.f51218s.f51588a;
                List list = this.f51219t;
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(C12221l1.m19398l((LocalDate) it.next()));
                }
                this.f51217r = 1;
                Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2644v0(c2379c1, null, arrayList), this);
                return m13216H == enumC2975a ? enumC2975a : m13216H;
            case 1:
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                int i9 = this.f51217r;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C2379c1 c2379c12 = this.f51218s.f51588a;
                this.f51217r = 1;
                Object m13216H2 = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2064F0(c2379c12, this.f51219t, null), this);
                return m13216H2 == enumC2975a2 ? enumC2975a2 : m13216H2;
            case 2:
                EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
                int i10 = this.f51217r;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C2379c1 c2379c13 = this.f51218s.f51588a;
                this.f51217r = 1;
                Object m13216H3 = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2078G0(c2379c13, this.f51219t, null), this);
                return m13216H3 == enumC2975a3 ? enumC2975a3 : m13216H3;
            default:
                EnumC2975a enumC2975a4 = EnumC2975a.f10724m;
                int i11 = this.f51217r;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C2379c1 c2379c14 = this.f51218s.f51588a;
                this.f51217r = 1;
                Object m13216H4 = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2064F0(c2379c14, this.f51219t, null), this);
                return m13216H4 == enumC2975a4 ? enumC2975a4 : m13216H4;
        }
    }
}
