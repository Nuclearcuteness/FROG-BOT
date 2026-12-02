package p304j$.util.function;

import java.util.function.Predicate;

/* renamed from: j$.util.function.g */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8571g implements Predicate {

    /* renamed from: a */
    public final /* synthetic */ int f36548a;

    /* renamed from: b */
    public final /* synthetic */ Predicate f36549b;

    /* renamed from: c */
    public final /* synthetic */ Predicate f36550c;

    public /* synthetic */ C8571g(Predicate predicate, Predicate predicate2, int i8) {
        this.f36548a = i8;
        this.f36549b = predicate;
        this.f36550c = predicate2;
    }

    public final /* synthetic */ Predicate and(Predicate predicate) {
        switch (this.f36548a) {
        }
        return Predicate$CC.$default$and(this, predicate);
    }

    public final /* synthetic */ Predicate negate() {
        switch (this.f36548a) {
        }
        return Predicate$CC.$default$negate(this);
    }

    /* renamed from: or */
    public final /* synthetic */ Predicate m14456or(Predicate predicate) {
        switch (this.f36548a) {
        }
        return Predicate$CC.$default$or(this, predicate);
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f36548a) {
            case 0:
                return this.f36549b.test(obj) && this.f36550c.test(obj);
            default:
                return this.f36549b.test(obj) || this.f36550c.test(obj);
        }
    }
}
