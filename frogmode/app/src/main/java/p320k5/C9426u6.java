package p320k5;

import java.util.UUID;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p193W4.C5359i2;
import p193W4.C5411w;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;
import p414v7.AbstractC11572P;

/* renamed from: k5.u6 */
/* loaded from: classes3.dex */
public final class C9426u6 {
    public static final C9417t6 Companion = new C9417t6();

    /* renamed from: a */
    public final C5359i2 f39799a;

    /* renamed from: b */
    public final C5411w f39800b;

    public /* synthetic */ C9426u6(int i8, C5359i2 c5359i2, C5411w c5411w) {
        if (3 != (i8 & 3)) {
            AbstractC11572P.m18854e(i8, 3, C9408s6.INSTANCE.getDescriptor());
            throw null;
        }
        this.f39799a = c5359i2;
        this.f39800b = c5411w;
    }

    /* renamed from: a */
    public final String m15655a(int i8) {
        C5359i2 c5359i2 = this.f39799a;
        byte[] bytes = AbstractC1147p.m2306R0(AbstractC1148q.m2345h0(c5359i2.f21757c, c5359i2.f21756b, this.f39800b.f22018b), WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR, null, null, 0, null, null, 62).getBytes(AbstractC7034a.f28352a);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        return "m2-i" + i8 + "-ch" + UUID.nameUUIDFromBytes(bytes);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9426u6)) {
            return false;
        }
        C9426u6 c9426u6 = (C9426u6) obj;
        return AbstractC5444k.m9023c(this.f39799a, c9426u6.f39799a) && AbstractC5444k.m9023c(this.f39800b, c9426u6.f39800b);
    }

    public final int hashCode() {
        return this.f39800b.hashCode() + (this.f39799a.hashCode() * 31);
    }

    public final String toString() {
        return "OfflineChapter(source=" + this.f39799a + ", chapter=" + this.f39800b + ")";
    }

    public C9426u6(C5359i2 c5359i2, C5411w c5411w) {
        AbstractC5444k.m9028h(c5359i2, "source");
        AbstractC5444k.m9028h(c5411w, "chapter");
        this.f39799a = c5359i2;
        this.f39800b = c5411w;
    }
}
