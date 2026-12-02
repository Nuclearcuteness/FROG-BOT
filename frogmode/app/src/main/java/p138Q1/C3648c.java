package p138Q1;

import android.text.TextUtils;
import p304j$.util.Objects;

/* renamed from: Q1.c */
/* loaded from: classes3.dex */
public class C3648c {

    /* renamed from: a */
    public final String f13235a;

    /* renamed from: b */
    public final int f13236b;

    /* renamed from: c */
    public final int f13237c;

    public C3648c(int i8, int i9, String str) {
        this.f13235a = str;
        this.f13236b = i8;
        this.f13237c = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3648c)) {
            return false;
        }
        C3648c c3648c = (C3648c) obj;
        int i8 = this.f13237c;
        String str = this.f13235a;
        int i9 = this.f13236b;
        return (i9 < 0 || c3648c.f13236b < 0) ? TextUtils.equals(str, c3648c.f13235a) && i8 == c3648c.f13237c : TextUtils.equals(str, c3648c.f13235a) && i9 == c3648c.f13236b && i8 == c3648c.f13237c;
    }

    public final int hashCode() {
        return Objects.hash(this.f13235a, Integer.valueOf(this.f13237c));
    }
}
