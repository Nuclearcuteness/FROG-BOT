package p170U;

import p000A.C0001b;
import p000A.C0009j;
import p000A.C0015p;
import p000A.InterfaceC0011l;
import p041E6.C0900B;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p244c1.C6450e;
import p407v.AbstractC11323A;
import p407v.C11326B0;
import p407v.C11363c;
import p407v.C11401v;

/* renamed from: U.w */
/* loaded from: classes3.dex */
public abstract class AbstractC4636w {

    /* renamed from: a */
    public static final C11326B0 f17981a;

    /* renamed from: b */
    public static final C11326B0 f17982b;

    /* renamed from: c */
    public static final C11326B0 f17983c;

    static {
        C11401v c11401v = new C11401v(0.4f, 0.0f, 0.6f, 1.0f);
        f17981a = new C11326B0(120, AbstractC11323A.f48058a, 2);
        f17982b = new C11326B0(150, c11401v, 2);
        f17983c = new C11326B0(120, c11401v, 2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0017, code lost:
    
        if ((r10 instanceof p000A.C0005f) != false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0033, code lost:
    
        if ((r9 instanceof p000A.C0005f) != false) goto L6;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m7684a(C11363c c11363c, float f8, InterfaceC0011l interfaceC0011l, InterfaceC0011l interfaceC0011l2, AbstractC3103i abstractC3103i) {
        C11326B0 c11326b0;
        C11326B0 c11326b02 = null;
        if (interfaceC0011l2 != null) {
            boolean z8 = interfaceC0011l2 instanceof C0015p;
            c11326b0 = f17981a;
            if (!z8) {
                if (!(interfaceC0011l2 instanceof C0001b)) {
                    if (!(interfaceC0011l2 instanceof C0009j)) {
                    }
                }
            }
            c11326b02 = c11326b0;
        } else if (interfaceC0011l != null) {
            boolean z9 = interfaceC0011l instanceof C0015p;
            c11326b0 = f17982b;
            if (!z9 && !(interfaceC0011l instanceof C0001b)) {
                if (interfaceC0011l instanceof C0009j) {
                    c11326b02 = f17983c;
                }
            }
            c11326b02 = c11326b0;
        }
        C11326B0 c11326b03 = c11326b02;
        C0900B c0900b = C0900B.f3255a;
        if (c11326b03 != null) {
            Object m18566c = C11363c.m18566c(c11363c, new C6450e(f8), c11326b03, null, abstractC3103i, 12);
            if (m18566c == EnumC2975a.f10724m) {
                return m18566c;
            }
        } else {
            Object m18568e = c11363c.m18568e(abstractC3103i, new C6450e(f8));
            if (m18568e == EnumC2975a.f10724m) {
                return m18568e;
            }
        }
        return c0900b;
    }
}
