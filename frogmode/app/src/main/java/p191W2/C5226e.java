package p191W2;

import p304j$.util.Objects;

/* renamed from: W2.e */
/* loaded from: classes3.dex */
public final class C5226e extends AbstractC5230i {

    /* renamed from: b */
    public final String f21058b;

    /* renamed from: c */
    public final String f21059c;

    /* renamed from: d */
    public final String f21060d;

    public C5226e(String str, String str2, String str3) {
        super("COMM");
        this.f21058b = str;
        this.f21059c = str2;
        this.f21060d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5226e.class == obj.getClass()) {
            C5226e c5226e = (C5226e) obj;
            if (Objects.equals(this.f21059c, c5226e.f21059c) && Objects.equals(this.f21058b, c5226e.f21058b) && Objects.equals(this.f21060d, c5226e.f21060d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f21058b;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f21059c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f21060d;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // p191W2.AbstractC5230i
    public final String toString() {
        return this.f21070a + ": language=" + this.f21058b + ", description=" + this.f21059c + ", text=" + this.f21060d;
    }
}
