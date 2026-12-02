package p091K4;

import com.anilili.data.model.SkipTimes;
import java.util.ArrayList;
import java.util.List;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: K4.t2 */
/* loaded from: classes3.dex */
public final class C2618t2 {

    /* renamed from: a */
    public final String f9391a;

    /* renamed from: b */
    public final String f9392b;

    /* renamed from: c */
    public final ArrayList f9393c;

    /* renamed from: d */
    public final ArrayList f9394d;

    /* renamed from: e */
    public final SkipTimes f9395e;

    /* renamed from: f */
    public final boolean f9396f;

    public C2618t2(String str, String str2, ArrayList arrayList, ArrayList arrayList2, SkipTimes skipTimes, boolean z8) {
        AbstractC5444k.m9028h(str, "embedUrl");
        AbstractC5444k.m9028h(str2, "origin");
        this.f9391a = str;
        this.f9392b = str2;
        this.f9393c = arrayList;
        this.f9394d = arrayList2;
        this.f9395e = skipTimes;
        this.f9396f = z8;
    }

    /* renamed from: a */
    public final boolean m4860a() {
        return this.f9396f;
    }

    /* renamed from: b */
    public final String m4861b() {
        return this.f9391a;
    }

    /* renamed from: c */
    public final SkipTimes m4862c() {
        return this.f9395e;
    }

    /* renamed from: d */
    public final List m4863d() {
        return this.f9393c;
    }

    /* renamed from: e */
    public final List m4864e() {
        return this.f9394d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2618t2)) {
            return false;
        }
        C2618t2 c2618t2 = (C2618t2) obj;
        return AbstractC5444k.m9023c(this.f9391a, c2618t2.f9391a) && AbstractC5444k.m9023c(this.f9392b, c2618t2.f9392b) && this.f9393c.equals(c2618t2.f9393c) && this.f9394d.equals(c2618t2.f9394d) && AbstractC5444k.m9023c(this.f9395e, c2618t2.f9395e) && this.f9396f == c2618t2.f9396f;
    }

    public final int hashCode() {
        int hashCode = (this.f9394d.hashCode() + ((this.f9393c.hashCode() + AbstractC0203L.m503d(this.f9391a.hashCode() * 31, 31, this.f9392b)) * 31)) * 31;
        SkipTimes skipTimes = this.f9395e;
        return ((hashCode + (skipTimes == null ? 0 : skipTimes.hashCode())) * 31) + (this.f9396f ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MegaPlayResult(embedUrl=");
        sb.append(this.f9391a);
        sb.append(", origin=");
        sb.append(this.f9392b);
        sb.append(", streams=");
        sb.append(this.f9393c);
        sb.append(", subtitles=");
        sb.append(this.f9394d);
        sb.append(", skip=");
        sb.append(this.f9395e);
        sb.append(", embedAvailable=");
        return AbstractC7166j.m12520n(")", sb, this.f9396f);
    }
}
