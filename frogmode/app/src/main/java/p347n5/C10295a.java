package p347n5;

import com.google.android.gms.internal.cast.C6762w0;

/* renamed from: n5.a */
/* loaded from: classes3.dex */
public final class C10295a {

    /* renamed from: a */
    public final Integer f43953a;

    /* renamed from: b */
    public final C6762w0 f43954b;

    /* renamed from: c */
    public final EnumC10297c f43955c;

    public C10295a(Integer num, C6762w0 c6762w0, EnumC10297c enumC10297c) {
        this.f43953a = num;
        this.f43954b = c6762w0;
        this.f43955c = enumC10297c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C10295a)) {
            return false;
        }
        C10295a c10295a = (C10295a) obj;
        if (this.f43953a.equals(c10295a.f43953a)) {
            return this.f43954b.equals(c10295a.f43954b) && this.f43955c.equals(c10295a.f43955c);
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f43953a.hashCode() ^ 1000003) * 1000003) ^ this.f43954b.hashCode()) * 1000003) ^ this.f43955c.hashCode();
    }

    public final String toString() {
        return "Event{code=" + this.f43953a + ", payload=" + this.f43954b + ", priority=" + this.f43955c + "}";
    }
}
