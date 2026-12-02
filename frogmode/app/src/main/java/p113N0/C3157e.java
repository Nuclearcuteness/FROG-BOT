package p113N0;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p121O0.AbstractC3222j;
import p121O0.C3221i;
import p121O0.C3231s;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p213Y6.AbstractC5779a;
import p333m0.AbstractC10102f;
import p350o0.C10333c;

/* renamed from: N0.e */
/* loaded from: classes3.dex */
public final class C3157e extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public boolean f11316q;

    /* renamed from: r */
    public int f11317r;

    /* renamed from: s */
    public /* synthetic */ float f11318s;

    /* renamed from: t */
    public final /* synthetic */ ScrollCaptureCallbackC3158f f11319t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3157e(ScrollCaptureCallbackC3158f scrollCaptureCallbackC3158f, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f11319t = scrollCaptureCallbackC3158f;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3157e) mo4m((InterfaceC2717d) obj2, Float.valueOf(((Number) obj).floatValue()))).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3157e c3157e = new C3157e(this.f11319t, interfaceC2717d);
        c3157e.f11318s = ((Number) obj).floatValue();
        return c3157e;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        boolean z8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f11317r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            float f8 = this.f11318s;
            ScrollCaptureCallbackC3158f scrollCaptureCallbackC3158f = this.f11319t;
            InterfaceC5044e interfaceC5044e = (InterfaceC5044e) AbstractC4759u.m7869K(scrollCaptureCallbackC3158f.f11320a.f11631d, AbstractC3222j.f11600e);
            if (interfaceC5044e == null) {
                AbstractC5779a.m9578V("Required value was null.");
                throw null;
            }
            boolean z9 = ((C3221i) scrollCaptureCallbackC3158f.f11320a.f11631d.m5609a(C3231s.f11671p)).f11594c;
            if (z9) {
                f8 = -f8;
            }
            C10333c c10333c = new C10333c(AbstractC10102f.m16042I(0.0f, f8));
            this.f11316q = z9;
            this.f11317r = 1;
            obj = interfaceC5044e.mo3i(c10333c, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
            z8 = z9;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z8 = this.f11316q;
            AbstractC4759u.m7881Y(obj);
        }
        float m16534g = C10333c.m16534g(((C10333c) obj).f44133a);
        if (z8) {
            m16534g = -m16534g;
        }
        return new Float(m16534g);
    }
}
