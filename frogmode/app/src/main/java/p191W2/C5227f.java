package p191W2;

import java.util.Arrays;
import p304j$.util.Objects;

/* renamed from: W2.f */
/* loaded from: classes3.dex */
public final class C5227f extends AbstractC5230i {

    /* renamed from: b */
    public final String f21061b;

    /* renamed from: c */
    public final String f21062c;

    /* renamed from: d */
    public final String f21063d;

    /* renamed from: e */
    public final byte[] f21064e;

    public C5227f(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f21061b = str;
        this.f21062c = str2;
        this.f21063d = str3;
        this.f21064e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5227f.class == obj.getClass()) {
            C5227f c5227f = (C5227f) obj;
            if (Objects.equals(this.f21061b, c5227f.f21061b) && Objects.equals(this.f21062c, c5227f.f21062c) && Objects.equals(this.f21063d, c5227f.f21063d) && Arrays.equals(this.f21064e, c5227f.f21064e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f21061b;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f21062c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f21063d;
        return Arrays.hashCode(this.f21064e) + ((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @Override // p191W2.AbstractC5230i
    public final String toString() {
        return this.f21070a + ": mimeType=" + this.f21061b + ", filename=" + this.f21062c + ", description=" + this.f21063d;
    }
}
