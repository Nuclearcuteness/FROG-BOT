package p407v;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p106M1.AbstractC2997b;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p277g0.C7371x;
import p293h7.C7691l;
import p293h7.InterfaceC7631D;
import p375q7.C10725c;

/* renamed from: v.x0 */
/* loaded from: classes.dex */
public final class C11406x0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C10725c f48423q;

    /* renamed from: r */
    public AbstractC2997b f48424r;

    /* renamed from: s */
    public int f48425s;

    /* renamed from: t */
    public final /* synthetic */ AbstractC2997b f48426t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11406x0(AbstractC2997b abstractC2997b, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f48426t = abstractC2997b;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11406x0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C11406x0(this.f48426t, interfaceC2717d);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [E6.g, java.lang.Object] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C10725c c10725c;
        AbstractC2997b abstractC2997b;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f48425s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            AbstractC2997b abstractC2997b2 = this.f48426t;
            C11362b0 c11362b0 = (C11362b0) abstractC2997b2;
            c11362b0.getClass();
            ((C7371x) AbstractC11324A0.f48062a.getValue()).m12758d(c11362b0, C11402v0.f48401p, c11362b0.f48207g);
            c10725c = c11362b0.f48210j;
            this.f48423q = c10725c;
            this.f48424r = abstractC2997b2;
            this.f48425s = 1;
            if (c10725c.m17199d(this) == enumC2975a) {
                return enumC2975a;
            }
            abstractC2997b = abstractC2997b2;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            abstractC2997b = this.f48424r;
            c10725c = this.f48423q;
            AbstractC4759u.m7881Y(obj);
        }
        try {
            ((C11362b0) abstractC2997b).f48204d = abstractC2997b.mo5285d();
            C7691l c7691l = ((C11362b0) abstractC2997b).f48209i;
            if (c7691l != null) {
                c7691l.mo623k(abstractC2997b.mo5285d());
            }
            ((C11362b0) abstractC2997b).f48209i = null;
            c10725c.m17201f(null);
            return C0900B.f3255a;
        } catch (Throwable th) {
            c10725c.m17201f(null);
            throw th;
        }
    }
}
