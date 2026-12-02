package p239b5;

import java.io.IOException;
import p041E6.C0900B;
import p066H4.C1464q;
import p066H4.C1465r;
import p066H4.C1466s;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;

/* renamed from: b5.E */
/* loaded from: classes3.dex */
public final class C6354E extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f25671q;

    /* renamed from: r */
    public final /* synthetic */ C1466s f25672r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f25673s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f25674t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6354E(C1466s c1466s, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f25672r = c1466s;
        this.f25673s = interfaceC5122Z;
        this.f25674t = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6354E) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C6354E(this.f25672r, this.f25673s, this.f25674t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        String str;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f25671q;
        C0900B c0900b = C0900B.f3255a;
        C1466s c1466s = this.f25672r;
        try {
        } catch (IOException e3) {
            C3057n0.f11008a.m5419t("Profile picture upload could not listen", e3);
            str = null;
        }
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f25671q = 1;
            obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C1465r(c1466s, null), this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                return c0900b;
            }
            AbstractC4759u.m7881Y(obj);
        }
        str = (String) obj;
        if (str == null) {
            float f8 = AbstractC6358I.f25681a;
            this.f25673s.setValue(Boolean.TRUE);
        } else {
            float f9 = AbstractC6358I.f25681a;
            this.f25674t.setValue(str);
            this.f25671q = 2;
            Object m13230k = AbstractC7635F.m13230k(new C1464q(c1466s, null), this);
            if (m13230k != EnumC2975a.f10724m) {
                m13230k = c0900b;
            }
            if (m13230k == enumC2975a) {
                return enumC2975a;
            }
        }
        return c0900b;
    }
}
