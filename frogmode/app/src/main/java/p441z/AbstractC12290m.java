package p441z;

import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p195W6.C5454u;
import p407v.AbstractC11365d;
import p407v.C11368e0;
import p407v.C11383m;
import p407v.C11405x;
import p432y.C11949F0;

/* renamed from: z.m */
/* loaded from: classes.dex */
public abstract class AbstractC12290m {

    /* renamed from: a */
    public static final float f51917a = 400;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m19501a(C11949F0 c11949f0, float f8, C11383m c11383m, C11405x c11405x, C12282e c12282e, AbstractC3097c abstractC3097c) {
        C12287j c12287j;
        int i8;
        C5454u c5454u;
        if (abstractC3097c instanceof C12287j) {
            c12287j = (C12287j) abstractC3097c;
            int i9 = c12287j.f51905t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12287j.f51905t = i9 - Integer.MIN_VALUE;
                Object obj = c12287j.f51904s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12287j.f51905t;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C5454u c5454u2 = new C5454u();
                    boolean z8 = ((Number) c11383m.m18605a()).floatValue() == 0.0f;
                    C12288k c12288k = new C12288k(f8, c5454u2, c11949f0, c12282e);
                    c12287j.f51902q = c11383m;
                    c12287j.f51903r = c5454u2;
                    c12287j.f51901p = f8;
                    c12287j.f51905t = 1;
                    if (AbstractC11365d.m18575f(c11383m, c11405x, !z8, c12288k, c12287j) == enumC2975a) {
                        return enumC2975a;
                    }
                    c5454u = c5454u2;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    f8 = c12287j.f51901p;
                    c5454u = c12287j.f51903r;
                    c11383m = c12287j.f51902q;
                    AbstractC4759u.m7881Y(obj);
                }
                return new C12278a(new Float(f8 - c5454u.f22110m), c11383m);
            }
        }
        c12287j = new C12287j(abstractC3097c);
        Object obj2 = c12287j.f51904s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12287j.f51905t;
        if (i8 != 0) {
        }
        return new C12278a(new Float(f8 - c5454u.f22110m), c11383m);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m19502b(C11949F0 c11949f0, float f8, float f9, C11383m c11383m, C11368e0 c11368e0, InterfaceC5042c interfaceC5042c, AbstractC3097c abstractC3097c) {
        C12289l c12289l;
        int i8;
        C5454u c5454u;
        C11383m c11383m2;
        float f10;
        if (abstractC3097c instanceof C12289l) {
            c12289l = (C12289l) abstractC3097c;
            int i9 = c12289l.f51916u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12289l.f51916u = i9 - Integer.MIN_VALUE;
                C12289l c12289l2 = c12289l;
                Object obj = c12289l2.f51915t;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12289l2.f51916u;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C5454u c5454u2 = new C5454u();
                    float floatValue = ((Number) c11383m.m18605a()).floatValue();
                    Float f11 = new Float(f8);
                    boolean z8 = ((Number) c11383m.m18605a()).floatValue() == 0.0f;
                    C12288k c12288k = new C12288k(f9, c5454u2, c11949f0, interfaceC5042c);
                    c12289l2.f51913r = c11383m;
                    c12289l2.f51914s = c5454u2;
                    c12289l2.f51911p = f8;
                    c12289l2.f51912q = floatValue;
                    c12289l2.f51916u = 1;
                    if (AbstractC11365d.m18577h(c11383m, f11, c11368e0, !z8, c12288k, c12289l2) == enumC2975a) {
                        return enumC2975a;
                    }
                    c5454u = c5454u2;
                    c11383m2 = c11383m;
                    f10 = floatValue;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    f10 = c12289l2.f51912q;
                    f8 = c12289l2.f51911p;
                    c5454u = c12289l2.f51914s;
                    c11383m2 = c12289l2.f51913r;
                    AbstractC4759u.m7881Y(obj);
                }
                return new C12278a(new Float(f8 - c5454u.f22110m), AbstractC11365d.m18581l(c11383m2, 0.0f, m19503c(((Number) c11383m2.m18605a()).floatValue(), f10), 29));
            }
        }
        c12289l = new C12289l(abstractC3097c);
        C12289l c12289l22 = c12289l;
        Object obj2 = c12289l22.f51915t;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12289l22.f51916u;
        if (i8 != 0) {
        }
        return new C12278a(new Float(f8 - c5454u.f22110m), AbstractC11365d.m18581l(c11383m2, 0.0f, m19503c(((Number) c11383m2.m18605a()).floatValue(), f10), 29));
    }

    /* renamed from: c */
    public static final float m19503c(float f8, float f9) {
        if (f9 == 0.0f) {
            return 0.0f;
        }
        return (f9 <= 0.0f ? f8 >= f9 : f8 <= f9) ? f8 : f9;
    }
}
