package p300i5;

import java.util.Set;
import p050F6.C1120B;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: i5.L5 */
/* loaded from: classes3.dex */
public final class C7910L5 {

    /* renamed from: a */
    public final Set f32786a;

    /* renamed from: b */
    public final Set f32787b;

    /* renamed from: c */
    public final boolean f32788c;

    /* renamed from: d */
    public final boolean f32789d;

    /* renamed from: e */
    public final boolean f32790e;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ C7910L5() {
        this(r1, r1, false, false, false);
        C1120B c1120b = C1120B.f3914m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7910L5)) {
            return false;
        }
        C7910L5 c7910l5 = (C7910L5) obj;
        return AbstractC5444k.m9023c(this.f32786a, c7910l5.f32786a) && AbstractC5444k.m9023c(this.f32787b, c7910l5.f32787b) && this.f32788c == c7910l5.f32788c && this.f32789d == c7910l5.f32789d && this.f32790e == c7910l5.f32790e;
    }

    public final int hashCode() {
        return ((((((this.f32787b.hashCode() + (this.f32786a.hashCode() * 31)) * 31) + (this.f32788c ? 1231 : 1237)) * 31) + (this.f32789d ? 1231 : 1237)) * 31) + (this.f32790e ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SourceCapabilities(audioLanguages=");
        sb.append(this.f32786a);
        sb.append(", subtitleLanguages=");
        sb.append(this.f32787b);
        sb.append(", downloadable=");
        sb.append(this.f32788c);
        sb.append(", signsTrack=");
        sb.append(this.f32789d);
        sb.append(", known=");
        return AbstractC7166j.m12520n(")", sb, this.f32790e);
    }

    public C7910L5(Set set, Set set2, boolean z8, boolean z9, boolean z10) {
        AbstractC5444k.m9028h(set, "audioLanguages");
        AbstractC5444k.m9028h(set2, "subtitleLanguages");
        this.f32786a = set;
        this.f32787b = set2;
        this.f32788c = z8;
        this.f32789d = z9;
        this.f32790e = z10;
    }
}
