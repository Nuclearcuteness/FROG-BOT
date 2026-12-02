package p205X7;

import java.util.function.Predicate;
import p187V7.AbstractC5065q;
import p187V7.C5060l;
import p304j$.util.function.Predicate$CC;

/* renamed from: X7.f */
/* loaded from: classes.dex */
public final /* synthetic */ class C5683f implements Predicate {

    /* renamed from: a */
    public final /* synthetic */ int f22588a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC5693p f22589b;

    /* renamed from: c */
    public final /* synthetic */ C5060l f22590c;

    public /* synthetic */ C5683f(AbstractC5693p abstractC5693p, C5060l c5060l, int i8) {
        this.f22588a = i8;
        this.f22589b = abstractC5693p;
        this.f22590c = c5060l;
    }

    public final /* synthetic */ Predicate and(Predicate predicate) {
        int i8 = this.f22588a;
        return Predicate$CC.$default$and(this, predicate);
    }

    public final /* synthetic */ Predicate negate() {
        switch (this.f22588a) {
        }
        return Predicate$CC.$default$negate(this);
    }

    /* renamed from: or */
    public final /* synthetic */ Predicate m9482or(Predicate predicate) {
        int i8 = this.f22588a;
        return Predicate$CC.$default$or(this, predicate);
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        boolean mo9474d;
        boolean m9485f;
        switch (this.f22588a) {
            case 0:
                mo9474d = this.f22589b.mo9474d(this.f22590c, (C5060l) obj);
                return mo9474d;
            default:
                m9485f = this.f22589b.m9485f(this.f22590c, (AbstractC5065q) obj);
                return m9485f;
        }
    }
}
