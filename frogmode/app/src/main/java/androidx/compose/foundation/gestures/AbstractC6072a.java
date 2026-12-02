package androidx.compose.foundation.gestures;

import p000A.C0013n;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p195W6.C5454u;
import p295i0.InterfaceC7738q;
import p350o0.C10333c;
import p415w.EnumC11677k0;
import p415w.InterfaceC11693s0;
import p432y.C11959K0;
import p432y.C12029n0;
import p432y.C12031o0;
import p432y.C12033p0;
import p432y.C12035q0;
import p432y.C12037r0;
import p432y.EnumC11999d0;
import p432y.InterfaceC11945D0;
import p432y.InterfaceC11990a0;
import p432y.InterfaceC11998d;

/* renamed from: androidx.compose.foundation.gestures.a */
/* loaded from: classes.dex */
public abstract class AbstractC6072a {

    /* renamed from: a */
    public static final C12031o0 f24368a = new C12031o0();

    /* renamed from: b */
    public static final C12029n0 f24369b = new C12029n0();

    /* renamed from: c */
    public static final C12033p0 f24370c = new C12033p0();

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m10187a(C11959K0 c11959k0, long j8, AbstractC3097c abstractC3097c) {
        C12035q0 c12035q0;
        int i8;
        C5454u c5454u;
        C11959K0 c11959k02;
        if (abstractC3097c instanceof C12035q0) {
            c12035q0 = (C12035q0) abstractC3097c;
            int i9 = c12035q0.f50791s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12035q0.f50791s = i9 - Integer.MIN_VALUE;
                Object obj = c12035q0.f50790r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12035q0.f50791s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c5454u = new C5454u();
                    EnumC11677k0 enumC11677k0 = EnumC11677k0.f49443m;
                    C12037r0 c12037r0 = new C12037r0(c11959k0, j8, c5454u, null);
                    c12035q0.f50788p = c11959k0;
                    c12035q0.f50789q = c5454u;
                    c12035q0.f50791s = 1;
                    if (c11959k0.m19194e(enumC11677k0, c12037r0, c12035q0) == enumC2975a) {
                        return enumC2975a;
                    }
                    c11959k02 = c11959k0;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C5454u c5454u2 = c12035q0.f50789q;
                    C11959K0 c11959k03 = c12035q0.f50788p;
                    AbstractC4759u.m7881Y(obj);
                    c5454u = c5454u2;
                    c11959k02 = c11959k03;
                }
                return new C10333c(c11959k02.m19196g(c5454u.f22110m));
            }
        }
        c12035q0 = new C12035q0(abstractC3097c);
        Object obj2 = c12035q0.f50790r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12035q0.f50791s;
        if (i8 != 0) {
        }
        return new C10333c(c11959k02.m19196g(c5454u.f22110m));
    }

    /* renamed from: b */
    public static final InterfaceC7738q m10188b(InterfaceC7738q interfaceC7738q, InterfaceC11945D0 interfaceC11945D0, EnumC11999d0 enumC11999d0, InterfaceC11693s0 interfaceC11693s0, boolean z8, boolean z9, InterfaceC11990a0 interfaceC11990a0, C0013n c0013n, InterfaceC11998d interfaceC11998d) {
        return interfaceC7738q.mo483j(new ScrollableElement(c0013n, interfaceC11693s0, interfaceC11998d, interfaceC11990a0, enumC11999d0, interfaceC11945D0, z8, z9));
    }
}
