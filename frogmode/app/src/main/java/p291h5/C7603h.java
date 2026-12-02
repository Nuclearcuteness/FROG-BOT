package p291h5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p342n0.C10257p;

/* renamed from: h5.h */
/* loaded from: classes3.dex */
public final class C7603h extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f31383q;

    /* renamed from: r */
    public /* synthetic */ Object f31384r;

    /* renamed from: s */
    public final /* synthetic */ boolean f31385s;

    /* renamed from: t */
    public final /* synthetic */ C10257p f31386t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7603h(boolean z8, C10257p c10257p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f31385s = z8;
        this.f31386t = c10257p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7603h) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7603h c7603h = new C7603h(this.f31385s, this.f31386t, interfaceC2717d);
        c7603h.f31384r = obj;
        return c7603h;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f31383q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f31384r;
            if (this.f31385s) {
                this.f31384r = interfaceC7631D;
                this.f31383q = 1;
                if (AbstractC7635F.m13231l(120L, this) == enumC2975a) {
                    return enumC2975a;
                }
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        try {
            this.f31386t.m16366b();
            return c0900b;
        } catch (Throwable th) {
            AbstractC4759u.m7903z(th);
        }
    }
}
