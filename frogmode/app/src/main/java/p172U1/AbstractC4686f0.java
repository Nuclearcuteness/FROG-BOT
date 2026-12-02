package p172U1;

import android.os.Bundle;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;
import p349o.AbstractC10303E;

/* renamed from: U1.f0 */
/* loaded from: classes3.dex */
public abstract class AbstractC4686f0 {

    /* renamed from: a */
    public static final String f18333a;

    static {
        String str = AbstractC5617G.f22445a;
        f18333a = Integer.toString(0, 36);
    }

    /* renamed from: a */
    public static AbstractC4686f0 m7768a(Bundle bundle) {
        String str = f18333a;
        int i8 = bundle.getInt(str, -1);
        if (i8 == 0) {
            String str2 = C4721x.f18702d;
            AbstractC3489c.m6489z(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(C4721x.f18702d, false) ? new C4721x(bundle.getBoolean(C4721x.f18703e, false)) : new C4721x();
        }
        if (i8 == 1) {
            String str3 = C4671W.f18244c;
            AbstractC3489c.m6489z(bundle.getInt(str, -1) == 1);
            float f8 = bundle.getFloat(C4671W.f18244c, -1.0f);
            return f8 == -1.0f ? new C4671W() : new C4671W(f8);
        }
        if (i8 != 2) {
            if (i8 != 3) {
                throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "Unknown RatingType: "));
            }
            String str4 = C4696k0.f18380d;
            AbstractC3489c.m6489z(bundle.getInt(str, -1) == 3);
            return bundle.getBoolean(C4696k0.f18380d, false) ? new C4696k0(bundle.getBoolean(C4696k0.f18381e, false)) : new C4696k0();
        }
        String str5 = C4690h0.f18354d;
        AbstractC3489c.m6489z(bundle.getInt(str, -1) == 2);
        int i9 = bundle.getInt(C4690h0.f18354d, 5);
        float f9 = bundle.getFloat(C4690h0.f18355e, -1.0f);
        return f9 == -1.0f ? new C4690h0(i9) : new C4690h0(i9, f9);
    }

    /* renamed from: b */
    public abstract boolean mo7746b();

    /* renamed from: c */
    public abstract Bundle mo7747c();
}
