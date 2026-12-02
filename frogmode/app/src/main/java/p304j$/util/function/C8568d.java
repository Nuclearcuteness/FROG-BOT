package p304j$.util.function;

import java.util.function.Function;

/* renamed from: j$.util.function.d */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8568d implements Function {

    /* renamed from: a */
    public final /* synthetic */ int f36541a;

    /* renamed from: b */
    public final /* synthetic */ Function f36542b;

    /* renamed from: c */
    public final /* synthetic */ Function f36543c;

    public /* synthetic */ C8568d(Function function, Function function2, int i8) {
        this.f36541a = i8;
        this.f36542b = function;
        this.f36543c = function2;
    }

    @Override // java.util.function.Function
    /* renamed from: andThen */
    public final /* synthetic */ Function mo19803andThen(Function function) {
        switch (this.f36541a) {
        }
        return Function$CC.$default$andThen(this, function);
    }

    public final /* synthetic */ Function compose(Function function) {
        switch (this.f36541a) {
        }
        return Function$CC.$default$compose(this, function);
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f36541a) {
            case 0:
                return this.f36543c.apply(this.f36542b.apply(obj));
            default:
                return this.f36542b.apply(this.f36543c.apply(obj));
        }
    }
}
