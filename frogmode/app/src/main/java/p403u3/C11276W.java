package p403u3;

import android.text.TextUtils;
import p304j$.util.Objects;

/* renamed from: u3.W */
/* loaded from: classes3.dex */
public class C11276W {

    /* renamed from: a */
    public final String f47932a;

    /* renamed from: b */
    public final int f47933b;

    /* renamed from: c */
    public final int f47934c;

    public C11276W(int i8, int i9, String str) {
        this.f47932a = str;
        this.f47933b = i8;
        this.f47934c = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11276W)) {
            return false;
        }
        C11276W c11276w = (C11276W) obj;
        int i8 = this.f47934c;
        String str = this.f47932a;
        int i9 = this.f47933b;
        return (i9 < 0 || c11276w.f47933b < 0) ? TextUtils.equals(str, c11276w.f47932a) && i8 == c11276w.f47934c : TextUtils.equals(str, c11276w.f47932a) && i9 == c11276w.f47933b && i8 == c11276w.f47934c;
    }

    public final int hashCode() {
        return Objects.hash(this.f47932a, Integer.valueOf(this.f47934c));
    }
}
