package p304j$.util.concurrent;

import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import p304j$.util.Spliterator;
import p304j$.util.function.BiConsumer$CC;
import p304j$.util.function.BiFunction$CC;
import p304j$.util.function.Consumer$CC;
import p304j$.util.stream.AbstractC8715a;
import p304j$.util.stream.AbstractC8792p0;
import p304j$.util.stream.C8740e3;
import p304j$.util.stream.C8772l0;
import p304j$.util.stream.C8802r0;
import p304j$.util.stream.EnumC8693V2;
import p304j$.util.stream.EnumC8698W2;
import p304j$.util.stream.EnumC8797q0;
import p304j$.util.stream.InterfaceC8595B3;

/* renamed from: j$.util.concurrent.s */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8555s implements BiConsumer, BiFunction, Consumer, Supplier, InterfaceC8595B3 {

    /* renamed from: a */
    public final /* synthetic */ int f36512a;

    /* renamed from: b */
    public final Object f36513b;

    /* renamed from: c */
    public final Object f36514c;

    public /* synthetic */ C8555s(int i8, Object obj, Object obj2) {
        this.f36512a = i8;
        this.f36513b = obj;
        this.f36514c = obj2;
    }

    public /* synthetic */ C8555s(BiFunction biFunction, Function function) {
        this.f36512a = 2;
        this.f36514c = biFunction;
        this.f36513b = function;
    }

    public /* synthetic */ BiConsumer andThen(BiConsumer biConsumer) {
        switch (this.f36512a) {
        }
        return BiConsumer$CC.$default$andThen(this, biConsumer);
    }

    public /* synthetic */ BiFunction andThen(Function function) {
        return BiFunction$CC.$default$andThen(this, function);
    }

    public /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.f36512a) {
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // java.util.function.BiFunction
    public Object apply(Object obj, Object obj2) {
        return ((Function) this.f36513b).apply(((BiFunction) this.f36514c).apply(obj, obj2));
    }

    @Override // java.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        switch (this.f36512a) {
            case 0:
                break;
            default:
                ((BiConsumer) this.f36513b).accept(obj, obj2);
                ((BiConsumer) this.f36514c).accept(obj, obj2);
                return;
        }
        do {
            Object apply = ((BiFunction) this.f36514c).apply(obj, obj2);
            ConcurrentMap concurrentMap = (ConcurrentMap) this.f36513b;
            if (concurrentMap.replace(obj, obj2, apply)) {
                return;
            } else {
                obj2 = concurrentMap.get(obj);
            }
        } while (obj2 != null);
    }

    @Override // java.util.function.Supplier
    public Object get() {
        return new C8772l0((EnumC8797q0) this.f36513b, (Predicate) this.f36514c);
    }

    public C8555s(EnumC8698W2 enumC8698W2, EnumC8797q0 enumC8797q0, Supplier supplier) {
        this.f36512a = 6;
        this.f36513b = enumC8797q0;
        this.f36514c = supplier;
    }

    @Override // p304j$.util.stream.InterfaceC8595B3
    /* renamed from: d */
    public int mo14449d() {
        return EnumC8693V2.f36753u | EnumC8693V2.f36750r;
    }

    @Override // p304j$.util.stream.InterfaceC8595B3
    /* renamed from: b */
    public Object mo14447b(AbstractC8715a abstractC8715a, Spliterator spliterator) {
        AbstractC8792p0 abstractC8792p0 = (AbstractC8792p0) ((Supplier) this.f36514c).get();
        abstractC8715a.m14570Q(spliterator, abstractC8792p0);
        return Boolean.valueOf(abstractC8792p0.f36906b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p304j$.util.stream.InterfaceC8595B3
    /* renamed from: c */
    public Object mo14448c(AbstractC8715a abstractC8715a, Spliterator spliterator) {
        return (Boolean) new C8802r0(this, abstractC8715a, spliterator).invoke();
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public void m14499q(Object obj) {
        switch (this.f36512a) {
            case 3:
                ((Consumer) this.f36513b).m14499q(obj);
                ((Consumer) this.f36514c).m14499q(obj);
                break;
            case 4:
                if (obj == null) {
                    ((AtomicBoolean) this.f36513b).set(true);
                    break;
                } else {
                    ((ConcurrentHashMap) this.f36514c).putIfAbsent(obj, Boolean.TRUE);
                    break;
                }
            case 5:
            case 6:
            default:
                C8740e3 c8740e3 = (C8740e3) this.f36513b;
                c8740e3.getClass();
                if (c8740e3.f36836b.putIfAbsent(obj != null ? obj : C8740e3.f36834d, Boolean.TRUE) == null) {
                    ((Consumer) this.f36514c).m14499q(obj);
                    break;
                }
                break;
            case 7:
                ((BiConsumer) this.f36513b).accept(this.f36514c, obj);
                break;
        }
    }
}
