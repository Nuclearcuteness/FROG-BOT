package p191W2;

import p008B.AbstractC0203L;
import p304j$.util.Objects;

/* renamed from: W2.o */
/* loaded from: classes3.dex */
public final class C5236o extends AbstractC5230i {

    /* renamed from: b */
    public final String f21084b;

    /* renamed from: c */
    public final String f21085c;

    public C5236o(String str, String str2, String str3) {
        super(str);
        this.f21084b = str2;
        this.f21085c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5236o.class == obj.getClass()) {
            C5236o c5236o = (C5236o) obj;
            if (this.f21070a.equals(c5236o.f21070a) && Objects.equals(this.f21084b, c5236o.f21084b) && Objects.equals(this.f21085c, c5236o.f21085c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(527, 31, this.f21070a);
        String str = this.f21084b;
        int hashCode = (m503d + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f21085c;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // p191W2.AbstractC5230i
    public final String toString() {
        return this.f21070a + ": url=" + this.f21085c;
    }
}
