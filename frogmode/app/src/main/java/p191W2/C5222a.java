package p191W2;

import java.util.Arrays;
import p172U1.C4664O;
import p304j$.util.Objects;

/* renamed from: W2.a */
/* loaded from: classes3.dex */
public final class C5222a extends AbstractC5230i {

    /* renamed from: b */
    public final String f21042b;

    /* renamed from: c */
    public final String f21043c;

    /* renamed from: d */
    public final int f21044d;

    /* renamed from: e */
    public final byte[] f21045e;

    public C5222a(String str, String str2, int i8, byte[] bArr) {
        super("APIC");
        this.f21042b = str;
        this.f21043c = str2;
        this.f21044d = i8;
        this.f21045e = bArr;
    }

    @Override // p191W2.AbstractC5230i, p172U1.InterfaceC4666Q
    /* renamed from: a */
    public final void mo7207a(C4664O c4664o) {
        c4664o.m7718a(this.f21044d, this.f21045e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5222a.class == obj.getClass()) {
            C5222a c5222a = (C5222a) obj;
            if (this.f21044d == c5222a.f21044d && Objects.equals(this.f21042b, c5222a.f21042b) && Objects.equals(this.f21043c, c5222a.f21043c) && Arrays.equals(this.f21045e, c5222a.f21045e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i8 = (527 + this.f21044d) * 31;
        String str = this.f21042b;
        int hashCode = (i8 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f21043c;
        return Arrays.hashCode(this.f21045e) + ((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @Override // p191W2.AbstractC5230i
    public final String toString() {
        return this.f21070a + ": mimeType=" + this.f21042b + ", description=" + this.f21043c;
    }
}
