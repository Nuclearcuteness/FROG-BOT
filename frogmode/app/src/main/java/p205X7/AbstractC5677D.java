package p205X7;

import java.util.WeakHashMap;
import java.util.function.Function;
import p178U7.C4807b;
import p178U7.C4808c;
import p178U7.C4812g;
import p187V7.AbstractC5064p;
import p187V7.AbstractC5065q;
import p187V7.C5060l;
import p304j$.util.Map;
import p304j$.util.function.Function$CC;

/* renamed from: X7.D */
/* loaded from: classes3.dex */
public abstract class AbstractC5677D extends AbstractC5693p {

    /* renamed from: a */
    public final AbstractC5693p f22580a;

    /* renamed from: b */
    public boolean f22581b;

    /* renamed from: c */
    public final C4808c f22582c = new C4808c(new C4807b(6), 2);

    public AbstractC5677D(AbstractC5693p abstractC5693p) {
        this.f22580a = abstractC5693p;
        this.f22581b = abstractC5693p.mo9476h();
    }

    /* renamed from: j */
    public static /* synthetic */ WeakHashMap m9473j() {
        return new WeakHashMap();
    }

    @Override // p205X7.AbstractC5693p
    /* renamed from: d */
    public boolean mo9474d(C5060l c5060l, C5060l c5060l2) {
        return mo9471k(c5060l, c5060l2);
    }

    @Override // p205X7.AbstractC5693p
    /* renamed from: e */
    public final boolean mo9475e(C5060l c5060l, AbstractC5064p abstractC5064p) {
        return mo9471k(c5060l, abstractC5064p);
    }

    @Override // p205X7.AbstractC5693p
    /* renamed from: g */
    public void mo9470g() {
        this.f22582c.remove();
        this.f22580a.mo9470g();
    }

    @Override // p205X7.AbstractC5693p
    /* renamed from: h */
    public final boolean mo9476h() {
        return this.f22581b;
    }

    /* renamed from: k */
    public abstract boolean mo9471k(C5060l c5060l, AbstractC5065q abstractC5065q);

    /* renamed from: l */
    public final boolean m9477l(final C5060l c5060l, AbstractC5065q abstractC5065q) {
        return ((Boolean) Map.EL.computeIfAbsent((java.util.Map) Map.EL.computeIfAbsent((java.util.Map) this.f22582c.get(), c5060l, new C4812g(5)), abstractC5065q, new Function() { // from class: X7.x
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo19803andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                Boolean valueOf;
                AbstractC5677D abstractC5677D = AbstractC5677D.this;
                valueOf = Boolean.valueOf(abstractC5677D.f22580a.m9485f(c5060l, (AbstractC5065q) obj));
                return valueOf;
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        })).booleanValue();
    }
}
