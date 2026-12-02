package p317k2;

import p304j$.util.Objects;

/* renamed from: k2.i */
/* loaded from: classes3.dex */
public final class C8980i {

    /* renamed from: a */
    public final String f37603a;

    /* renamed from: b */
    public final String f37604b;

    /* renamed from: c */
    public final String f37605c;

    /* renamed from: d */
    public final String f37606d;

    /* renamed from: e */
    public final String f37607e;

    public C8980i(String str, String str2, String str3, String str4, String str5) {
        this.f37603a = str;
        this.f37604b = str2;
        this.f37605c = str3;
        this.f37606d = str4;
        this.f37607e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8980i)) {
            return false;
        }
        C8980i c8980i = (C8980i) obj;
        return Objects.equals(this.f37603a, c8980i.f37603a) && Objects.equals(this.f37604b, c8980i.f37604b) && Objects.equals(this.f37605c, c8980i.f37605c) && Objects.equals(this.f37606d, c8980i.f37606d) && Objects.equals(this.f37607e, c8980i.f37607e);
    }

    public final int hashCode() {
        String str = this.f37603a;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f37604b;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f37605c;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f37606d;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f37607e;
        return hashCode4 + (str5 != null ? str5.hashCode() : 0);
    }
}
