package p066H4;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: H4.y */
/* loaded from: classes3.dex */
public final class C1472y implements InterfaceC1439A {

    /* renamed from: a */
    public final String f5145a;

    /* renamed from: b */
    public final int f5146b;

    public C1472y(String str, int i8) {
        AbstractC5444k.m9028h(str, "message");
        this.f5145a = str;
        this.f5146b = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1472y)) {
            return false;
        }
        C1472y c1472y = (C1472y) obj;
        return AbstractC5444k.m9023c(this.f5145a, c1472y.f5145a) && this.f5146b == c1472y.f5146b;
    }

    public final int hashCode() {
        return (this.f5145a.hashCode() * 31) + this.f5146b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rejected(message=");
        sb.append(this.f5145a);
        sb.append(", status=");
        return AbstractC0203L.m514o(sb, this.f5146b, ")");
    }
}
