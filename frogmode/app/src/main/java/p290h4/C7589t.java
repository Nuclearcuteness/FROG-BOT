package p290h4;

import p041E6.C0900B;
import p041E6.C0907f;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p174U3.AbstractC4759u;
import p244c1.C6446a;
import p322k7.InterfaceC9519i;
import p333m0.AbstractC10102f;
import p389s4.C10879a;
import p389s4.C10880b;
import p389s4.C10883e;
import p389s4.C10886h;
import p443z1.AbstractC12334f0;
import p443z1.C12319W;
import p443z1.C12321Y;
import p443z1.C12331e;
import p443z1.C12336g0;
import p443z1.C12351s;

/* renamed from: h4.t */
/* loaded from: classes.dex */
public final class C7589t implements InterfaceC9519i {

    /* renamed from: m */
    public final /* synthetic */ int f31332m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC9519i f31333n;

    public /* synthetic */ C7589t(InterfaceC9519i interfaceC9519i, int i8) {
        this.f31332m = i8;
        this.f31333n = interfaceC9519i;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0099  */
    @Override // p322k7.InterfaceC9519i
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo2j(Object obj, InterfaceC2717d interfaceC2717d) {
        C7588s c7588s;
        int i8;
        C10886h c10886h;
        C12351s c12351s;
        int i9;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC9519i interfaceC9519i = this.f31333n;
        switch (this.f31332m) {
            case 0:
                if (interfaceC2717d instanceof C7588s) {
                    c7588s = (C7588s) interfaceC2717d;
                    int i10 = c7588s.f31330q;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c7588s.f31330q = i10 - Integer.MIN_VALUE;
                        Object obj2 = c7588s.f31329p;
                        EnumC2975a enumC2975a = EnumC2975a.f10724m;
                        i8 = c7588s.f31330q;
                        if (i8 == 0) {
                            if (i8 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC4759u.m7881Y(obj2);
                            return c0900b;
                        }
                        AbstractC4759u.m7881Y(obj2);
                        long j8 = ((C6446a) obj).f25979a;
                        C10883e c10883e = AbstractC7569D.f31270b;
                        if (C6446a.m11064k(j8)) {
                            c10886h = null;
                        } else {
                            boolean m11057d = C6446a.m11057d(j8);
                            AbstractC10102f abstractC10102f = C10880b.f46282j;
                            AbstractC10102f c10879a = m11057d ? new C10879a(C6446a.m11061h(j8)) : abstractC10102f;
                            if (C6446a.m11056c(j8)) {
                                abstractC10102f = new C10879a(C6446a.m11060g(j8));
                            }
                            c10886h = new C10886h(c10879a, abstractC10102f);
                        }
                        if (c10886h == null) {
                            return c0900b;
                        }
                        c7588s.f31330q = 1;
                        return interfaceC9519i.mo2j(c10886h, c7588s) == enumC2975a ? enumC2975a : c0900b;
                    }
                }
                c7588s = new C7588s(this, interfaceC2717d);
                Object obj22 = c7588s.f31329p;
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                i8 = c7588s.f31330q;
                if (i8 == 0) {
                }
            default:
                if (interfaceC2717d instanceof C12351s) {
                    c12351s = (C12351s) interfaceC2717d;
                    int i11 = c12351s.f52150q;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c12351s.f52150q = i11 - Integer.MIN_VALUE;
                        Object obj3 = c12351s.f52149p;
                        EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
                        i9 = c12351s.f52150q;
                        if (i9 == 0) {
                            if (i9 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC4759u.m7881Y(obj3);
                            return c0900b;
                        }
                        AbstractC4759u.m7881Y(obj3);
                        AbstractC12334f0 abstractC12334f0 = (AbstractC12334f0) obj;
                        if (abstractC12334f0 instanceof C12321Y) {
                            throw ((C12321Y) abstractC12334f0).f52070b;
                        }
                        if (abstractC12334f0 instanceof C12331e) {
                            Object obj4 = ((C12331e) abstractC12334f0).f52090b;
                            c12351s.f52150q = 1;
                            return interfaceC9519i.mo2j(obj4, c12351s) == enumC2975a3 ? enumC2975a3 : c0900b;
                        }
                        if (abstractC12334f0 instanceof C12319W ? true : abstractC12334f0 instanceof C12336g0) {
                            throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        }
                        throw new C0907f();
                    }
                }
                c12351s = new C12351s(this, interfaceC2717d);
                Object obj32 = c12351s.f52149p;
                EnumC2975a enumC2975a32 = EnumC2975a.f10724m;
                i9 = c12351s.f52150q;
                if (i9 == 0) {
                }
        }
    }
}
