package p304j$.util.stream;

import java.util.Collection;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.IntFunction;
import p304j$.time.C8426e;
import p304j$.util.Objects;
import p304j$.util.Spliterator;
import p304j$.util.concurrent.C8555s;
import p304j$.util.concurrent.ConcurrentHashMap;

/* renamed from: j$.util.stream.m */
/* loaded from: classes2.dex */
public final class C8776m extends AbstractC8707Y1 {
    /* renamed from: T */
    public static C8622H0 m14612T(AbstractC8715a abstractC8715a, Spliterator spliterator) {
        C8426e c8426e = new C8426e(25);
        C8426e c8426e2 = new C8426e(26);
        C8426e c8426e3 = new C8426e(27);
        Objects.requireNonNull(c8426e);
        Objects.requireNonNull(c8426e2);
        Objects.requireNonNull(c8426e3);
        return new C8622H0((Collection) new C8833x1(EnumC8698W2.REFERENCE, c8426e3, c8426e2, c8426e, 3).mo14448c(abstractC8715a, spliterator));
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: J */
    public final InterfaceC8602D0 mo14470J(AbstractC8715a abstractC8715a, Spliterator spliterator, IntFunction intFunction) {
        if (EnumC8693V2.DISTINCT.m14545t(abstractC8715a.f36797f)) {
            return abstractC8715a.m14564B(spliterator, false, intFunction);
        }
        if (EnumC8693V2.ORDERED.m14545t(abstractC8715a.f36797f)) {
            return m14612T(abstractC8715a, spliterator);
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        C8555s c8555s = new C8555s(4, atomicBoolean, concurrentHashMap);
        Objects.requireNonNull(c8555s);
        new C8651N(c8555s, false).m14525e(abstractC8715a, spliterator);
        Collection keySet = concurrentHashMap.keySet();
        if (atomicBoolean.get()) {
            HashSet hashSet = new HashSet(keySet);
            hashSet.add(null);
            keySet = hashSet;
        }
        return new C8622H0(keySet);
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: K */
    public final Spliterator mo14471K(AbstractC8715a abstractC8715a, Spliterator spliterator) {
        if (EnumC8693V2.DISTINCT.m14545t(abstractC8715a.f36797f)) {
            return abstractC8715a.m14572S(spliterator);
        }
        if (EnumC8693V2.ORDERED.m14545t(abstractC8715a.f36797f)) {
            return m14612T(abstractC8715a, spliterator).spliterator();
        }
        return new C8740e3(abstractC8715a.m14572S(spliterator), new ConcurrentHashMap());
    }

    @Override // p304j$.util.stream.AbstractC8715a
    /* renamed from: M */
    public final InterfaceC8754h2 mo14472M(int i8, InterfaceC8754h2 interfaceC8754h2) {
        Objects.requireNonNull(interfaceC8754h2);
        if (EnumC8693V2.DISTINCT.m14545t(i8)) {
            return interfaceC8754h2;
        }
        if (EnumC8693V2.SORTED.m14545t(i8)) {
            return new C8766k(interfaceC8754h2);
        }
        return new C8771l(interfaceC8754h2);
    }
}
