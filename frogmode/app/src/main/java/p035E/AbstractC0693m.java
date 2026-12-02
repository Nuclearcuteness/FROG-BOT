package p035E;

import p041E6.C0900B;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p244c1.InterfaceC6447b;

/* renamed from: E.m */
/* loaded from: classes3.dex */
public abstract class AbstractC0693m {

    /* renamed from: a */
    public static final float f2444a = 2500;

    /* renamed from: b */
    public static final float f2445b = 1500;

    /* renamed from: c */
    public static final float f2446c = 50;

    /* renamed from: a */
    public static final Object m1551a(InterfaceC0695n interfaceC0695n, int i8, int i9, InterfaceC6447b interfaceC6447b, AbstractC3103i abstractC3103i) {
        Object mo734l = interfaceC0695n.mo734l(new C0691l(i8, interfaceC6447b, interfaceC0695n, i9, null), abstractC3103i);
        return mo734l == EnumC2975a.f10724m ? mo734l : C0900B.f3255a;
    }

    /* renamed from: b */
    public static final boolean m1552b(InterfaceC0695n interfaceC0695n, int i8) {
        return i8 <= interfaceC0695n.mo730g() && interfaceC0695n.mo733k() <= i8;
    }
}
