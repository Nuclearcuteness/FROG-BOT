package p191W2;

import p304j$.util.Objects;

/* renamed from: W2.k */
/* loaded from: classes3.dex */
public final class C5232k extends AbstractC5230i {

    /* renamed from: b */
    public final String f21072b;

    /* renamed from: c */
    public final String f21073c;

    /* renamed from: d */
    public final String f21074d;

    public C5232k(String str, String str2, String str3) {
        super("----");
        this.f21072b = str;
        this.f21073c = str2;
        this.f21074d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5232k.class == obj.getClass()) {
            C5232k c5232k = (C5232k) obj;
            if (Objects.equals(this.f21073c, c5232k.f21073c) && Objects.equals(this.f21072b, c5232k.f21072b) && Objects.equals(this.f21074d, c5232k.f21074d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f21072b;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f21073c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f21074d;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // p191W2.AbstractC5230i
    public final String toString() {
        return this.f21070a + ": domain=" + this.f21072b + ", description=" + this.f21073c;
    }
}
