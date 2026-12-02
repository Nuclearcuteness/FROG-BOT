package p091K4;

import java.util.ArrayList;
import java.util.List;
import p005A4.AbstractC0165m;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p048F4.C1084a;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: K4.L9 */
/* loaded from: classes3.dex */
public final class C2157L9 {
    public static final C2143K9 Companion = new C2143K9();

    /* renamed from: f */
    public static final InterfaceC0908g[] f7833f = {null, null, null, null, AbstractC12295c.m19506A(EnumC0909h.f3265n, new C1084a(29))};

    /* renamed from: a */
    public final String f7834a;

    /* renamed from: b */
    public final String f7835b;

    /* renamed from: c */
    public final boolean f7836c;

    /* renamed from: d */
    public final String f7837d;

    /* renamed from: e */
    public final List f7838e;

    public /* synthetic */ C2157L9(int i8, String str, String str2, boolean z8, String str3, List list) {
        if ((i8 & 1) == 0) {
            this.f7834a = null;
        } else {
            this.f7834a = str;
        }
        if ((i8 & 2) == 0) {
            this.f7835b = null;
        } else {
            this.f7835b = str2;
        }
        if ((i8 & 4) == 0) {
            this.f7836c = false;
        } else {
            this.f7836c = z8;
        }
        if ((i8 & 8) == 0) {
            this.f7837d = null;
        } else {
            this.f7837d = str3;
        }
        if ((i8 & 16) == 0) {
            this.f7838e = C1157z.f3959m;
        } else {
            this.f7838e = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2157L9)) {
            return false;
        }
        C2157L9 c2157l9 = (C2157L9) obj;
        return AbstractC5444k.m9023c(this.f7834a, c2157l9.f7834a) && AbstractC5444k.m9023c(this.f7835b, c2157l9.f7835b) && this.f7836c == c2157l9.f7836c && AbstractC5444k.m9023c(this.f7837d, c2157l9.f7837d) && AbstractC5444k.m9023c(this.f7838e, c2157l9.f7838e);
    }

    public final int hashCode() {
        String str = this.f7834a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f7835b;
        int hashCode2 = (((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.f7836c ? 1231 : 1237)) * 31;
        String str3 = this.f7837d;
        return this.f7838e.hashCode() + ((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OnePaceFileGroup(sub=");
        sb.append(this.f7834a);
        sb.append(", dub=");
        sb.append(this.f7835b);
        sb.append(", closedCaptions=");
        sb.append(this.f7836c);
        sb.append(", variant=");
        sb.append(this.f7837d);
        sb.append(", files=");
        return AbstractC0165m.m379B(sb, this.f7838e, ")");
    }

    public C2157L9(String str, String str2, boolean z8, String str3, ArrayList arrayList) {
        this.f7834a = str;
        this.f7835b = str2;
        this.f7836c = z8;
        this.f7837d = str3;
        this.f7838e = arrayList;
    }
}
