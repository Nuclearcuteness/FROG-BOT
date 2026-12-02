package p004A3;

import java.util.List;
import java.util.ListIterator;
import p041E6.C0900B;
import p186V6.InterfaceC5046g;
import p188W.C5155q;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p213Y6.AbstractC5779a;
import p261e0.AbstractC6929b;
import p268f0.C7066h;
import p399u.C11187j;
import p445z3.C12391m;

/* renamed from: A3.M */
/* loaded from: classes.dex */
public final class C0121M extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ C7066h f468n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f469o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5113U0 f470p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0121M(C7066h c7066h, InterfaceC5122Z interfaceC5122Z, InterfaceC5113U0 interfaceC5113U0) {
        super(4);
        this.f468n = c7066h;
        this.f469o = interfaceC5122Z;
        this.f470p = interfaceC5113U0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object] */
    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        C12391m c12391m;
        C11187j c11187j = (C11187j) obj;
        C12391m c12391m2 = (C12391m) obj2;
        C5155q c5155q = (C5155q) obj3;
        ((Number) obj4).intValue();
        if (!((Boolean) this.f469o.getValue()).booleanValue()) {
            List list = (List) this.f470p.getValue();
            ListIterator listIterator = list.listIterator(list.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    c12391m = 0;
                    break;
                }
                c12391m = listIterator.previous();
                if (AbstractC5444k.m9023c(c12391m2, (C12391m) c12391m)) {
                    break;
                }
            }
            c12391m2 = c12391m;
        }
        if (c12391m2 != null) {
            AbstractC5779a.m9583a(c12391m2, this.f468n, AbstractC6929b.m12224b(-1263531443, new C0149w(c12391m2, 1, c11187j), c5155q), c5155q, 384);
        }
        return C0900B.f3255a;
    }
}
