package p411v3;

import p064H2.C1426f;
import p188W.AbstractC5147m;
import p304j$.util.Objects;

/* renamed from: v3.f0 */
/* loaded from: classes3.dex */
public final class C11501f0 {

    /* renamed from: a */
    public final int f48872a;

    /* renamed from: b */
    public final String f48873b;

    /* renamed from: c */
    public final String f48874c;

    /* renamed from: d */
    public final int f48875d;

    public C11501f0(int i8, int i9, String str, String str2) {
        this.f48872a = i8;
        this.f48873b = str;
        this.f48874c = str2;
        this.f48875d = i9;
    }

    /* renamed from: a */
    public final C1426f m18753a() {
        C1426f c1426f = new C1426f(7, (byte) 0);
        c1426f.f4955b = this.f48872a;
        c1426f.f4957d = this.f48873b;
        c1426f.f4958e = this.f48874c;
        c1426f.f4956c = this.f48875d;
        return c1426f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11501f0)) {
            return false;
        }
        C11501f0 c11501f0 = (C11501f0) obj;
        return this.f48872a == c11501f0.f48872a && Objects.equals(this.f48873b, c11501f0.f48873b) && Objects.equals(this.f48874c, c11501f0.f48874c) && this.f48875d == c11501f0.f48875d;
    }

    public final int hashCode() {
        int i8 = this.f48872a * 31;
        String str = this.f48873b;
        int hashCode = (i8 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f48874c;
        return ((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f48875d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransformationRequest{outputHeight=");
        sb.append(this.f48872a);
        sb.append(", audioMimeType='");
        sb.append(this.f48873b);
        sb.append("', videoMimeType='");
        sb.append(this.f48874c);
        sb.append("', hdrMode=");
        return AbstractC5147m.m8446q(sb, this.f48875d, '}');
    }
}
