package p446z4;

import p039E4.C0812O;
import p041E6.C0900B;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;

/* renamed from: z4.c */
/* loaded from: classes3.dex */
public final class C12434c {

    /* renamed from: a */
    public static final C12434c f52426a = new C12434c();

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19664a(String str, AbstractC3097c abstractC3097c) {
        C12430a c12430a;
        int i8;
        if (abstractC3097c instanceof C12430a) {
            c12430a = (C12430a) abstractC3097c;
            int i9 = c12430a.f52422r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12430a.f52422r = i9 - Integer.MIN_VALUE;
                Object obj = c12430a.f52420p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12430a.f52422r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C12447k c12447k = C12447k.f52458a;
                    c12430a.f52422r = 1;
                    if (c12447k.m19687e(str, c12430a) == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                C12438e c12438e = C12438e.f52436a;
                C12438e.m19667b(true);
                C0812O.m1848d();
                C0812O.m1863t();
                return C0900B.f3255a;
            }
        }
        c12430a = new C12430a(this, abstractC3097c);
        Object obj2 = c12430a.f52420p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12430a.f52422r;
        if (i8 != 0) {
        }
        C12438e c12438e2 = C12438e.f52436a;
        C12438e.m19667b(true);
        C0812O.m1848d();
        C0812O.m1863t();
        return C0900B.f3255a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19665b(String str, String str2, AbstractC3097c abstractC3097c) {
        C12432b c12432b;
        int i8;
        if (abstractC3097c instanceof C12432b) {
            c12432b = (C12432b) abstractC3097c;
            int i9 = c12432b.f52425r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c12432b.f52425r = i9 - Integer.MIN_VALUE;
                Object obj = c12432b.f52423p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c12432b.f52425r;
                C0900B c0900b = C0900B.f3255a;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C12447k c12447k = C12447k.f52458a;
                    c12432b.f52425r = 1;
                    Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C12444h(str, str2, null), c12432b);
                    if (m13216H != enumC2975a) {
                        m13216H = c0900b;
                    }
                    if (m13216H == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                C12438e c12438e = C12438e.f52436a;
                C12438e.m19667b(true);
                C0812O.m1848d();
                C0812O.m1863t();
                return c0900b;
            }
        }
        c12432b = new C12432b(this, abstractC3097c);
        Object obj2 = c12432b.f52423p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c12432b.f52425r;
        C0900B c0900b2 = C0900B.f3255a;
        if (i8 != 0) {
        }
        C12438e c12438e2 = C12438e.f52436a;
        C12438e.m19667b(true);
        C0812O.m1848d();
        C0812O.m1863t();
        return c0900b2;
    }
}
