package p228a5;

import com.anilili.data.model.Viewer;
import java.util.List;
import java.util.Map;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;
import p446z4.EnumC12436d;

/* renamed from: a5.j */
/* loaded from: classes3.dex */
public final class C5990j {

    /* renamed from: a */
    public final Viewer f23760a;

    /* renamed from: b */
    public final List f23761b;

    /* renamed from: c */
    public final List f23762c;

    /* renamed from: d */
    public final List f23763d;

    /* renamed from: e */
    public final List f23764e;

    /* renamed from: f */
    public final List f23765f;

    /* renamed from: g */
    public final List f23766g;

    /* renamed from: h */
    public final EnumC12436d f23767h;

    /* renamed from: i */
    public final Map f23768i;

    public C5990j(Viewer viewer, List list, List list2, List list3, List list4, List list5, List list6, EnumC12436d enumC12436d, Map map) {
        AbstractC5444k.m9028h(viewer, "viewer");
        this.f23760a = viewer;
        this.f23761b = list;
        this.f23762c = list2;
        this.f23763d = list3;
        this.f23764e = list4;
        this.f23765f = list5;
        this.f23766g = list6;
        this.f23767h = enumC12436d;
        this.f23768i = map;
    }

    /* renamed from: a */
    public static C5990j m9883a(C5990j c5990j, Map map) {
        Viewer viewer = c5990j.f23760a;
        List list = c5990j.f23761b;
        List list2 = c5990j.f23762c;
        List list3 = c5990j.f23763d;
        List list4 = c5990j.f23764e;
        List list5 = c5990j.f23765f;
        List list6 = c5990j.f23766g;
        EnumC12436d enumC12436d = c5990j.f23767h;
        c5990j.getClass();
        AbstractC5444k.m9028h(viewer, "viewer");
        return new C5990j(viewer, list, list2, list3, list4, list5, list6, enumC12436d, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5990j)) {
            return false;
        }
        C5990j c5990j = (C5990j) obj;
        return AbstractC5444k.m9023c(this.f23760a, c5990j.f23760a) && AbstractC5444k.m9023c(this.f23761b, c5990j.f23761b) && AbstractC5444k.m9023c(this.f23762c, c5990j.f23762c) && AbstractC5444k.m9023c(this.f23763d, c5990j.f23763d) && AbstractC5444k.m9023c(this.f23764e, c5990j.f23764e) && AbstractC5444k.m9023c(this.f23765f, c5990j.f23765f) && AbstractC5444k.m9023c(this.f23766g, c5990j.f23766g) && this.f23767h == c5990j.f23767h && AbstractC5444k.m9023c(this.f23768i, c5990j.f23768i);
    }

    public final int hashCode() {
        return this.f23768i.hashCode() + ((this.f23767h.hashCode() + AbstractC10303E.m16462p(AbstractC10303E.m16462p(AbstractC10303E.m16462p(AbstractC10303E.m16462p(AbstractC10303E.m16462p(AbstractC10303E.m16462p(this.f23760a.hashCode() * 31, 31, this.f23761b), 31, this.f23762c), 31, this.f23763d), 31, this.f23764e), 31, this.f23765f), 31, this.f23766g)) * 31);
    }

    public final String toString() {
        return "AniListProfile(viewer=" + this.f23760a + ", watching=" + this.f23761b + ", rewatching=" + this.f23762c + ", planning=" + this.f23763d + ", paused=" + this.f23764e + ", completed=" + this.f23765f + ", dropped=" + this.f23766g + ", service=" + this.f23767h + ", activityHistory=" + this.f23768i + ")";
    }
}
