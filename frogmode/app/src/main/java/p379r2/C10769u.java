package p379r2;

import android.text.TextUtils;
import p008B.AbstractC0203L;

/* renamed from: r2.u */
/* loaded from: classes3.dex */
public final class C10769u {

    /* renamed from: a */
    public final String f45844a;

    /* renamed from: b */
    public final boolean f45845b;

    /* renamed from: c */
    public final boolean f45846c;

    public C10769u(String str, boolean z8, boolean z9) {
        this.f45844a = str;
        this.f45845b = z8;
        this.f45846c = z9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == C10769u.class) {
            C10769u c10769u = (C10769u) obj;
            if (TextUtils.equals(this.f45844a, c10769u.f45844a) && this.f45845b == c10769u.f45845b && this.f45846c == c10769u.f45846c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((AbstractC0203L.m503d(31, 31, this.f45844a) + (this.f45845b ? 1231 : 1237)) * 31) + (this.f45846c ? 1231 : 1237);
    }
}
