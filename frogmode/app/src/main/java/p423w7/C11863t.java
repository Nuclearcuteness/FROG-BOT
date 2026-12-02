package p423w7;

import java.io.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p195W6.AbstractC5444k;
import p395t2.AbstractC10980c;
import p431x7.AbstractC11910J;

/* renamed from: w7.t */
/* loaded from: classes.dex */
public final class C11863t extends AbstractC11841E {

    /* renamed from: m */
    public final boolean f50177m;

    /* renamed from: n */
    public final SerialDescriptor f50178n;

    /* renamed from: o */
    public final String f50179o;

    public C11863t(Serializable serializable, boolean z8, SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serializable, "body");
        this.f50177m = z8;
        this.f50178n = serialDescriptor;
        this.f50179o = serializable.toString();
        if (serialDescriptor != null && !serialDescriptor.mo15780g()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    @Override // p423w7.AbstractC11841E
    /* renamed from: a */
    public final String mo19035a() {
        return this.f50179o;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C11863t.class != obj.getClass()) {
            return false;
        }
        C11863t c11863t = (C11863t) obj;
        return this.f50177m == c11863t.f50177m && AbstractC5444k.m9023c(this.f50179o, c11863t.f50179o);
    }

    @Override // p423w7.AbstractC11841E
    /* renamed from: h */
    public final boolean mo19036h() {
        return this.f50177m;
    }

    public final int hashCode() {
        return this.f50179o.hashCode() + (AbstractC10980c.m17930l(this.f50177m) * 31);
    }

    @Override // p423w7.AbstractC11841E
    public final String toString() {
        boolean z8 = this.f50177m;
        String str = this.f50179o;
        if (!z8) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        AbstractC11910J.m19092a(sb, str);
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "toString(...)");
        return sb2;
    }
}
