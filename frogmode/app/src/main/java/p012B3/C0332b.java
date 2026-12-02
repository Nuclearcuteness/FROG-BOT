package p012B3;

/* renamed from: B3.b */
/* loaded from: classes3.dex */
public final class C0332b {

    /* renamed from: a */
    public final int f1090a;

    /* renamed from: b */
    public int f1091b;

    /* renamed from: c */
    public int f1092c;

    /* renamed from: d */
    public int f1093d;

    /* renamed from: e */
    public int f1094e;

    /* renamed from: f */
    public int f1095f;

    /* renamed from: g */
    public int f1096g;

    /* renamed from: h */
    public int f1097h;

    /* renamed from: i */
    public int f1098i;

    /* renamed from: j */
    public final /* synthetic */ C0333c f1099j;

    public C0332b(C0333c c0333c, int i8, int i9) {
        this.f1099j = c0333c;
        this.f1090a = i8;
        this.f1091b = i9;
        m842a();
    }

    /* renamed from: a */
    public final void m842a() {
        C0333c c0333c = this.f1099j;
        int[] iArr = c0333c.f1101a;
        int[] iArr2 = c0333c.f1102b;
        int i8 = Integer.MAX_VALUE;
        int i9 = Integer.MAX_VALUE;
        int i10 = Integer.MAX_VALUE;
        int i11 = Integer.MIN_VALUE;
        int i12 = Integer.MIN_VALUE;
        int i13 = Integer.MIN_VALUE;
        int i14 = 0;
        for (int i15 = this.f1090a; i15 <= this.f1091b; i15++) {
            int i16 = iArr[i15];
            i14 += iArr2[i16];
            int i17 = (i16 >> 10) & 31;
            int i18 = (i16 >> 5) & 31;
            int i19 = i16 & 31;
            if (i17 > i11) {
                i11 = i17;
            }
            if (i17 < i8) {
                i8 = i17;
            }
            if (i18 > i12) {
                i12 = i18;
            }
            if (i18 < i9) {
                i9 = i18;
            }
            if (i19 > i13) {
                i13 = i19;
            }
            if (i19 < i10) {
                i10 = i19;
            }
        }
        this.f1093d = i8;
        this.f1094e = i11;
        this.f1095f = i9;
        this.f1096g = i12;
        this.f1097h = i10;
        this.f1098i = i13;
        this.f1092c = i14;
    }

    /* renamed from: b */
    public final int m843b() {
        return ((this.f1098i - this.f1097h) + 1) * ((this.f1096g - this.f1095f) + 1) * ((this.f1094e - this.f1093d) + 1);
    }
}
