package p191W2;

import java.util.Arrays;

/* renamed from: W2.l */
/* loaded from: classes3.dex */
public final class C5233l extends AbstractC5230i {

    /* renamed from: b */
    public final int f21075b;

    /* renamed from: c */
    public final int f21076c;

    /* renamed from: d */
    public final int f21077d;

    /* renamed from: e */
    public final int[] f21078e;

    /* renamed from: f */
    public final int[] f21079f;

    public C5233l(int i8, int i9, int i10, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f21075b = i8;
        this.f21076c = i9;
        this.f21077d = i10;
        this.f21078e = iArr;
        this.f21079f = iArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5233l.class == obj.getClass()) {
            C5233l c5233l = (C5233l) obj;
            if (this.f21075b == c5233l.f21075b && this.f21076c == c5233l.f21076c && this.f21077d == c5233l.f21077d && Arrays.equals(this.f21078e, c5233l.f21078e) && Arrays.equals(this.f21079f, c5233l.f21079f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f21079f) + ((Arrays.hashCode(this.f21078e) + ((((((527 + this.f21075b) * 31) + this.f21076c) * 31) + this.f21077d) * 31)) * 31);
    }
}
