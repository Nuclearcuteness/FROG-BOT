package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.J2 */
/* loaded from: classes3.dex */
public final class C6608J2 {

    /* renamed from: a */
    public final AbstractC6662X1 f26837a;

    /* renamed from: b */
    public final String f26838b;

    /* renamed from: c */
    public final Object[] f26839c;

    /* renamed from: d */
    public final int f26840d;

    public C6608J2(AbstractC6662X1 abstractC6662X1, String str, Object[] objArr) {
        this.f26837a = abstractC6662X1;
        this.f26838b = str;
        this.f26839c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f26840d = charAt;
            return;
        }
        int i8 = charAt & 8191;
        int i9 = 13;
        int i10 = 1;
        while (true) {
            int i11 = i10 + 1;
            char charAt2 = str.charAt(i10);
            if (charAt2 < 55296) {
                this.f26840d = i8 | (charAt2 << i9);
                return;
            } else {
                i8 |= (charAt2 & 8191) << i9;
                i9 += 13;
                i10 = i11;
            }
        }
    }

    /* renamed from: a */
    public final int m11823a() {
        int i8 = this.f26840d;
        if ((i8 & 1) != 0) {
            return 1;
        }
        return (i8 & 4) == 4 ? 3 : 2;
    }
}
