package androidx.compose.material3.internal;

import p041E6.C0900B;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p111M6.AbstractC3103i;
import p170U.C4620g;
import p170U.C4621h;
import p170U.C4625l;
import p170U.C4632s;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p295i0.InterfaceC7738q;
import p415w.EnumC11677k0;

/* renamed from: androidx.compose.material3.internal.a */
/* loaded from: classes3.dex */
public abstract class AbstractC6091a {
    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|23|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m10249a(InterfaceC5040a interfaceC5040a, InterfaceC5044e interfaceC5044e, AbstractC3097c abstractC3097c) {
        C4621h c4621h;
        int i8;
        if (abstractC3097c instanceof C4621h) {
            c4621h = (C4621h) abstractC3097c;
            int i9 = c4621h.f17912q;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c4621h.f17912q = i9 - Integer.MIN_VALUE;
                Object obj = c4621h.f17911p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c4621h.f17912q;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C4625l c4625l = new C4625l(interfaceC5040a, interfaceC5044e, null);
                    c4621h.f17912q = 1;
                    if (AbstractC7635F.m13230k(c4625l, c4621h) == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                return C0900B.f3255a;
            }
        }
        c4621h = new C4621h(abstractC3097c);
        Object obj2 = c4621h.f17911p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c4621h.f17912q;
        if (i8 != 0) {
        }
        return C0900B.f3255a;
    }

    /* renamed from: b */
    public static final Object m10250b(C4632s c4632s, Object obj, float f8, AbstractC3103i abstractC3103i) {
        Object m7675a = c4632s.m7675a(obj, EnumC11677k0.f49443m, new C4620g(c4632s, f8, null), abstractC3103i);
        return m7675a == EnumC2975a.f10724m ? m7675a : C0900B.f3255a;
    }

    /* renamed from: c */
    public static final InterfaceC7738q m10251c(InterfaceC7738q interfaceC7738q, C4632s c4632s, InterfaceC5044e interfaceC5044e) {
        return interfaceC7738q.mo483j(new DraggableAnchorsElement(c4632s, interfaceC5044e));
    }
}
