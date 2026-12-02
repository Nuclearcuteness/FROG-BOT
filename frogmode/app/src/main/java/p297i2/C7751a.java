package p297i2;

import android.os.Build;
import java.util.Set;
import p199X1.AbstractC5617G;
import p301i6.AbstractC8303B0;
import p301i6.AbstractC8323W;
import p301i6.C8322V;
import p304j$.util.Objects;

/* renamed from: i2.a */
/* loaded from: classes3.dex */
public final class C7751a {

    /* renamed from: d */
    public static final C7751a f31697d;

    /* renamed from: a */
    public final int f31698a;

    /* renamed from: b */
    public final int f31699b;

    /* renamed from: c */
    public final AbstractC8323W f31700c;

    static {
        C7751a c7751a;
        if (Build.VERSION.SDK_INT >= 33) {
            C8322V c8322v = new C8322V(4);
            for (int i8 = 1; i8 <= 10; i8++) {
                c8322v.m13904a(Integer.valueOf(AbstractC5617G.m9314t(i8)));
            }
            c7751a = new C7751a(2, c8322v.m13939i());
        } else {
            c7751a = new C7751a(2, 10);
        }
        f31697d = c7751a;
    }

    public C7751a(int i8, Set set) {
        this.f31698a = i8;
        AbstractC8323W m13942p = AbstractC8323W.m13942p(set);
        this.f31700c = m13942p;
        AbstractC8303B0 it = m13942p.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            i9 = Math.max(i9, Integer.bitCount(((Integer) it.next()).intValue()));
        }
        this.f31699b = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7751a)) {
            return false;
        }
        C7751a c7751a = (C7751a) obj;
        return this.f31698a == c7751a.f31698a && this.f31699b == c7751a.f31699b && Objects.equals(this.f31700c, c7751a.f31700c);
    }

    public final int hashCode() {
        int i8 = ((this.f31698a * 31) + this.f31699b) * 31;
        AbstractC8323W abstractC8323W = this.f31700c;
        return i8 + (abstractC8323W == null ? 0 : abstractC8323W.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.f31698a + ", maxChannelCount=" + this.f31699b + ", channelMasks=" + this.f31700c + "]";
    }

    public C7751a(int i8, int i9) {
        this.f31698a = i8;
        this.f31699b = i9;
        this.f31700c = null;
    }
}
