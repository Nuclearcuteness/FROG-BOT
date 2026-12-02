package p304j$.util.function;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.DoubleFunction;
import java.util.function.Function;
import java.util.function.LongFunction;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.DoubleStream;
import java.util.stream.LongStream;
import p304j$.util.C8563e;
import p304j$.util.Spliterator;
import p304j$.util.stream.AbstractC8715a;
import p304j$.util.stream.C8586A;
import p304j$.util.stream.C8678S2;
import p304j$.util.stream.C8750g3;
import p304j$.util.stream.C8752h0;
import p304j$.util.stream.C8757i0;
import p304j$.util.stream.C8760i3;
import p304j$.util.stream.C8770k3;
import p304j$.util.stream.C8841z;
import p304j$.util.stream.C8845z3;
import p304j$.util.stream.EnumC8688U2;
import p304j$.util.stream.IntStream;
import p304j$.util.stream.InterfaceC8591B;
import p304j$.util.stream.InterfaceC8754h2;
import p304j$.util.stream.InterfaceC8762j0;
import p304j$.util.stream.Stream;

/* renamed from: j$.util.function.h */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8572h implements Predicate, Supplier, DoubleFunction, Function, LongFunction, Consumer, BooleanSupplier {

    /* renamed from: a */
    public final /* synthetic */ int f36551a;

    /* renamed from: b */
    public Object f36552b;

    public /* synthetic */ C8572h(int i8) {
        this.f36551a = i8;
    }

    public /* synthetic */ C8572h(Object obj, int i8) {
        this.f36551a = i8;
        this.f36552b = obj;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public void m14499q(Object obj) {
        switch (this.f36551a) {
            case 6:
                ((InterfaceC8754h2) this.f36552b).m14499q((InterfaceC8754h2) obj);
                break;
            default:
                ((ArrayList) this.f36552b).add(obj);
                break;
        }
    }

    public /* synthetic */ Predicate and(Predicate predicate) {
        return Predicate$CC.$default$and(this, predicate);
    }

    public /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.f36551a) {
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // java.util.function.Function
    /* renamed from: andThen */
    public /* synthetic */ Function mo19803andThen(Function function) {
        return Function$CC.$default$andThen(this, function);
    }

    public /* synthetic */ Function compose(Function function) {
        return Function$CC.$default$compose(this, function);
    }

    public /* synthetic */ Predicate negate() {
        return Predicate$CC.$default$negate(this);
    }

    /* renamed from: or */
    public /* synthetic */ Predicate m14458or(Predicate predicate) {
        return Predicate$CC.$default$or(this, predicate);
    }

    @Override // java.util.function.Predicate
    public boolean test(Object obj) {
        return !((Predicate) this.f36552b).test(obj);
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Object apply = ((Function) this.f36552b).apply(obj);
        if (apply == null) {
            return null;
        }
        if (apply instanceof Stream) {
            return Stream.Wrapper.convert((Stream) apply);
        }
        if (apply instanceof java.util.stream.Stream) {
            return C8678S2.m14534j((java.util.stream.Stream) apply);
        }
        if (apply instanceof IntStream) {
            return IntStream.Wrapper.convert((IntStream) apply);
        }
        if (apply instanceof java.util.stream.IntStream) {
            return IntStream.VivifiedWrapper.convert((java.util.stream.IntStream) apply);
        }
        if (apply instanceof InterfaceC8591B) {
            return C8586A.m14463j((InterfaceC8591B) apply);
        }
        if (apply instanceof DoubleStream) {
            return C8841z.m14675j((DoubleStream) apply);
        }
        if (apply instanceof InterfaceC8762j0) {
            return C8757i0.m14604j((InterfaceC8762j0) apply);
        }
        if (apply instanceof LongStream) {
            return C8752h0.m14599j((LongStream) apply);
        }
        C8563e.m14454a("java.util.stream.*Stream", apply.getClass());
        throw null;
    }

    @Override // java.util.function.DoubleFunction
    public Object apply(double d8) {
        Object apply = ((DoubleFunction) this.f36552b).apply(d8);
        if (apply == null) {
            return null;
        }
        if (apply instanceof InterfaceC8591B) {
            return C8586A.m14463j((InterfaceC8591B) apply);
        }
        if (apply instanceof DoubleStream) {
            return C8841z.m14675j((DoubleStream) apply);
        }
        C8563e.m14454a("java.util.stream.DoubleStream", apply.getClass());
        throw null;
    }

    @Override // java.util.function.LongFunction
    public Object apply(long j8) {
        Object apply = ((LongFunction) this.f36552b).apply(j8);
        if (apply == null) {
            return null;
        }
        if (apply instanceof InterfaceC8762j0) {
            return C8757i0.m14604j((InterfaceC8762j0) apply);
        }
        if (apply instanceof LongStream) {
            return C8752h0.m14599j((LongStream) apply);
        }
        C8563e.m14454a("java.util.stream.LongStream", apply.getClass());
        throw null;
    }

    @Override // java.util.function.BooleanSupplier
    public boolean getAsBoolean() {
        switch (this.f36551a) {
            case 9:
                C8750g3 c8750g3 = (C8750g3) this.f36552b;
                return c8750g3.f36771d.tryAdvance(c8750g3.f36772e);
            case 10:
                C8760i3 c8760i3 = (C8760i3) this.f36552b;
                return c8760i3.f36771d.tryAdvance(c8760i3.f36772e);
            case 11:
                C8770k3 c8770k3 = (C8770k3) this.f36552b;
                return c8770k3.f36771d.tryAdvance(c8770k3.f36772e);
            default:
                C8845z3 c8845z3 = (C8845z3) this.f36552b;
                return c8845z3.f36771d.tryAdvance(c8845z3.f36772e);
        }
    }

    @Override // java.util.function.Supplier
    public Object get() {
        switch (this.f36551a) {
            case 1:
                return ((AbstractC8715a) this.f36552b).m14568N(0);
            default:
                return (Spliterator) this.f36552b;
        }
    }

    /* renamed from: b */
    public void m14457b(EnumC8688U2 enumC8688U2) {
        ((EnumMap) this.f36552b).put((EnumMap) enumC8688U2, (EnumC8688U2) 1);
    }
}
