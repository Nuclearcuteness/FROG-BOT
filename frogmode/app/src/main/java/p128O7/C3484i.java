package p128O7;

import p195W6.AbstractC5444k;

/* renamed from: O7.i */
/* loaded from: classes.dex */
public final class C3484i {

    /* renamed from: a */
    public final boolean f12629a;

    /* renamed from: b */
    public final Integer f12630b;

    /* renamed from: c */
    public final boolean f12631c;

    /* renamed from: d */
    public final Integer f12632d;

    /* renamed from: e */
    public final boolean f12633e;

    /* renamed from: f */
    public final boolean f12634f;

    public C3484i(boolean z8, Integer num, boolean z9, Integer num2, boolean z10, boolean z11) {
        this.f12629a = z8;
        this.f12630b = num;
        this.f12631c = z9;
        this.f12632d = num2;
        this.f12633e = z10;
        this.f12634f = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3484i)) {
            return false;
        }
        C3484i c3484i = (C3484i) obj;
        return this.f12629a == c3484i.f12629a && AbstractC5444k.m9023c(this.f12630b, c3484i.f12630b) && this.f12631c == c3484i.f12631c && AbstractC5444k.m9023c(this.f12632d, c3484i.f12632d) && this.f12633e == c3484i.f12633e && this.f12634f == c3484i.f12634f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        boolean z8 = this.f12629a;
        int i8 = z8;
        if (z8 != 0) {
            i8 = 1;
        }
        int i9 = i8 * 31;
        Integer num = this.f12630b;
        int hashCode = (i9 + (num == null ? 0 : num.hashCode())) * 31;
        boolean z9 = this.f12631c;
        int i10 = z9;
        if (z9 != 0) {
            i10 = 1;
        }
        int i11 = (hashCode + i10) * 31;
        Integer num2 = this.f12632d;
        int hashCode2 = (i11 + (num2 != null ? num2.hashCode() : 0)) * 31;
        boolean z10 = this.f12633e;
        int i12 = z10;
        if (z10 != 0) {
            i12 = 1;
        }
        int i13 = (hashCode2 + i12) * 31;
        boolean z11 = this.f12634f;
        return i13 + (z11 ? 1 : z11 ? 1 : 0);
    }

    public final String toString() {
        return "WebSocketExtensions(perMessageDeflate=" + this.f12629a + ", clientMaxWindowBits=" + this.f12630b + ", clientNoContextTakeover=" + this.f12631c + ", serverMaxWindowBits=" + this.f12632d + ", serverNoContextTakeover=" + this.f12633e + ", unknownValues=" + this.f12634f + ')';
    }
}
