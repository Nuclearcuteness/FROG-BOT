package p112N;

import p078J.EnumC1835V;
import p271f3.AbstractC7166j;
import p350o0.C10333c;
import p407v.AbstractC11375i;

/* renamed from: N.z */
/* loaded from: classes3.dex */
public final class C3152z {

    /* renamed from: a */
    public final EnumC1835V f11292a;

    /* renamed from: b */
    public final long f11293b;

    /* renamed from: c */
    public final int f11294c;

    /* renamed from: d */
    public final boolean f11295d;

    public C3152z(EnumC1835V enumC1835V, long j8, int i8, boolean z8) {
        this.f11292a = enumC1835V;
        this.f11293b = j8;
        this.f11294c = i8;
        this.f11295d = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3152z)) {
            return false;
        }
        C3152z c3152z = (C3152z) obj;
        return this.f11292a == c3152z.f11292a && C10333c.m16530c(this.f11293b, c3152z.f11293b) && this.f11294c == c3152z.f11294c && this.f11295d == c3152z.f11295d;
    }

    public final int hashCode() {
        return ((AbstractC11375i.m18602c(this.f11294c) + ((AbstractC7166j.m12518l(this.f11293b) + (this.f11292a.hashCode() * 31)) * 31)) * 31) + (this.f11295d ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionHandleInfo(handle=");
        sb.append(this.f11292a);
        sb.append(", position=");
        sb.append((Object) C10333c.m16539l(this.f11293b));
        sb.append(", anchor=");
        int i8 = this.f11294c;
        sb.append(i8 != 1 ? i8 != 2 ? i8 != 3 ? "null" : "Right" : "Middle" : "Left");
        sb.append(", visible=");
        sb.append(this.f11295d);
        sb.append(')');
        return sb.toString();
    }
}
