package p344n2;

import android.text.TextUtils;

/* renamed from: n2.r */
/* loaded from: classes3.dex */
public final class C10288r {

    /* renamed from: a */
    public final int f43924a;

    /* renamed from: b */
    public final int f43925b;

    /* renamed from: c */
    public final String f43926c;

    /* renamed from: d */
    public final String f43927d;

    /* renamed from: e */
    public final String f43928e;

    /* renamed from: f */
    public final String f43929f;

    public C10288r(int i8, int i9, String str, String str2, String str3, String str4) {
        this.f43924a = i8;
        this.f43925b = i9;
        this.f43926c = str;
        this.f43927d = str2;
        this.f43928e = str3;
        this.f43929f = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C10288r.class == obj.getClass()) {
            C10288r c10288r = (C10288r) obj;
            if (this.f43924a == c10288r.f43924a && this.f43925b == c10288r.f43925b && TextUtils.equals(this.f43926c, c10288r.f43926c) && TextUtils.equals(this.f43927d, c10288r.f43927d) && TextUtils.equals(this.f43928e, c10288r.f43928e) && TextUtils.equals(this.f43929f, c10288r.f43929f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i8 = ((this.f43924a * 31) + this.f43925b) * 31;
        String str = this.f43926c;
        int hashCode = (i8 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f43927d;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f43928e;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f43929f;
        return hashCode3 + (str4 != null ? str4.hashCode() : 0);
    }
}
