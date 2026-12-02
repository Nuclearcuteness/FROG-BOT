package p005A4;

import java.util.List;
import p008B.AbstractC0203L;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: A4.w */
/* loaded from: classes3.dex */
public final class C0175w {
    public static final C0174v Companion = new C0174v();

    /* renamed from: g */
    public static final InterfaceC0908g[] f621g = {null, null, null, null, null, AbstractC12295c.m19506A(EnumC0909h.f3265n, new C0159g(5))};

    /* renamed from: a */
    public final String f622a;

    /* renamed from: b */
    public final int f623b;

    /* renamed from: c */
    public final String f624c;

    /* renamed from: d */
    public final String f625d;

    /* renamed from: e */
    public final String f626e;

    /* renamed from: f */
    public final List f627f;

    public /* synthetic */ C0175w(int i8, String str, int i9, String str2, String str3, String str4, List list) {
        this.f622a = (i8 & 1) == 0 ? "pbkdf2-hmac-sha256" : str;
        if ((i8 & 2) == 0) {
            this.f623b = 210000;
        } else {
            this.f623b = i9;
        }
        if ((i8 & 4) == 0) {
            this.f624c = "";
        } else {
            this.f624c = str2;
        }
        if ((i8 & 8) == 0) {
            this.f625d = "";
        } else {
            this.f625d = str3;
        }
        if ((i8 & 16) == 0) {
            this.f626e = "";
        } else {
            this.f626e = str4;
        }
        if ((i8 & 32) == 0) {
            this.f627f = C1157z.f3959m;
        } else {
            this.f627f = list;
        }
    }

    /* renamed from: a */
    public final List m420a() {
        return this.f627f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0175w)) {
            return false;
        }
        C0175w c0175w = (C0175w) obj;
        return AbstractC5444k.m9023c(this.f622a, c0175w.f622a) && this.f623b == c0175w.f623b && AbstractC5444k.m9023c(this.f624c, c0175w.f624c) && AbstractC5444k.m9023c(this.f625d, c0175w.f625d) && AbstractC5444k.m9023c(this.f626e, c0175w.f626e) && AbstractC5444k.m9023c(this.f627f, c0175w.f627f);
    }

    public final int hashCode() {
        return this.f627f.hashCode() + AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(((this.f622a.hashCode() * 31) + this.f623b) * 31, 31, this.f624c), 31, this.f625d), 31, this.f626e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SealedCredentials(kdf=");
        sb.append(this.f622a);
        sb.append(", iterations=");
        sb.append(this.f623b);
        sb.append(", salt=");
        sb.append(this.f624c);
        sb.append(", iv=");
        sb.append(this.f625d);
        sb.append(", ciphertext=");
        sb.append(this.f626e);
        sb.append(", services=");
        return AbstractC0165m.m379B(sb, this.f627f, ")");
    }

    public C0175w(String str, int i8, String str2, String str3, String str4, List list) {
        AbstractC5444k.m9028h(str2, "salt");
        AbstractC5444k.m9028h(str3, "iv");
        AbstractC5444k.m9028h(str4, "ciphertext");
        AbstractC5444k.m9028h(list, "services");
        this.f622a = str;
        this.f623b = i8;
        this.f624c = str2;
        this.f625d = str3;
        this.f626e = str4;
        this.f627f = list;
    }
}
