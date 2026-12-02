package p300i5;

import java.util.Locale;
import java.util.Set;
import p041E6.C0900B;
import p041E6.C0907f;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.C5132e0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p247c4.AbstractC6513v;
import p293h7.InterfaceC7631D;

/* renamed from: i5.I0 */
/* loaded from: classes3.dex */
public final class C7875I0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Long f32436q;

    /* renamed from: r */
    public final /* synthetic */ Long f32437r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f32438s;

    /* renamed from: t */
    public final /* synthetic */ C5132e0 f32439t;

    /* renamed from: u */
    public final /* synthetic */ C5132e0 f32440u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f32441v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f32442w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f32443x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f32444y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7875I0(Long l8, Long l9, InterfaceC5122Z interfaceC5122Z, C5132e0 c5132e0, C5132e0 c5132e02, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f32436q = l8;
        this.f32437r = l9;
        this.f32438s = interfaceC5122Z;
        this.f32439t = c5132e0;
        this.f32440u = c5132e02;
        this.f32441v = interfaceC5122Z2;
        this.f32442w = interfaceC5122Z3;
        this.f32443x = interfaceC5122Z4;
        this.f32444y = interfaceC5122Z5;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C7875I0 c7875i0 = (C7875I0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c7875i0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        InterfaceC5122Z interfaceC5122Z = this.f32443x;
        return new C7875I0(this.f32436q, this.f32437r, this.f32438s, this.f32439t, this.f32440u, this.f32441v, this.f32442w, interfaceC5122Z, this.f32444y, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        Set set = AbstractC7979T1.f33363a;
        InterfaceC5122Z interfaceC5122Z = this.f32438s;
        boolean booleanValue = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
        C0900B c0900b = C0900B.f3255a;
        if (!booleanValue) {
            C5132e0 c5132e0 = this.f32439t;
            long m8391f = c5132e0.m8391f();
            C5132e0 c5132e02 = this.f32440u;
            EnumC8233t2 m11401F = AbstractC6513v.m11401F(m8391f, c5132e02.m8391f(), this.f32436q, this.f32437r);
            boolean booleanValue2 = ((Boolean) this.f32441v.getValue()).booleanValue();
            boolean booleanValue3 = ((Boolean) this.f32442w.getValue()).booleanValue();
            InterfaceC5122Z interfaceC5122Z2 = this.f32443x;
            boolean z8 = booleanValue3 && ((InterfaceC5040a) interfaceC5122Z2.getValue()) != null;
            InterfaceC5122Z interfaceC5122Z3 = this.f32444y;
            int ordinal = (m11401F == EnumC8233t2.f35321o ? c5132e02.m8391f() > 0 ? EnumC7977T.f33344n : EnumC7977T.f33345o : (booleanValue2 && z8 && ((Boolean) interfaceC5122Z3.getValue()).booleanValue()) ? EnumC7977T.f33343m : EnumC7977T.f33345o).ordinal();
            if (ordinal == 0) {
                interfaceC5122Z.setValue(Boolean.TRUE);
                C3057n0 c3057n0 = C3057n0.f11008a;
                String lowerCase = m11401F.name().toLowerCase(Locale.ROOT);
                AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                c3057n0.m5415e("EmbedWebView auto-advance trigger=" + lowerCase + " positionMs=" + c5132e0.m8391f() + " durationMs=" + c5132e02.m8391f());
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) interfaceC5122Z2.getValue();
                if (interfaceC5040a != null) {
                    interfaceC5040a.mo15a();
                }
            } else {
                if (ordinal == 1) {
                    interfaceC5122Z3.setValue(Boolean.TRUE);
                    return c0900b;
                }
                if (ordinal != 2) {
                    throw new C0907f();
                }
            }
        }
        return c0900b;
    }
}
