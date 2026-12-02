package p191W2;

import java.util.Arrays;
import p304j$.util.Objects;

/* renamed from: W2.c */
/* loaded from: classes3.dex */
public final class C5224c extends AbstractC5230i {

    /* renamed from: b */
    public final String f21047b;

    /* renamed from: c */
    public final int f21048c;

    /* renamed from: d */
    public final int f21049d;

    /* renamed from: e */
    public final long f21050e;

    /* renamed from: f */
    public final long f21051f;

    /* renamed from: g */
    public final AbstractC5230i[] f21052g;

    public C5224c(String str, int i8, int i9, long j8, long j9, AbstractC5230i[] abstractC5230iArr) {
        super("CHAP");
        this.f21047b = str;
        this.f21048c = i8;
        this.f21049d = i9;
        this.f21050e = j8;
        this.f21051f = j9;
        this.f21052g = abstractC5230iArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5224c.class == obj.getClass()) {
            C5224c c5224c = (C5224c) obj;
            if (this.f21048c == c5224c.f21048c && this.f21049d == c5224c.f21049d && this.f21050e == c5224c.f21050e && this.f21051f == c5224c.f21051f && Objects.equals(this.f21047b, c5224c.f21047b) && Arrays.equals(this.f21052g, c5224c.f21052g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i8 = (((((((527 + this.f21048c) * 31) + this.f21049d) * 31) + ((int) this.f21050e)) * 31) + ((int) this.f21051f)) * 31;
        String str = this.f21047b;
        return i8 + (str != null ? str.hashCode() : 0);
    }
}
