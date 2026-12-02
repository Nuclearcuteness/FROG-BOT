package p291h5;

import android.content.Context;
import java.io.File;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p152R6.AbstractC4000l;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p239b5.InterfaceC6350B;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: h5.g */
/* loaded from: classes3.dex */
public final class C7602g extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f31379q;

    /* renamed from: r */
    public final /* synthetic */ Context f31380r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f31381s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f31382t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7602g(Context context, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f31380r = context;
        this.f31381s = interfaceC5122Z;
        this.f31382t = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7602g) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7602g(this.f31380r, this.f31381s, this.f31382t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        Object m7903z2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f31379q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (((Boolean) this.f31381s.getValue()).booleanValue() && ((InterfaceC6350B) this.f31382t.getValue()) == null) {
                this.f31379q = 1;
                if (AbstractC7635F.m13231l(1200L, this) == enumC2975a) {
                    return enumC2975a;
                }
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        C5136g0 c5136g0 = AbstractC7598c.f31364a;
        Context context = this.f31380r;
        AbstractC5444k.m9028h(context, "context");
        if (!AbstractC7598c.m13195b()) {
            File file = new File(context.getApplicationContext().getFilesDir(), "whats-new-seen");
            try {
                m7903z = AbstractC7049p.m12333E1(AbstractC4000l.m7148y0(file)).toString();
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (m7903z instanceof C0913l) {
                m7903z = null;
            }
            if (!AbstractC5444k.m9023c(m7903z, "home-2026-10")) {
                try {
                    AbstractC4000l.m7140B0(file, "home-2026-10", AbstractC7034a.f28352a);
                    m7903z2 = c0900b;
                } catch (Throwable th2) {
                    m7903z2 = AbstractC4759u.m7903z(th2);
                }
                Throwable m1988a = C0914m.m1988a(m7903z2);
                if (m1988a != null) {
                    C3057n0.f11008a.m5419t("WhatsNewTour could not record itself as seen", m1988a);
                }
                AbstractC7598c.f31365b.m8390g(0);
                AbstractC7598c.f31364a.setValue(Boolean.TRUE);
                C3057n0.f11008a.m5415e("WhatsNewTour started id=home-2026-10");
            }
        }
        return c0900b;
    }
}
