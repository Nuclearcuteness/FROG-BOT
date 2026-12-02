package p290h4;

import android.graphics.drawable.Drawable;
import p009B0.C0307x;
import p041E6.C0900B;
import p041E6.C0907f;
import p044F0.C1029i;
import p044F0.InterfaceC1031j;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p189W0.C5179E;
import p195W6.AbstractC5444k;
import p281g4.C7494k;
import p380r4.AbstractC10782i;
import p380r4.C10776c;
import p380r4.C10777d;
import p380r4.C10780g;
import p380r4.C10781h;
import p380r4.C10789p;
import p389s4.C10883e;
import p389s4.EnumC10882d;
import p389s4.EnumC10885g;

/* renamed from: h4.j */
/* loaded from: classes.dex */
public final class C7579j extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f31297q;

    /* renamed from: r */
    public /* synthetic */ Object f31298r;

    /* renamed from: s */
    public final /* synthetic */ C7583n f31299s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7579j(C7583n c7583n, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f31299s = c7583n;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7579j) mo4m((InterfaceC2717d) obj2, (C10781h) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7579j c7579j = new C7579j(this.f31299s, interfaceC2717d);
        c7579j.f31298r = obj;
        return c7579j;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C7583n c7583n;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f31297q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C10781h c10781h = (C10781h) this.f31298r;
            C7583n c7583n2 = this.f31299s;
            C7494k c7494k = (C7494k) c7583n2.f31311E.getValue();
            C10780g m17339a = C10781h.m17339a(c10781h);
            m17339a.f45884d = new C0307x(15, c7583n2);
            m17339a.f45900t = null;
            m17339a.f45901u = null;
            m17339a.f45902v = null;
            C10776c c10776c = c10781h.f45903A;
            if (c10776c.f45869a == null) {
                m17339a.f45898r = new C5179E(12, c7583n2);
                m17339a.f45900t = null;
                m17339a.f45901u = null;
                m17339a.f45902v = null;
            }
            if (c10776c.f45870b == null) {
                InterfaceC1031j interfaceC1031j = c7583n2.f31321z;
                C10883e c10883e = AbstractC7569D.f31270b;
                m17339a.f45899s = (AbstractC5444k.m9023c(interfaceC1031j, C1029i.f3680b) || AbstractC5444k.m9023c(interfaceC1031j, C1029i.f3683e)) ? EnumC10885g.f46290n : EnumC10885g.f46289m;
            }
            if (c10776c.f45872d != EnumC10882d.f46284m) {
                m17339a.f45887g = EnumC10882d.f46285n;
            }
            C10781h m17337a = m17339a.m17337a();
            this.f31298r = c7583n2;
            this.f31297q = 1;
            obj = c7494k.m13011c(m17337a, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
            c7583n = c7583n2;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c7583n = (C7583n) this.f31298r;
            AbstractC4759u.m7881Y(obj);
        }
        AbstractC10782i abstractC10782i = (AbstractC10782i) obj;
        c7583n.getClass();
        if (abstractC10782i instanceof C10789p) {
            C10789p c10789p = (C10789p) abstractC10782i;
            return new C7577h(c7583n.m13180k(c10789p.f45951a), c10789p);
        }
        if (!(abstractC10782i instanceof C10777d)) {
            throw new C0907f();
        }
        C10777d c10777d = (C10777d) abstractC10782i;
        Drawable mo17335a = c10777d.mo17335a();
        return new C7575f(mo17335a != null ? c7583n.m13180k(mo17335a) : null, c10777d);
    }
}
