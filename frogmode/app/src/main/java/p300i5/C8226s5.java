package p300i5;

import android.os.SystemClock;
import android.view.KeyEvent;
import androidx.compose.p231ui.focus.C6094b;
import com.google.android.gms.internal.cast.AbstractC6773z;
import p109M4.C3057n0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10108l;
import p342n0.C10257p;
import p342n0.InterfaceC10248g;
import p395t2.AbstractC10980c;
import p442z0.AbstractC12295c;
import p442z0.C12293a;
import p442z0.C12294b;

/* renamed from: i5.s5 */
/* loaded from: classes3.dex */
public final class C8226s5 implements InterfaceC5042c {

    /* renamed from: A */
    public final /* synthetic */ C5136g0 f35268A;

    /* renamed from: B */
    public final /* synthetic */ C5130d0 f35269B;

    /* renamed from: C */
    public final /* synthetic */ C5132e0 f35270C;

    /* renamed from: D */
    public final /* synthetic */ C5136g0 f35271D;

    /* renamed from: E */
    public final /* synthetic */ C5130d0 f35272E;

    /* renamed from: F */
    public final /* synthetic */ InterfaceC5122Z f35273F;

    /* renamed from: G */
    public final /* synthetic */ InterfaceC5122Z f35274G;

    /* renamed from: H */
    public final /* synthetic */ C5136g0 f35275H;

    /* renamed from: I */
    public final /* synthetic */ C5132e0 f35276I;

    /* renamed from: J */
    public final /* synthetic */ C10257p f35277J;

    /* renamed from: K */
    public final /* synthetic */ InterfaceC5122Z f35278K;

    /* renamed from: m */
    public final /* synthetic */ EnumC8067c6 f35279m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f35280n;

    /* renamed from: o */
    public final /* synthetic */ boolean f35281o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5042c f35282p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5044e f35283q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5040a f35284r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC10248g f35285s;

    /* renamed from: t */
    public final /* synthetic */ C5136g0 f35286t;

    /* renamed from: u */
    public final /* synthetic */ C5130d0 f35287u;

    /* renamed from: v */
    public final /* synthetic */ C5132e0 f35288v;

    /* renamed from: w */
    public final /* synthetic */ C5136g0 f35289w;

    /* renamed from: x */
    public final /* synthetic */ C5136g0 f35290x;

    /* renamed from: y */
    public final /* synthetic */ C5136g0 f35291y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f35292z;

    public C8226s5(EnumC8067c6 enumC8067c6, InterfaceC5040a interfaceC5040a, boolean z8, InterfaceC5042c interfaceC5042c, InterfaceC5044e interfaceC5044e, InterfaceC5040a interfaceC5040a2, InterfaceC10248g interfaceC10248g, C5136g0 c5136g0, C5130d0 c5130d0, C5132e0 c5132e0, C5136g0 c5136g02, C5136g0 c5136g03, C5136g0 c5136g04, InterfaceC5122Z interfaceC5122Z, C5136g0 c5136g05, C5130d0 c5130d02, C5132e0 c5132e02, C5136g0 c5136g06, C5130d0 c5130d03, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, C5136g0 c5136g07, C5132e0 c5132e03, C10257p c10257p, InterfaceC5122Z interfaceC5122Z4) {
        this.f35279m = enumC8067c6;
        this.f35280n = interfaceC5040a;
        this.f35281o = z8;
        this.f35282p = interfaceC5042c;
        this.f35283q = interfaceC5044e;
        this.f35284r = interfaceC5040a2;
        this.f35285s = interfaceC10248g;
        this.f35286t = c5136g0;
        this.f35287u = c5130d0;
        this.f35288v = c5132e0;
        this.f35289w = c5136g02;
        this.f35290x = c5136g03;
        this.f35291y = c5136g04;
        this.f35292z = interfaceC5122Z;
        this.f35268A = c5136g05;
        this.f35269B = c5130d02;
        this.f35270C = c5132e02;
        this.f35271D = c5136g06;
        this.f35272E = c5130d03;
        this.f35273F = interfaceC5122Z2;
        this.f35274G = interfaceC5122Z3;
        this.f35275H = c5136g07;
        this.f35276I = c5132e03;
        this.f35277J = c10257p;
        this.f35278K = interfaceC5122Z4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0029, code lost:
    
        if (r20.f35279m != p300i5.EnumC8067c6.f33992s) goto L12;
     */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo350c(Object obj) {
        boolean z8;
        KeyEvent keyEvent = ((C12294b) obj).f51955a;
        AbstractC5444k.m9028h(keyEvent, "event");
        boolean z9 = true;
        if (!C12293a.m19504a(AbstractC10108l.m16107J(keyEvent.getKeyCode()), C12293a.f51929b)) {
            if (AbstractC12295c.m19546w(keyEvent) != 2) {
                return Boolean.FALSE;
            }
            int keyCode = keyEvent.getKeyCode();
            Long l8 = keyCode != 89 ? keyCode != 90 ? null : 10000L : -10000L;
            C5136g0 c5136g0 = this.f35286t;
            InterfaceC5042c interfaceC5042c = this.f35282p;
            boolean z10 = this.f35281o;
            C5130d0 c5130d0 = this.f35287u;
            if (l8 != null && !z10) {
                interfaceC5042c.mo350c(l8);
                Boolean bool = Boolean.TRUE;
                c5136g0.setValue(bool);
                c5130d0.m8390g(c5130d0.m8389f() + 1);
                return bool;
            }
            C5132e0 c5132e0 = this.f35288v;
            Long m12098z = z10 ? null : AbstractC6773z.m12098z(keyEvent.getKeyCode(), c5132e0.m8391f());
            C5136g0 c5136g02 = this.f35268A;
            InterfaceC5122Z interfaceC5122Z = this.f35292z;
            C5136g0 c5136g03 = this.f35291y;
            C5136g0 c5136g04 = this.f35290x;
            C5136g0 c5136g05 = this.f35289w;
            C5136g0 c5136g06 = this.f35271D;
            C5130d0 c5130d02 = this.f35269B;
            C5130d0 c5130d03 = this.f35272E;
            if (m12098z != null) {
                if (((Boolean) c5136g05.getValue()).booleanValue() || ((Boolean) c5136g04.getValue()).booleanValue() || ((Boolean) c5136g03.getValue()).booleanValue() || ((Boolean) interfaceC5122Z.getValue()).booleanValue() || ((Boolean) c5136g02.getValue()).booleanValue()) {
                    return Boolean.FALSE;
                }
                if (keyEvent.getRepeatCount() == 0) {
                    c5130d02.m8390g(0);
                    c5136g06.setValue(Boolean.valueOf(m12098z.longValue() >= this.f35270C.m8391f()));
                    this.f35283q.mo3i(m12098z, "digit");
                    c5130d03.m8390g(c5130d03.m8389f() + 1);
                    AbstractC5147m.m8423B(c5130d0, 1);
                }
                return Boolean.TRUE;
            }
            if (!AbstractC8197p6.m13785h(AbstractC10108l.m16107J(keyEvent.getKeyCode()))) {
                return Boolean.FALSE;
            }
            if (((Boolean) c5136g05.getValue()).booleanValue() || ((Boolean) c5136g04.getValue()).booleanValue() || ((Boolean) c5136g03.getValue()).booleanValue() || ((Boolean) interfaceC5122Z.getValue()).booleanValue() || ((Boolean) c5136g02.getValue()).booleanValue()) {
                return Boolean.FALSE;
            }
            InterfaceC5122Z interfaceC5122Z2 = this.f35273F;
            if (((Boolean) interfaceC5122Z2.getValue()).booleanValue() && !C12293a.m19504a(AbstractC10108l.m16107J(keyEvent.getKeyCode()), C12293a.f51930c) && !C12293a.m19504a(AbstractC10108l.m16107J(keyEvent.getKeyCode()), C12293a.f51931d)) {
                return Boolean.FALSE;
            }
            InterfaceC5122Z interfaceC5122Z3 = this.f35274G;
            if (AbstractC8276x5.m13846r(interfaceC5122Z3) && (C12293a.m19504a(AbstractC10108l.m16107J(keyEvent.getKeyCode()), C12293a.f51934g) || C12293a.m19504a(AbstractC10108l.m16107J(keyEvent.getKeyCode()), C12293a.f51946s) || C12293a.m19504a(AbstractC10108l.m16107J(keyEvent.getKeyCode()), C12293a.f51927I))) {
                return Boolean.FALSE;
            }
            if (AbstractC8197p6.m13790m(((Boolean) c5136g0.getValue()).booleanValue(), ((Boolean) this.f35275H.getValue()).booleanValue(), ((Boolean) interfaceC5122Z2.getValue()).booleanValue() || ((Boolean) interfaceC5122Z3.getValue()).booleanValue())) {
                AbstractC10980c.m17938t("PlayerSurface TV controls reclaimed key=", C12293a.m19505b(AbstractC10108l.m16107J(keyEvent.getKeyCode())), C3057n0.f11008a);
                this.f35284r.mo15a();
                return Boolean.TRUE;
            }
            long m16107J = AbstractC10108l.m16107J(keyEvent.getKeyCode());
            Boolean bool2 = C12293a.m19504a(m16107J, C12293a.f51933f) ? Boolean.TRUE : C12293a.m19504a(m16107J, C12293a.f51932e) ? Boolean.FALSE : null;
            if (bool2 != null && !((Boolean) c5136g0.getValue()).booleanValue() && !z10) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                C5132e0 c5132e02 = this.f35276I;
                if (elapsedRealtime - c5132e02.m8391f() < 200) {
                    return Boolean.TRUE;
                }
                int m8389f = c5130d02.m8389f();
                c5130d02.m8390g((m8389f <= 0 || elapsedRealtime - c5132e02.m8391f() > 1200) ? 1 : m8389f + 1);
                c5132e02.m8392g(elapsedRealtime);
                c5136g06.setValue(bool2);
                long m13791n = AbstractC8197p6.m13791n(c5130d02.m8389f(), c5132e0.m8391f());
                if (!bool2.booleanValue()) {
                    m13791n = -m13791n;
                }
                interfaceC5042c.mo350c(Long.valueOf(m13791n));
                c5130d03.m8390g(c5130d03.m8389f() + 1);
                return Boolean.TRUE;
            }
            c5130d0.m8390g(c5130d0.m8389f() + 1);
            if (!((Boolean) c5136g0.getValue()).booleanValue() || !C12293a.m19504a(AbstractC10108l.m16107J(keyEvent.getKeyCode()), C12293a.f51930c)) {
                if (((Boolean) c5136g0.getValue()).booleanValue()) {
                    z8 = false;
                } else {
                    C3057n0.f11008a.m5415e("PlayerSurface TV controls opened key=" + C12293a.m19505b(AbstractC10108l.m16107J(keyEvent.getKeyCode())));
                    this.f35278K.setValue(Boolean.valueOf(C12293a.m19504a(AbstractC10108l.m16107J(keyEvent.getKeyCode()), C12293a.f51931d)));
                    c5136g0.setValue(Boolean.TRUE);
                    z8 = true;
                }
                return Boolean.valueOf(z8);
            }
            boolean m10262d = ((C6094b) this.f35285s).m10262d(5);
            boolean z11 = keyEvent.getRepeatCount() > 0;
            if (!m10262d && !z11) {
                C3057n0.f11008a.m5415e("PlayerSurface TV controls closed up");
                c5136g0.setValue(Boolean.FALSE);
                if (!((Boolean) interfaceC5122Z2.getValue()).booleanValue() && !((Boolean) interfaceC5122Z3.getValue()).booleanValue()) {
                    try {
                        this.f35277J.m16366b();
                    } catch (Throwable th) {
                        AbstractC4759u.m7903z(th);
                    }
                }
            }
            return Boolean.TRUE;
        }
        int m19546w = AbstractC12295c.m19546w(keyEvent);
        if (m19546w != 2) {
            if (m19546w == 1) {
                z9 = ((Boolean) this.f35280n.mo15a()).booleanValue();
                return Boolean.valueOf(z9);
            }
            z9 = false;
            return Boolean.valueOf(z9);
        }
    }
}
