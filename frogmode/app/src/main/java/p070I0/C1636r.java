package p070I0;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import com.google.android.gms.internal.cast.AbstractC6577C;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p145R.C3719g;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.C5128c0;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p206Y.C5707d;
import p333m0.AbstractC10108l;
import p342n0.C10243b;
import p350o0.C10334d;
import p420w4.AbstractC11802e0;
import p445z3.C12363D;
import p446z4.C12447k;

/* renamed from: I0.r */
/* loaded from: classes.dex */
public final /* synthetic */ class C1636r extends AbstractC5442i implements InterfaceC5042c {

    /* renamed from: u */
    public final /* synthetic */ int f5700u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1636r(int i8, Object obj, Class cls, String str, String str2, int i9, int i10) {
        super(i8, i9, cls, obj, str, str2);
        this.f5700u = i10;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        boolean z8;
        float m8386f;
        switch (this.f5700u) {
            case 0:
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) obj;
                C5707d c5707d = ((C1660z) this.f22094n).f5760C0;
                if (!c5707d.m9508h(interfaceC5040a)) {
                    c5707d.m9502b(interfaceC5040a);
                }
                return C0900B.f3255a;
            case 1:
                int i8 = ((C10243b) obj).f43688a;
                C1660z c1660z = (C1660z) this.f22094n;
                c1660z.getClass();
                if (i8 != 7 && i8 != 8) {
                    Integer m16144w0 = AbstractC10108l.m16144w0(i8);
                    if (m16144w0 == null) {
                        throw new IllegalStateException("Invalid focus direction");
                    }
                    int intValue = m16144w0.intValue();
                    C10334d m3574A = c1660z.m3574A();
                    Rect m11704Q = m3574A != null ? AbstractC6577C.m11704Q(m3574A) : null;
                    FocusFinder focusFinder = FocusFinder.getInstance();
                    View findNextFocus = m11704Q == null ? focusFinder.findNextFocus(c1660z, c1660z.findFocus(), intValue) : focusFinder.findNextFocusFromRect(c1660z, m11704Q, intValue);
                    if (findNextFocus != null) {
                        z8 = AbstractC10108l.m16141t0(findNextFocus, Integer.valueOf(intValue), m11704Q);
                        return Boolean.valueOf(z8);
                    }
                }
                z8 = false;
                return Boolean.valueOf(z8);
            case 2:
                return ((C12447k) this.f22094n).m19688f((InterfaceC2717d) obj);
            case 3:
                float floatValue = ((Number) obj).floatValue();
                C3719g c3719g = (C3719g) this.f22094n;
                if (!c3719g.m6880b()) {
                    C5128c0 c5128c0 = c3719g.f13494f;
                    float m8386f2 = c5128c0.m8386f() + floatValue;
                    if (m8386f2 < 0.0f) {
                        m8386f2 = 0.0f;
                    }
                    float m8386f3 = m8386f2 - c5128c0.m8386f();
                    c5128c0.m8387g(m8386f2);
                    float m6879a = c3719g.m6879a();
                    C5128c0 c5128c02 = c3719g.f13495g;
                    if (m6879a <= c5128c02.m8386f()) {
                        m8386f = c3719g.m6879a();
                    } else {
                        float abs = Math.abs(c3719g.m6879a() / c5128c02.m8386f()) - 1.0f;
                        r2 = abs >= 0.0f ? abs : 0.0f;
                        if (r2 > 2.0f) {
                            r2 = 2.0f;
                        }
                        m8386f = (c5128c02.m8386f() * (r2 - (((float) Math.pow(r2, 2)) / 4))) + c5128c02.m8386f();
                    }
                    c3719g.f13493e.m8387g(m8386f);
                    r2 = m8386f3;
                }
                return Float.valueOf(r2);
            default:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "p0");
                AbstractC11802e0.m19023h((C12363D) this.f22094n, str);
                return C0900B.f3255a;
        }
    }
}
