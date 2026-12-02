package p091K4;

import java.util.ArrayList;
import p195W6.AbstractC5444k;

/* renamed from: K4.Ic */
/* loaded from: classes3.dex */
public final class C2118Ic {

    /* renamed from: a */
    public final String f7672a;

    /* renamed from: b */
    public final String f7673b;

    /* renamed from: c */
    public final String f7674c;

    /* renamed from: d */
    public final ArrayList f7675d;

    public C2118Ic(String str, String str2, String str3, ArrayList arrayList) {
        this.f7672a = str;
        this.f7673b = str2;
        this.f7674c = str3;
        this.f7675d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2118Ic)) {
            return false;
        }
        C2118Ic c2118Ic = (C2118Ic) obj;
        return AbstractC5444k.m9023c(this.f7672a, c2118Ic.f7672a) && AbstractC5444k.m9023c(this.f7673b, c2118Ic.f7673b) && AbstractC5444k.m9023c(this.f7674c, c2118Ic.f7674c) && this.f7675d.equals(c2118Ic.f7675d);
    }

    public final int hashCode() {
        String str = this.f7672a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f7673b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f7674c;
        return this.f7675d.hashCode() + ((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "MediaResult(mediaId=" + this.f7672a + ", playlist=" + this.f7673b + ", hardSubEn=" + this.f7674c + ", subtitles=" + this.f7675d + ")";
    }
}
