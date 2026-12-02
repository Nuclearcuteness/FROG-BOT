package p430x6;

import java.util.HashMap;
import p195W6.AbstractC5444k;
import p395t2.AbstractC10980c;
import p422w6.C11835b;

/* renamed from: x6.b */
/* loaded from: classes.dex */
public final class C11900b {

    /* renamed from: a */
    public final double f50304a;

    /* renamed from: b */
    public final double f50305b;

    /* renamed from: c */
    public final C11835b f50306c;

    /* renamed from: d */
    public final HashMap f50307d = new HashMap();

    public C11900b(double d8, double d9, C11835b c11835b) {
        this.f50304a = d8;
        this.f50305b = d9;
        this.f50306c = c11835b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11900b)) {
            return false;
        }
        C11900b c11900b = (C11900b) obj;
        return Double.compare(this.f50304a, c11900b.f50304a) == 0 && Double.compare(this.f50305b, c11900b.f50305b) == 0 && AbstractC5444k.m9023c(this.f50306c, c11900b.f50306c);
    }

    public final int hashCode() {
        return ((AbstractC10980c.m17927i(this.f50305b) + (AbstractC10980c.m17927i(this.f50304a) * 31)) * 31) + this.f50306c.f50115a;
    }

    public final String toString() {
        return "TonalPalette(hue=" + this.f50304a + ", chroma=" + this.f50305b + ", keyColor=" + this.f50306c + ")";
    }
}
