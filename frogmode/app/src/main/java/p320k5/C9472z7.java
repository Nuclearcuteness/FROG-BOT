package p320k5;

import java.util.List;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p266e7.C7047n;
import p271f3.AbstractC7166j;

/* renamed from: k5.z7 */
/* loaded from: classes3.dex */
public final class C9472z7 {

    /* renamed from: d */
    public static final C9005B1 f39993d = new C9005B1();

    /* renamed from: e */
    public static final C7047n f39994e = new C7047n("\\[(\\d{1,4}):([0-5]\\d)(?:[.:](\\d{1,3}))?]");

    /* renamed from: a */
    public final Object f39995a;

    /* renamed from: b */
    public final String f39996b;

    /* renamed from: c */
    public final boolean f39997c;

    public C9472z7(String str, List list, boolean z8) {
        AbstractC5444k.m9028h(str, "plain");
        this.f39995a = list;
        this.f39996b = str;
        this.f39997c = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9472z7)) {
            return false;
        }
        C9472z7 c9472z7 = (C9472z7) obj;
        return this.f39995a.equals(c9472z7.f39995a) && AbstractC5444k.m9023c(this.f39996b, c9472z7.f39996b) && this.f39997c == c9472z7.f39997c;
    }

    public final int hashCode() {
        return AbstractC0203L.m503d(this.f39995a.hashCode() * 31, 31, this.f39996b) + (this.f39997c ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RecordingLyrics(lines=");
        sb.append(this.f39995a);
        sb.append(", plain=");
        sb.append(this.f39996b);
        sb.append(", instrumental=");
        return AbstractC7166j.m12520n(")", sb, this.f39997c);
    }
}
