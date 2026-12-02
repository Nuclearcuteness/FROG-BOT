package p091K4;

import p195W6.AbstractC5444k;

/* renamed from: K4.h9 */
/* loaded from: classes3.dex */
public final class C2457h9 {

    /* renamed from: a */
    public final int f8899a;

    /* renamed from: b */
    public final String f8900b;

    /* renamed from: c */
    public final Integer f8901c;

    public C2457h9(int i8, Integer num, String str) {
        this.f8899a = i8;
        this.f8900b = str;
        this.f8901c = num;
    }

    /* renamed from: a */
    public final int m4667a() {
        return this.f8899a;
    }

    /* renamed from: b */
    public final Integer m4668b() {
        return this.f8901c;
    }

    /* renamed from: c */
    public final String m4669c() {
        return this.f8900b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2457h9)) {
            return false;
        }
        C2457h9 c2457h9 = (C2457h9) obj;
        return this.f8899a == c2457h9.f8899a && AbstractC5444k.m9023c(this.f8900b, c2457h9.f8900b) && AbstractC5444k.m9023c(this.f8901c, c2457h9.f8901c);
    }

    public final int hashCode() {
        int i8 = this.f8899a * 31;
        String str = this.f8900b;
        int hashCode = (i8 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f8901c;
        return hashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "MediaListProgressUpdate(progress=" + this.f8899a + ", status=" + this.f8900b + ", repeat=" + this.f8901c + ")";
    }

    public /* synthetic */ C2457h9(int i8, String str) {
        this(i8, null, str);
    }
}
