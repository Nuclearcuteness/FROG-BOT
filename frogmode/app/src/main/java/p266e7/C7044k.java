package p266e7;

import java.util.Iterator;
import java.util.regex.Matcher;
import p050F6.AbstractC1132a;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p129P.AbstractC3487a;
import p193W4.C5370l1;
import p195W6.AbstractC5444k;
import p241b7.C6434f;
import p259d7.AbstractC6904o;
import p259d7.C6910u;

/* renamed from: e7.k */
/* loaded from: classes.dex */
public final class C7044k extends AbstractC1132a {

    /* renamed from: m */
    public final /* synthetic */ C7045l f28382m;

    public C7044k(C7045l c7045l) {
        this.f28382m = c7045l;
    }

    @Override // p050F6.AbstractC1132a
    /* renamed from: a */
    public final int mo2237a() {
        return this.f28382m.f28383a.groupCount() + 1;
    }

    @Override // p050F6.AbstractC1132a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof C7043j) {
            return super.contains((C7043j) obj);
        }
        return false;
    }

    /* renamed from: h */
    public final C7043j m12316h(int i8) {
        C7045l c7045l = this.f28382m;
        Matcher matcher = c7045l.f28383a;
        C6434f m6345m0 = AbstractC3487a.m6345m0(matcher.start(i8), matcher.end(i8));
        if (m6345m0.f25935m < 0) {
            return null;
        }
        String group = c7045l.f28383a.group(i8);
        AbstractC5444k.m9027g(group, "group(...)");
        return new C7043j(group, m6345m0);
    }

    @Override // p050F6.AbstractC1132a, java.util.Collection
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C6910u(AbstractC6904o.m12210w0(AbstractC1147p.m2292D0(AbstractC1148q.m2343f0(this)), new C5370l1(6, this)));
    }
}
