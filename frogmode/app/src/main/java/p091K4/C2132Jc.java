package p091K4;

import java.util.List;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: K4.Jc */
/* loaded from: classes3.dex */
public final class C2132Jc {

    /* renamed from: a */
    public final String f7718a;

    /* renamed from: b */
    public final Object f7719b;

    /* renamed from: c */
    public final boolean f7720c;

    public C2132Jc(String str, List list, boolean z8) {
        AbstractC5444k.m9028h(str, "url");
        this.f7718a = str;
        this.f7719b = list;
        this.f7720c = z8;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* renamed from: a */
    public final List m4279a() {
        return this.f7719b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2132Jc)) {
            return false;
        }
        C2132Jc c2132Jc = (C2132Jc) obj;
        return AbstractC5444k.m9023c(this.f7718a, c2132Jc.f7718a) && this.f7719b.equals(c2132Jc.f7719b) && this.f7720c == c2132Jc.f7720c;
    }

    public final int hashCode() {
        return ((this.f7719b.hashCode() + (this.f7718a.hashCode() * 31)) * 31) + (this.f7720c ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Playback(url=");
        sb.append(this.f7718a);
        sb.append(", subtitles=");
        sb.append(this.f7719b);
        sb.append(", burntIn=");
        return AbstractC7166j.m12520n(")", sb, this.f7720c);
    }
}
