package p125O4;

import java.util.Arrays;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p361p2.AbstractC10575p;

/* renamed from: O4.h3 */
/* loaded from: classes3.dex */
public final class C3392h3 {

    /* renamed from: a */
    public final String f12256a;

    /* renamed from: b */
    public final String f12257b;

    /* renamed from: c */
    public final byte[] f12258c;

    /* renamed from: d */
    public final AbstractC10575p f12259d;

    public C3392h3(String str, String str2, byte[] bArr, AbstractC10575p abstractC10575p) {
        AbstractC5444k.m9028h(str, "requestUrl");
        AbstractC5444k.m9028h(bArr, "bytes");
        this.f12256a = str;
        this.f12257b = str2;
        this.f12258c = bArr;
        this.f12259d = abstractC10575p;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3392h3)) {
            return false;
        }
        C3392h3 c3392h3 = (C3392h3) obj;
        return AbstractC5444k.m9023c(this.f12256a, c3392h3.f12256a) && AbstractC5444k.m9023c(this.f12257b, c3392h3.f12257b) && AbstractC5444k.m9023c(this.f12258c, c3392h3.f12258c) && AbstractC5444k.m9023c(this.f12259d, c3392h3.f12259d);
    }

    public final int hashCode() {
        return this.f12259d.hashCode() + ((Arrays.hashCode(this.f12258c) + AbstractC0203L.m503d(this.f12256a.hashCode() * 31, 31, this.f12257b)) * 31);
    }

    public final String toString() {
        String arrays = Arrays.toString(this.f12258c);
        StringBuilder sb = new StringBuilder("Manifest(requestUrl=");
        sb.append(this.f12256a);
        sb.append(", effectiveUrl=");
        AbstractC0203L.m525z(sb, this.f12257b, ", bytes=", arrays, ", playlist=");
        sb.append(this.f12259d);
        sb.append(")");
        return sb.toString();
    }
}
