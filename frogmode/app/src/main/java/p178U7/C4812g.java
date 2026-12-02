package p178U7;

import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import p187V7.AbstractC5065q;
import p187V7.C5072x;
import p196W7.C5476I;
import p205X7.AbstractC5677D;
import p304j$.util.function.Function$CC;

/* renamed from: U7.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C4812g implements Function {

    /* renamed from: a */
    public final /* synthetic */ int f19069a;

    public /* synthetic */ C4812g(int i8) {
        this.f19069a = i8;
    }

    @Override // java.util.function.Function
    /* renamed from: andThen */
    public final /* synthetic */ Function mo19803andThen(Function function) {
        int i8 = this.f19069a;
        return Function$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f19069a) {
            case 0:
                return ((C4813h) obj).m7967b();
            case 1:
                return Collections.unmodifiableList((List) obj);
            case 2:
                AbstractC5065q abstractC5065q = (AbstractC5065q) obj;
                return abstractC5065q instanceof C5072x ? ((C5072x) abstractC5065q).m8281S() : abstractC5065q.m8298v("br") ? "\n" : "";
            case 3:
                return C5476I.m9068k();
            case 4:
                return ((AbstractC5065q) obj).mo8245C();
            default:
                return AbstractC5677D.m9473j();
        }
    }

    public final /* synthetic */ Function compose(Function function) {
        int i8 = this.f19069a;
        return Function$CC.$default$compose(this, function);
    }
}
