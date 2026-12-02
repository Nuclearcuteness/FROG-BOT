package p035E;

import p041E6.C0900B;
import p093K6.C2725l;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p295i0.InterfaceC7736o;
import p295i0.InterfaceC7738q;

/* renamed from: E.d */
/* loaded from: classes.dex */
public final class C0675d implements InterfaceC7736o {

    /* renamed from: m */
    public boolean f2384m;

    /* renamed from: n */
    public C2725l f2385n;

    @Override // p295i0.InterfaceC7738q
    /* renamed from: b */
    public final Object mo482b(Object obj, InterfaceC5044e interfaceC5044e) {
        return interfaceC5044e.mo3i(obj, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m1544i(AbstractC3097c abstractC3097c) {
        C0673c c0673c;
        int i8;
        C2725l c2725l;
        if (abstractC3097c instanceof C0673c) {
            c0673c = (C0673c) abstractC3097c;
            int i9 = c0673c.f2383s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c0673c.f2383s = i9 - Integer.MIN_VALUE;
                Object obj = c0673c.f2381q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c0673c.f2383s;
                C0900B c0900b = C0900B.f3255a;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (!this.f2384m) {
                        C2725l c2725l2 = this.f2385n;
                        c0673c.f2380p = c2725l2;
                        c0673c.f2383s = 1;
                        C2725l c2725l3 = new C2725l(AbstractC4759u.m7870L(c0673c));
                        this.f2385n = c2725l3;
                        if (c2725l3.m4914a() == enumC2975a) {
                            return enumC2975a;
                        }
                        c2725l = c2725l2;
                    }
                    return c0900b;
                }
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c2725l = c0673c.f2380p;
                AbstractC4759u.m7881Y(obj);
                if (c2725l != null) {
                    c2725l.mo623k(c0900b);
                }
                return c0900b;
            }
        }
        c0673c = new C0673c(this, abstractC3097c);
        Object obj2 = c0673c.f2381q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c0673c.f2383s;
        C0900B c0900b2 = C0900B.f3255a;
        if (i8 != 0) {
        }
        if (c2725l != null) {
        }
        return c0900b2;
    }

    @Override // p295i0.InterfaceC7738q
    /* renamed from: j */
    public final /* synthetic */ InterfaceC7738q mo483j(InterfaceC7738q interfaceC7738q) {
        return AbstractC5147m.m8434e(this, interfaceC7738q);
    }

    @Override // p295i0.InterfaceC7738q
    /* renamed from: l */
    public final boolean mo485l(InterfaceC5042c interfaceC5042c) {
        return ((Boolean) interfaceC5042c.mo350c(this)).booleanValue();
    }
}
