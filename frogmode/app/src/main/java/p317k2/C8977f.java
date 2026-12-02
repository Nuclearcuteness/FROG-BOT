package p317k2;

import p304j$.util.Objects;

/* renamed from: k2.f */
/* loaded from: classes3.dex */
public final class C8977f {

    /* renamed from: a */
    public final String f37592a;

    /* renamed from: b */
    public final String f37593b;

    /* renamed from: c */
    public final String f37594c;

    public C8977f(String str, String str2, String str3) {
        this.f37592a = str;
        this.f37593b = str2;
        this.f37594c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C8977f.class == obj.getClass()) {
            C8977f c8977f = (C8977f) obj;
            if (Objects.equals(this.f37592a, c8977f.f37592a) && Objects.equals(this.f37593b, c8977f.f37593b) && Objects.equals(this.f37594c, c8977f.f37594c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f37592a.hashCode() * 31;
        String str = this.f37593b;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f37594c;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }
}
