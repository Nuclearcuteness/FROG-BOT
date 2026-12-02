package p300i5;

import com.anilili.data.model.StreamItem;
import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p396t3.C11122w;

/* renamed from: i5.q4 */
/* loaded from: classes3.dex */
public final class C8205q4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ C5136g0 f35120A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5122Z f35121B;

    /* renamed from: C */
    public final /* synthetic */ InterfaceC5122Z f35122C;

    /* renamed from: D */
    public final /* synthetic */ InterfaceC5122Z f35123D;

    /* renamed from: E */
    public final /* synthetic */ InterfaceC5122Z f35124E;

    /* renamed from: F */
    public final /* synthetic */ C5132e0 f35125F;

    /* renamed from: q */
    public final /* synthetic */ long f35126q;

    /* renamed from: r */
    public final /* synthetic */ Long f35127r;

    /* renamed from: s */
    public final /* synthetic */ long f35128s;

    /* renamed from: t */
    public final /* synthetic */ Long f35129t;

    /* renamed from: u */
    public final /* synthetic */ Long f35130u;

    /* renamed from: v */
    public final /* synthetic */ Long f35131v;

    /* renamed from: w */
    public final /* synthetic */ C5136g0 f35132w;

    /* renamed from: x */
    public final /* synthetic */ C5136g0 f35133x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f35134y;

    /* renamed from: z */
    public final /* synthetic */ C5132e0 f35135z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8205q4(long j8, Long l8, long j9, Long l9, Long l10, Long l11, C5136g0 c5136g0, C5136g0 c5136g02, InterfaceC5122Z interfaceC5122Z, C5132e0 c5132e0, C5136g0 c5136g03, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, C5132e0 c5132e02, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f35126q = j8;
        this.f35127r = l8;
        this.f35128s = j9;
        this.f35129t = l9;
        this.f35130u = l10;
        this.f35131v = l11;
        this.f35132w = c5136g0;
        this.f35133x = c5136g02;
        this.f35134y = interfaceC5122Z;
        this.f35135z = c5132e0;
        this.f35120A = c5136g03;
        this.f35121B = interfaceC5122Z2;
        this.f35122C = interfaceC5122Z3;
        this.f35123D = interfaceC5122Z4;
        this.f35124E = interfaceC5122Z5;
        this.f35125F = c5132e02;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C8205q4 c8205q4 = (C8205q4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c8205q4.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8205q4(this.f35126q, this.f35127r, this.f35128s, this.f35129t, this.f35130u, this.f35131v, this.f35132w, this.f35133x, this.f35134y, this.f35135z, this.f35120A, this.f35121B, this.f35122C, this.f35123D, this.f35124E, this.f35125F, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Long l8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        List list = AbstractC8276x5.f35673a;
        boolean m9023c = AbstractC5444k.m9023c((String) this.f35132w.getValue(), ((StreamItem) this.f35133x.getValue()).getUrl());
        C0900B c0900b = C0900B.f3255a;
        if (m9023c) {
            InterfaceC5122Z interfaceC5122Z = this.f35134y;
            C8060c c8060c = (C8060c) interfaceC5122Z.getValue();
            C5132e0 c5132e0 = this.f35135z;
            if (c8060c != null && !AbstractC8276x5.m13826d0(c5132e0.m8391f(), new Long(c8060c.f33960b), new Long(c8060c.f33961c))) {
                C3057n0.f11008a.m5415e("PlayerSurface auto-skip " + c8060c.f33959a + " called off positionMs=" + c5132e0.m8391f());
                interfaceC5122Z.setValue(null);
            }
            C11122w c11122w = (C11122w) this.f35120A.getValue();
            if (c11122w != null) {
                if (!((Boolean) this.f35121B.getValue()).booleanValue()) {
                    interfaceC5122Z.setValue(null);
                    return c0900b;
                }
                if (c11122w.mo5673N()) {
                    InterfaceC5122Z interfaceC5122Z2 = this.f35122C;
                    if (!((Boolean) interfaceC5122Z2.getValue()).booleanValue()) {
                        long m8391f = c5132e0.m8391f();
                        Long l9 = new Long(this.f35126q);
                        Long l10 = this.f35127r;
                        if (AbstractC8276x5.m13826d0(m8391f, l9, l10)) {
                            interfaceC5122Z2.setValue(Boolean.TRUE);
                            if (l10 != null) {
                                interfaceC5122Z.setValue(new C8060c(this.f35126q, l10.longValue(), "Recap"));
                                return c0900b;
                            }
                        }
                    }
                    InterfaceC5122Z interfaceC5122Z3 = this.f35123D;
                    if (!((Boolean) interfaceC5122Z3.getValue()).booleanValue()) {
                        long m8391f2 = c5132e0.m8391f();
                        Long l11 = new Long(this.f35128s);
                        Long l12 = this.f35129t;
                        if (AbstractC8276x5.m13826d0(m8391f2, l11, l12)) {
                            interfaceC5122Z3.setValue(Boolean.TRUE);
                            if (l12 != null) {
                                interfaceC5122Z.setValue(new C8060c(this.f35128s, l12.longValue(), "Intro"));
                                return c0900b;
                            }
                        }
                    }
                    InterfaceC5122Z interfaceC5122Z4 = this.f35124E;
                    if (!((Boolean) interfaceC5122Z4.getValue()).booleanValue() && (l8 = this.f35130u) != null) {
                        C5132e0 c5132e02 = this.f35125F;
                        long m8391f3 = c5132e02.m8391f();
                        Long l13 = this.f35131v;
                        if (AbstractC6689e.m11951T(m8391f3, l13, l8) && AbstractC8276x5.m13826d0(c5132e0.m8391f(), l13, l8)) {
                            interfaceC5122Z4.setValue(Boolean.TRUE);
                            if (l13 != null) {
                                interfaceC5122Z.setValue(new C8060c(l13.longValue(), AbstractC6689e.m11950S(l8.longValue(), c5132e02.m8391f()), "Outro"));
                            }
                        }
                    }
                }
            }
        }
        return c0900b;
    }
}
