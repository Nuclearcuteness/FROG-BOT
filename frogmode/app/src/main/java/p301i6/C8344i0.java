package p301i6;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.SortedMap;

/* renamed from: i6.i0 */
/* loaded from: classes3.dex */
public final class C8344i0 extends AbstractC8329b {

    /* renamed from: r */
    public transient C8342h0 f35960r;

    @Override // p301i6.AbstractC8329b
    /* renamed from: d */
    public final Map mo13946d() {
        Map map = this.f35929p;
        return map instanceof NavigableMap ? new C8341h(this, (NavigableMap) map) : map instanceof SortedMap ? new C8347k(this, (SortedMap) map) : new C8337f(this, map);
    }

    @Override // p301i6.AbstractC8329b
    /* renamed from: e */
    public final Collection mo13947e() {
        return (List) this.f35960r.get();
    }

    @Override // p301i6.AbstractC8329b
    /* renamed from: f */
    public final Set mo13948f() {
        Map map = this.f35929p;
        return map instanceof NavigableMap ? new C8343i(this, (NavigableMap) map) : map instanceof SortedMap ? new C8349l(this, (SortedMap) map) : new C8339g(this, map);
    }
}
