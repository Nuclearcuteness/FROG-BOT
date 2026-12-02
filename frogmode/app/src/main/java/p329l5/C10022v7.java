package p329l5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p293h7.InterfaceC7631D;
import p304j$.time.format.DateTimeFormatter;
import p320k5.C9193W1;

/* renamed from: l5.v7 */
/* loaded from: classes3.dex */
public final class C10022v7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ int f42975q;

    /* renamed from: r */
    public final /* synthetic */ C9193W1 f42976r;

    /* renamed from: s */
    public final /* synthetic */ C5130d0 f42977s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10022v7(int i8, C9193W1 c9193w1, C5130d0 c5130d0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42975q = i8;
        this.f42976r = c9193w1;
        this.f42977s = c5130d0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C10022v7 c10022v7 = (C10022v7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c10022v7.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C10022v7(this.f42975q, this.f42976r, this.f42977s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        DateTimeFormatter dateTimeFormatter = AbstractC9802X7.f41586a;
        C5130d0 c5130d0 = this.f42977s;
        int m8389f = c5130d0.m8389f();
        int i8 = this.f42975q;
        if (i8 != m8389f) {
            c5130d0.m8390g(i8);
            this.f42976r.m15353w(true);
        }
        return C0900B.f3255a;
    }
}
