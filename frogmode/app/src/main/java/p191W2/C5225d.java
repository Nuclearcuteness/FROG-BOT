package p191W2;

import java.util.Arrays;
import p304j$.util.Objects;

/* renamed from: W2.d */
/* loaded from: classes3.dex */
public final class C5225d extends AbstractC5230i {

    /* renamed from: b */
    public final String f21053b;

    /* renamed from: c */
    public final boolean f21054c;

    /* renamed from: d */
    public final boolean f21055d;

    /* renamed from: e */
    public final String[] f21056e;

    /* renamed from: f */
    public final AbstractC5230i[] f21057f;

    public C5225d(String str, boolean z8, boolean z9, String[] strArr, AbstractC5230i[] abstractC5230iArr) {
        super("CTOC");
        this.f21053b = str;
        this.f21054c = z8;
        this.f21055d = z9;
        this.f21056e = strArr;
        this.f21057f = abstractC5230iArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5225d.class == obj.getClass()) {
            C5225d c5225d = (C5225d) obj;
            if (this.f21054c == c5225d.f21054c && this.f21055d == c5225d.f21055d && Objects.equals(this.f21053b, c5225d.f21053b) && Arrays.equals(this.f21056e, c5225d.f21056e) && Arrays.equals(this.f21057f, c5225d.f21057f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i8 = (((527 + (this.f21054c ? 1 : 0)) * 31) + (this.f21055d ? 1 : 0)) * 31;
        String str = this.f21053b;
        return i8 + (str != null ? str.hashCode() : 0);
    }
}
