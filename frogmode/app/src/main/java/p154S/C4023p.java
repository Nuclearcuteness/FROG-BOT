package p154S;

import p041E6.C0900B;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p293h7.AbstractC7635F;
import p293h7.C7703r;
import p350o0.C10333c;
import p407v.AbstractC11365d;
import p407v.C11363c;

/* renamed from: S.p */
/* loaded from: classes3.dex */
public final class C4023p {

    /* renamed from: a */
    public C10333c f14767a;

    /* renamed from: b */
    public final float f14768b;

    /* renamed from: c */
    public final boolean f14769c;

    /* renamed from: d */
    public Float f14770d;

    /* renamed from: e */
    public C10333c f14771e;

    /* renamed from: f */
    public final C11363c f14772f = AbstractC11365d.m18570a(0.0f);

    /* renamed from: g */
    public final C11363c f14773g = AbstractC11365d.m18570a(0.0f);

    /* renamed from: h */
    public final C11363c f14774h = AbstractC11365d.m18570a(0.0f);

    /* renamed from: i */
    public final C7703r f14775i;

    /* renamed from: j */
    public final C5136g0 f14776j;

    /* renamed from: k */
    public final C5136g0 f14777k;

    public C4023p(C10333c c10333c, float f8, boolean z8) {
        this.f14767a = c10333c;
        this.f14768b = f8;
        this.f14769c = z8;
        C7703r c7703r = new C7703r(true);
        c7703r.m13340Y(null);
        this.f14775i = c7703r;
        Boolean bool = Boolean.FALSE;
        C5112U c5112u = C5112U.f20651r;
        this.f14776j = AbstractC5157r.m8564S(bool, c5112u);
        this.f14777k = AbstractC5157r.m8564S(bool, c5112u);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x006d, code lost:
    
        if (r2.f14775i.m13329C(r0) != r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m7197a(AbstractC3097c abstractC3097c) {
        C4016i c4016i;
        int i8;
        C4023p c4023p;
        if (abstractC3097c instanceof C4016i) {
            c4016i = (C4016i) abstractC3097c;
            int i9 = c4016i.f14754s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c4016i.f14754s = i9 - Integer.MIN_VALUE;
                Object obj = c4016i.f14752q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c4016i.f14754s;
                C0900B c0900b = C0900B.f3255a;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c4016i.f14751p = this;
                    c4016i.f14754s = 1;
                    Object m13230k = AbstractC7635F.m13230k(new C4020m(this, null), c4016i);
                    if (m13230k != enumC2975a) {
                        m13230k = c0900b;
                    }
                    if (m13230k != enumC2975a) {
                        c4023p = this;
                    }
                }
                if (i8 != 1) {
                    if (i8 != 2) {
                        if (i8 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                        return c0900b;
                    }
                    c4023p = c4016i.f14751p;
                    AbstractC4759u.m7881Y(obj);
                    c4016i.f14751p = null;
                    c4016i.f14754s = 3;
                    c4023p.getClass();
                    Object m13230k2 = AbstractC7635F.m13230k(new C4022o(c4023p, null), c4016i);
                    if (m13230k2 != enumC2975a) {
                        m13230k2 = c0900b;
                    }
                    return m13230k2 == enumC2975a ? enumC2975a : c0900b;
                }
                c4023p = c4016i.f14751p;
                AbstractC4759u.m7881Y(obj);
                c4023p.f14776j.setValue(Boolean.TRUE);
                c4016i.f14751p = c4023p;
                c4016i.f14754s = 2;
            }
        }
        c4016i = new C4016i(this, abstractC3097c);
        Object obj2 = c4016i.f14752q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c4016i.f14754s;
        C0900B c0900b2 = C0900B.f3255a;
        if (i8 != 0) {
        }
        c4023p.f14776j.setValue(Boolean.TRUE);
        c4016i.f14751p = c4023p;
        c4016i.f14754s = 2;
    }
}
