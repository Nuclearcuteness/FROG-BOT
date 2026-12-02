package p187V7;

import p178U7.AbstractC4814i;
import p304j$.util.Objects;

/* renamed from: V7.u */
/* loaded from: classes3.dex */
public final class C5069u {

    /* renamed from: c */
    public static final /* synthetic */ int f20506c = 0;

    /* renamed from: a */
    public final C5071w f20507a;

    /* renamed from: b */
    public final C5071w f20508b;

    public C5069u(C5071w c5071w, C5071w c5071w2) {
        this.f20507a = c5071w;
        this.f20508b = c5071w2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5069u.class != obj.getClass()) {
            return false;
        }
        C5069u c5069u = (C5069u) obj;
        if (this.f20507a.equals(c5069u.f20507a)) {
            return this.f20508b.equals(c5069u.f20508b);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f20507a, this.f20508b);
    }

    public final String toString() {
        StringBuilder m7970c = AbstractC4814i.m7970c();
        m7970c.append(this.f20507a);
        m7970c.append('=');
        m7970c.append(this.f20508b);
        return AbstractC4814i.m7980m(m7970c);
    }
}
