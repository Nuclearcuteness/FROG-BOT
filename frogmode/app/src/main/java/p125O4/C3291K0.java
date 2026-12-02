package p125O4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p174U3.AbstractC4759u;
import p210Y3.C5745b;
import p213Y6.AbstractC5779a;
import p247c4.C6509r;
import p247c4.C6511t;
import p272f4.C7179h;
import p290h4.AbstractC7569D;
import p290h4.C7582m;
import p322k7.C9489L;
import p322k7.InterfaceC9519i;
import p333m0.AbstractC10102f;
import p350o0.C10336f;
import p389s4.C10879a;
import p389s4.C10880b;
import p389s4.C10883e;
import p389s4.C10886h;

/* renamed from: O4.K0 */
/* loaded from: classes3.dex */
public final class C3291K0 implements InterfaceC9519i {

    /* renamed from: m */
    public final /* synthetic */ int f11840m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC9519i f11841n;

    public C3291K0(InterfaceC9519i interfaceC9519i) {
        this.f11840m = 0;
        C3355a1 c3355a1 = C3355a1.f12085a;
        this.f11841n = interfaceC9519i;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0152  */
    @Override // p322k7.InterfaceC9519i
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo2j(Object obj, InterfaceC2717d interfaceC2717d) {
        C3287J0 c3287j0;
        int i8;
        C6511t c6511t;
        int i9;
        C7179h c7179h;
        int i10;
        C7582m c7582m;
        int i11;
        C10886h c10886h;
        C9489L c9489l;
        int i12;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC9519i interfaceC9519i = this.f11841n;
        switch (this.f11840m) {
            case 0:
                if (interfaceC2717d instanceof C3287J0) {
                    c3287j0 = (C3287J0) interfaceC2717d;
                    int i13 = c3287j0.f11835q;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        c3287j0.f11835q = i13 - Integer.MIN_VALUE;
                        Object obj2 = c3287j0.f11834p;
                        EnumC2975a enumC2975a = EnumC2975a.f10724m;
                        i8 = c3287j0.f11835q;
                        if (i8 == 0) {
                            if (i8 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC4759u.m7881Y(obj2);
                            return c0900b;
                        }
                        AbstractC4759u.m7881Y(obj2);
                        C3355a1 c3355a1 = C3355a1.f12085a;
                        Boolean valueOf = Boolean.valueOf(C3355a1.m5977k((List) obj));
                        c3287j0.f11835q = 1;
                        return interfaceC9519i.mo2j(valueOf, c3287j0) == enumC2975a ? enumC2975a : c0900b;
                    }
                }
                c3287j0 = new C3287J0(this, interfaceC2717d);
                Object obj22 = c3287j0.f11834p;
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                i8 = c3287j0.f11835q;
                if (i8 == 0) {
                }
            case 1:
                if (interfaceC2717d instanceof C6511t) {
                    c6511t = (C6511t) interfaceC2717d;
                    int i14 = c6511t.f26299q;
                    if ((i14 & Integer.MIN_VALUE) != 0) {
                        c6511t.f26299q = i14 - Integer.MIN_VALUE;
                        Object obj3 = c6511t.f26298p;
                        EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
                        i9 = c6511t.f26299q;
                        if (i9 == 0) {
                            if (i9 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC4759u.m7881Y(obj3);
                            return c0900b;
                        }
                        AbstractC4759u.m7881Y(obj3);
                        List list = (List) obj;
                        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((C6509r) it.next()).m11391a());
                        }
                        c6511t.f26299q = 1;
                        return interfaceC9519i.mo2j(arrayList, c6511t) == enumC2975a3 ? enumC2975a3 : c0900b;
                    }
                }
                c6511t = new C6511t(this, interfaceC2717d);
                Object obj32 = c6511t.f26298p;
                EnumC2975a enumC2975a32 = EnumC2975a.f10724m;
                i9 = c6511t.f26299q;
                if (i9 == 0) {
                }
            case 2:
                if (interfaceC2717d instanceof C7179h) {
                    c7179h = (C7179h) interfaceC2717d;
                    int i15 = c7179h.f28889q;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        c7179h.f28889q = i15 - Integer.MIN_VALUE;
                        Object obj4 = c7179h.f28888p;
                        EnumC2975a enumC2975a4 = EnumC2975a.f10724m;
                        i10 = c7179h.f28889q;
                        if (i10 == 0) {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC4759u.m7881Y(obj4);
                            return c0900b;
                        }
                        AbstractC4759u.m7881Y(obj4);
                        if (!(obj instanceof C5745b)) {
                            return c0900b;
                        }
                        c7179h.f28889q = 1;
                        return interfaceC9519i.mo2j(obj, c7179h) == enumC2975a4 ? enumC2975a4 : c0900b;
                    }
                }
                c7179h = new C7179h(this, interfaceC2717d);
                Object obj42 = c7179h.f28888p;
                EnumC2975a enumC2975a42 = EnumC2975a.f10724m;
                i10 = c7179h.f28889q;
                if (i10 == 0) {
                }
            case 3:
                if (interfaceC2717d instanceof C7582m) {
                    c7582m = (C7582m) interfaceC2717d;
                    int i16 = c7582m.f31304q;
                    if ((i16 & Integer.MIN_VALUE) != 0) {
                        c7582m.f31304q = i16 - Integer.MIN_VALUE;
                        Object obj5 = c7582m.f31303p;
                        EnumC2975a enumC2975a5 = EnumC2975a.f10724m;
                        i11 = c7582m.f31304q;
                        if (i11 == 0) {
                            if (i11 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC4759u.m7881Y(obj5);
                            return c0900b;
                        }
                        AbstractC4759u.m7881Y(obj5);
                        long j8 = ((C10336f) obj).f44147a;
                        if (j8 == 9205357640488583168L) {
                            c10886h = C10886h.f46292c;
                        } else {
                            C10883e c10883e = AbstractC7569D.f31270b;
                            if (C10336f.m16555e(j8) < 0.5d || C10336f.m16552b(j8) < 0.5d) {
                                c10886h = null;
                            } else {
                                float m16555e = C10336f.m16555e(j8);
                                boolean isInfinite = Float.isInfinite(m16555e);
                                AbstractC10102f abstractC10102f = C10880b.f46282j;
                                AbstractC10102f c10879a = (isInfinite || Float.isNaN(m16555e)) ? abstractC10102f : new C10879a(AbstractC5779a.m9570M(C10336f.m16555e(j8)));
                                float m16552b = C10336f.m16552b(j8);
                                if (!Float.isInfinite(m16552b) && !Float.isNaN(m16552b)) {
                                    abstractC10102f = new C10879a(AbstractC5779a.m9570M(C10336f.m16552b(j8)));
                                }
                                c10886h = new C10886h(c10879a, abstractC10102f);
                            }
                        }
                        if (c10886h == null) {
                            return c0900b;
                        }
                        c7582m.f31304q = 1;
                        return interfaceC9519i.mo2j(c10886h, c7582m) == enumC2975a5 ? enumC2975a5 : c0900b;
                    }
                }
                c7582m = new C7582m(this, interfaceC2717d);
                Object obj52 = c7582m.f31303p;
                EnumC2975a enumC2975a52 = EnumC2975a.f10724m;
                i11 = c7582m.f31304q;
                if (i11 == 0) {
                }
                break;
            default:
                if (interfaceC2717d instanceof C9489L) {
                    c9489l = (C9489L) interfaceC2717d;
                    int i17 = c9489l.f40047q;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        c9489l.f40047q = i17 - Integer.MIN_VALUE;
                        Object obj6 = c9489l.f40046p;
                        EnumC2975a enumC2975a6 = EnumC2975a.f10724m;
                        i12 = c9489l.f40047q;
                        if (i12 == 0) {
                            if (i12 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC4759u.m7881Y(obj6);
                            return c0900b;
                        }
                        AbstractC4759u.m7881Y(obj6);
                        if (obj == null) {
                            return c0900b;
                        }
                        c9489l.f40047q = 1;
                        return interfaceC9519i.mo2j(obj, c9489l) == enumC2975a6 ? enumC2975a6 : c0900b;
                    }
                }
                c9489l = new C9489L(this, interfaceC2717d);
                Object obj62 = c9489l.f40046p;
                EnumC2975a enumC2975a62 = EnumC2975a.f10724m;
                i12 = c9489l.f40047q;
                if (i12 == 0) {
                }
        }
    }

    public /* synthetic */ C3291K0(InterfaceC9519i interfaceC9519i, int i8) {
        this.f11840m = i8;
        this.f11841n = interfaceC9519i;
    }
}
