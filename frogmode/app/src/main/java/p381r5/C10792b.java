package p381r5;

import android.content.Context;
import p101L5.C2967i;
import p188W.AbstractC5147m;

/* renamed from: r5.b */
/* loaded from: classes3.dex */
public final class C10792b extends AbstractC10793c {

    /* renamed from: a */
    public final Context f45962a;

    /* renamed from: b */
    public final C2967i f45963b;

    /* renamed from: c */
    public final C2967i f45964c;

    /* renamed from: d */
    public final String f45965d;

    public C10792b(Context context, C2967i c2967i, C2967i c2967i2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f45962a = context;
        if (c2967i == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f45963b = c2967i;
        if (c2967i2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f45964c = c2967i2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f45965d = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC10793c) {
            AbstractC10793c abstractC10793c = (AbstractC10793c) obj;
            if (this.f45962a.equals(((C10792b) abstractC10793c).f45962a)) {
                C10792b c10792b = (C10792b) abstractC10793c;
                if (this.f45963b.equals(c10792b.f45963b) && this.f45964c.equals(c10792b.f45964c) && this.f45965d.equals(c10792b.f45965d)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f45962a.hashCode() ^ 1000003) * 1000003) ^ this.f45963b.hashCode()) * 1000003) ^ this.f45964c.hashCode()) * 1000003) ^ this.f45965d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.f45962a);
        sb.append(", wallClock=");
        sb.append(this.f45963b);
        sb.append(", monotonicClock=");
        sb.append(this.f45964c);
        sb.append(", backendName=");
        return AbstractC5147m.m8448s(sb, this.f45965d, "}");
    }
}
