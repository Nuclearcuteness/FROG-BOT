package p272f4;

import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p125O4.C3295L0;
import p166T3.C4521v;
import p174U3.AbstractC4759u;
import p188W.C5144k0;
import p195W6.AbstractC5444k;
import p210Y3.C5745b;
import p247c4.C6510s;
import p322k7.AbstractC9502Z;
import p322k7.C9536s;

/* renamed from: f4.k */
/* loaded from: classes3.dex */
public abstract class AbstractC7182k {

    /* renamed from: a */
    public static final String f28894a;

    static {
        String m7576g = C4521v.m7576g("ConstraintTrkngWrkr");
        AbstractC5444k.m9027g(m7576g, "tagWithPrefix(\"ConstraintTrkngWrkr\")");
        f28894a = m7576g;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m12535a(C5144k0 c5144k0, C6510s c6510s, AbstractC3097c abstractC3097c) {
        C7180i c7180i;
        int i8;
        if (abstractC3097c instanceof C7180i) {
            c7180i = (C7180i) abstractC3097c;
            int i9 = c7180i.f28892q;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c7180i.f28892q = i9 - Integer.MIN_VALUE;
                Object obj = c7180i.f28891p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c7180i.f28892q;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C3295L0 c3295l0 = new C3295L0(new C9536s(c5144k0.m8419w(c6510s), new C7181j(c6510s, null), 2), 1);
                    c7180i.f28892q = 1;
                    obj = AbstractC9502Z.m15756j(c3295l0, c7180i);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                return new Integer(((C5745b) obj).f22755a);
            }
        }
        c7180i = new C7180i(abstractC3097c);
        Object obj2 = c7180i.f28891p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c7180i.f28892q;
        if (i8 != 0) {
        }
        return new Integer(((C5745b) obj2).f22755a);
    }
}
