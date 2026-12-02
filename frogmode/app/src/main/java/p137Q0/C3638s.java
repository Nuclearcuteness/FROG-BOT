package p137Q0;

import p188W.AbstractC5147m;
import p207Y0.C5712c;

/* renamed from: Q0.s */
/* loaded from: classes.dex */
public final class C3638s {

    /* renamed from: a */
    public final C5712c f13192a;

    /* renamed from: b */
    public final int f13193b;

    /* renamed from: c */
    public final int f13194c;

    public C3638s(C5712c c5712c, int i8, int i9) {
        this.f13192a = c5712c;
        this.f13193b = i8;
        this.f13194c = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3638s)) {
            return false;
        }
        C3638s c3638s = (C3638s) obj;
        return this.f13192a.equals(c3638s.f13192a) && this.f13193b == c3638s.f13193b && this.f13194c == c3638s.f13194c;
    }

    public final int hashCode() {
        return (((this.f13192a.hashCode() * 31) + this.f13193b) * 31) + this.f13194c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphIntrinsicInfo(intrinsics=");
        sb.append(this.f13192a);
        sb.append(", startIndex=");
        sb.append(this.f13193b);
        sb.append(", endIndex=");
        return AbstractC5147m.m8446q(sb, this.f13194c, ')');
    }
}
