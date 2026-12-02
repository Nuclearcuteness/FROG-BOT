package p304j$.com.android.tools.p305r8;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.ConcurrentMap;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.AbstractC8389c;
import p304j$.time.C8387a;
import p304j$.time.C8388b;
import p304j$.time.C8426e;
import p304j$.time.Instant;
import p304j$.time.ZoneId;
import p304j$.time.ZoneOffset;
import p304j$.time.chrono.AbstractC8399a;
import p304j$.time.chrono.AbstractC8406h;
import p304j$.time.chrono.C8395F;
import p304j$.time.chrono.C8412n;
import p304j$.time.chrono.C8416r;
import p304j$.time.chrono.C8419u;
import p304j$.time.chrono.C8424z;
import p304j$.time.chrono.ChronoLocalDate;
import p304j$.time.chrono.ChronoZonedDateTime;
import p304j$.time.chrono.InterfaceC8402d;
import p304j$.time.chrono.InterfaceC8409k;
import p304j$.time.chrono.InterfaceC8410l;
import p304j$.time.temporal.AbstractC8491p;
import p304j$.time.temporal.C8493r;
import p304j$.time.temporal.ChronoUnit;
import p304j$.time.temporal.EnumC8476a;
import p304j$.time.temporal.InterfaceC8490o;
import p304j$.time.temporal.Temporal;
import p304j$.time.temporal.TemporalAccessor;
import p304j$.util.AbstractC8562d0;
import p304j$.util.C8577k;
import p304j$.util.C8578l;
import p304j$.util.C8579m;
import p304j$.util.C8580n;
import p304j$.util.C8584r;
import p304j$.util.C8848v;
import p304j$.util.InterfaceC8509D;
import p304j$.util.InterfaceC8512G;
import p304j$.util.InterfaceC8515J;
import p304j$.util.Objects;
import p304j$.util.Optional;
import p304j$.util.Spliterator;
import p304j$.util.concurrent.C8547k;
import p304j$.util.concurrent.ConcurrentHashMap;
import p304j$.util.function.C8566b;
import p304j$.util.function.C8569e;
import p304j$.util.function.C8570f;
import sun.misc.Unsafe;

/* renamed from: j$.com.android.tools.r8.a */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC8385a {
    /* renamed from: N */
    public static /* synthetic */ int m14028N(long j8) {
        int i8 = (int) j8;
        if (j8 == i8) {
            return i8;
        }
        throw new ArithmeticException();
    }

    /* renamed from: O */
    public static /* synthetic */ long m14029O(long j8, long j9) {
        long j10 = j8 + j9;
        if (((j9 ^ j8) < 0) || ((j8 ^ j10) >= 0)) {
            return j10;
        }
        throw new ArithmeticException();
    }

    /* renamed from: P */
    public static /* synthetic */ AbstractMap.SimpleImmutableEntry m14030P(String str, String str2) {
        return new AbstractMap.SimpleImmutableEntry(Objects.requireNonNull(str), Objects.requireNonNull(str2));
    }

    /* renamed from: Q */
    public static /* synthetic */ List m14031Q(Object[] objArr) {
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            arrayList.add(Objects.requireNonNull(obj));
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: R */
    public static /* synthetic */ boolean m14032R(Unsafe unsafe, Object obj, long j8, C8547k c8547k) {
        while (true) {
            Unsafe unsafe2 = unsafe;
            Object obj2 = obj;
            long j9 = j8;
            C8547k c8547k2 = c8547k;
            if (unsafe2.compareAndSwapObject(obj2, j9, (Object) null, c8547k2)) {
                return true;
            }
            if (unsafe2.getObject(obj2, j9) != null) {
                return false;
            }
            unsafe = unsafe2;
            obj = obj2;
            j8 = j9;
            c8547k = c8547k2;
        }
    }

    /* renamed from: S */
    public static /* synthetic */ long m14033S(long j8, long j9) {
        long j10 = j8 % j9;
        if (j10 == 0) {
            return 0L;
        }
        return (((j8 ^ j9) >> 63) | 1) > 0 ? j10 : j10 + j9;
    }

    /* renamed from: T */
    public static /* synthetic */ long m14034T(long j8, long j9) {
        long j10 = j8 / j9;
        return (j8 - (j9 * j10) != 0 && (((j8 ^ j9) >> 63) | 1) < 0) ? j10 - 1 : j10;
    }

    /* renamed from: U */
    public static /* synthetic */ long m14035U(long j8, long j9) {
        int numberOfLeadingZeros = Long.numberOfLeadingZeros(~j9) + Long.numberOfLeadingZeros(j9) + Long.numberOfLeadingZeros(~j8) + Long.numberOfLeadingZeros(j8);
        if (numberOfLeadingZeros > 65) {
            return j8 * j9;
        }
        if (numberOfLeadingZeros >= 64) {
            if ((j8 >= 0) | (j9 != Long.MIN_VALUE)) {
                long j10 = j8 * j9;
                if (j8 == 0 || j10 / j8 == j9) {
                    return j10;
                }
            }
        }
        throw new ArithmeticException();
    }

    /* renamed from: V */
    public static /* synthetic */ long m14036V(long j8, long j9) {
        long j10 = j8 - j9;
        if (((j9 ^ j8) >= 0) || ((j8 ^ j10) >= 0)) {
            return j10;
        }
        throw new ArithmeticException();
    }

    /* renamed from: E */
    public static Optional m14019E(java.util.Optional optional) {
        if (optional == null) {
            return null;
        }
        if (!optional.isPresent()) {
            return Optional.f36405b;
        }
        return new Optional(optional.get());
    }

    /* renamed from: J */
    public static OptionalDouble m14024J(C8577k c8577k) {
        if (c8577k == null) {
            return null;
        }
        boolean z8 = c8577k.f36556a;
        if (!z8) {
            return OptionalDouble.empty();
        }
        if (z8) {
            return OptionalDouble.of(c8577k.f36557b);
        }
        throw new NoSuchElementException("No value present");
    }

    /* renamed from: F */
    public static C8577k m14020F(OptionalDouble optionalDouble) {
        if (optionalDouble == null) {
            return null;
        }
        if (!optionalDouble.isPresent()) {
            return C8577k.f36555c;
        }
        return new C8577k(optionalDouble.getAsDouble());
    }

    /* renamed from: L */
    public static OptionalLong m14026L(C8579m c8579m) {
        if (c8579m == null) {
            return null;
        }
        boolean z8 = c8579m.f36562a;
        if (!z8) {
            return OptionalLong.empty();
        }
        if (z8) {
            return OptionalLong.of(c8579m.f36563b);
        }
        throw new NoSuchElementException("No value present");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.function.b] */
    /* renamed from: b */
    public static C8566b m14041b(final DoubleConsumer doubleConsumer, final DoubleConsumer doubleConsumer2) {
        Objects.requireNonNull(doubleConsumer2);
        return new DoubleConsumer() { // from class: j$.util.function.b
            public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer3) {
                return AbstractC8385a.m14041b(this, doubleConsumer3);
            }

            @Override // java.util.function.DoubleConsumer
            public final void accept(double d8) {
                DoubleConsumer.this.accept(d8);
                doubleConsumer2.accept(d8);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.function.e] */
    /* renamed from: c */
    public static C8569e m14042c(final IntConsumer intConsumer, final IntConsumer intConsumer2) {
        Objects.requireNonNull(intConsumer2);
        return new IntConsumer() { // from class: j$.util.function.e
            public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer3) {
                return AbstractC8385a.m14042c(this, intConsumer3);
            }

            @Override // java.util.function.IntConsumer
            public final void accept(int i8) {
                IntConsumer.this.accept(i8);
                intConsumer2.accept(i8);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.function.f] */
    /* renamed from: d */
    public static C8570f m14043d(final LongConsumer longConsumer, final LongConsumer longConsumer2) {
        Objects.requireNonNull(longConsumer2);
        return new LongConsumer() { // from class: j$.util.function.f
            public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer3) {
                return AbstractC8385a.m14043d(this, longConsumer3);
            }

            @Override // java.util.function.LongConsumer
            public final void accept(long j8) {
                LongConsumer.this.accept(j8);
                longConsumer2.accept(j8);
            }
        };
    }

    /* renamed from: H */
    public static C8579m m14022H(OptionalLong optionalLong) {
        if (optionalLong == null) {
            return null;
        }
        if (!optionalLong.isPresent()) {
            return C8579m.f36561c;
        }
        return new C8579m(optionalLong.getAsLong());
    }

    /* renamed from: K */
    public static OptionalInt m14025K(C8578l c8578l) {
        if (c8578l == null) {
            return null;
        }
        boolean z8 = c8578l.f36559a;
        if (!z8) {
            return OptionalInt.empty();
        }
        if (z8) {
            return OptionalInt.of(c8578l.f36560b);
        }
        throw new NoSuchElementException("No value present");
    }

    /* renamed from: G */
    public static C8578l m14021G(OptionalInt optionalInt) {
        if (optionalInt == null) {
            return null;
        }
        if (!optionalInt.isPresent()) {
            return C8578l.f36558c;
        }
        return new C8578l(optionalInt.getAsInt());
    }

    /* renamed from: i */
    public static void m14048i(ConcurrentMap concurrentMap, BiConsumer biConsumer) {
        Objects.requireNonNull(biConsumer);
        for (Map.Entry entry : concurrentMap.entrySet()) {
            try {
                biConsumer.accept(entry.getKey(), entry.getValue());
            } catch (IllegalStateException unused) {
            }
        }
    }

    /* renamed from: W */
    public static String m14037W(Object obj, Object obj2) {
        String str;
        String obj3;
        String str2 = "null";
        if (obj == null || (str = obj.toString()) == null) {
            str = "null";
        }
        int length = str.length();
        if (obj2 != null && (obj3 = obj2.toString()) != null) {
            str2 = obj3;
        }
        int length2 = str2.length();
        char[] cArr = new char[length + length2 + 1];
        str.getChars(0, length, cArr, 0);
        cArr[length] = '=';
        str2.getChars(0, length2, cArr, length + 1);
        return new String(cArr);
    }

    /* renamed from: s */
    public static boolean m14058s(InterfaceC8410l interfaceC8410l, InterfaceC8490o interfaceC8490o) {
        return interfaceC8490o instanceof EnumC8476a ? interfaceC8490o == EnumC8476a.ERA : interfaceC8490o != null && interfaceC8490o.mo14354t(interfaceC8410l);
    }

    /* renamed from: I */
    public static java.util.Optional m14023I(Optional optional) {
        if (optional == null) {
            return null;
        }
        Object obj = optional.f36406a;
        if (obj == null) {
            return java.util.Optional.empty();
        }
        if (obj != null) {
            return java.util.Optional.of(obj);
        }
        throw new NoSuchElementException("No value present");
    }

    /* renamed from: M */
    public static InterfaceC8409k m14027M(TemporalAccessor temporalAccessor) {
        Objects.m14410a(temporalAccessor, "temporal");
        InterfaceC8409k interfaceC8409k = (InterfaceC8409k) temporalAccessor.mo14081w(AbstractC8491p.f36333b);
        C8416r c8416r = C8416r.f36142c;
        if (interfaceC8409k != null) {
            return interfaceC8409k;
        }
        Objects.m14410a(c8416r, "defaultObj");
        return c8416r;
    }

    /* renamed from: Y */
    public static C8387a m14039Y() {
        return new C8387a(ZoneId.systemDefault());
    }

    /* renamed from: m */
    public static int m14052m(ChronoZonedDateTime chronoZonedDateTime, InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            int i8 = AbstractC8406h.f36119a[((EnumC8476a) interfaceC8490o).ordinal()];
            if (i8 == 1) {
                throw new C8493r("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
            }
            if (i8 != 2) {
                return chronoZonedDateTime.mo14193G().mo14079q(interfaceC8490o);
            }
            return chronoZonedDateTime.mo14200i().f36090b;
        }
        return AbstractC8491p.m14361a(chronoZonedDateTime, interfaceC8490o);
    }

    /* renamed from: n */
    public static int m14053n(InterfaceC8410l interfaceC8410l, EnumC8476a enumC8476a) {
        if (enumC8476a == EnumC8476a.ERA) {
            return interfaceC8410l.getValue();
        }
        return AbstractC8491p.m14361a(interfaceC8410l, enumC8476a);
    }

    /* renamed from: p */
    public static long m14055p(InterfaceC8410l interfaceC8410l, InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o == EnumC8476a.ERA) {
            return interfaceC8410l.getValue();
        }
        if (interfaceC8490o instanceof EnumC8476a) {
            throw new C8493r(AbstractC8389c.m14204a("Unsupported field: ", interfaceC8490o));
        }
        return interfaceC8490o.mo14352q(interfaceC8410l);
    }

    /* renamed from: X */
    public static InterfaceC8409k m14038X(String str) {
        ConcurrentHashMap concurrentHashMap = AbstractC8399a.f36108a;
        Objects.m14410a(str, "id");
        while (true) {
            ConcurrentHashMap concurrentHashMap2 = AbstractC8399a.f36108a;
            InterfaceC8409k interfaceC8409k = (InterfaceC8409k) concurrentHashMap2.get(str);
            if (interfaceC8409k == null) {
                interfaceC8409k = (InterfaceC8409k) AbstractC8399a.f36109b.get(str);
            }
            if (interfaceC8409k != null) {
                return interfaceC8409k;
            }
            if (concurrentHashMap2.get("ISO") != null) {
                Iterator it = ServiceLoader.load(InterfaceC8409k.class).iterator();
                while (it.hasNext()) {
                    InterfaceC8409k interfaceC8409k2 = (InterfaceC8409k) it.next();
                    if (str.equals(interfaceC8409k2.mo14221n()) || str.equals(interfaceC8409k2.mo14224v())) {
                        return interfaceC8409k2;
                    }
                }
                throw new C8388b("Unknown chronology: ".concat(str));
            }
            C8412n c8412n = C8412n.f36125l;
            AbstractC8399a.m14230s(c8412n, c8412n.mo14221n());
            C8419u c8419u = C8419u.f36146c;
            AbstractC8399a.m14230s(c8419u, c8419u.mo14221n());
            C8424z c8424z = C8424z.f36158c;
            AbstractC8399a.m14230s(c8424z, c8424z.mo14221n());
            C8395F c8395f = C8395F.f36103c;
            AbstractC8399a.m14230s(c8395f, c8395f.mo14221n());
            try {
                for (AbstractC8399a abstractC8399a : Arrays.asList(new AbstractC8399a[0])) {
                    if (!abstractC8399a.mo14221n().equals("ISO")) {
                        AbstractC8399a.m14230s(abstractC8399a, abstractC8399a.mo14221n());
                    }
                }
                C8416r c8416r = C8416r.f36142c;
                AbstractC8399a.m14230s(c8416r, c8416r.mo14221n());
            } catch (Throwable th) {
                throw new ServiceConfigurationError(th.getMessage(), th);
            }
        }
    }

    /* renamed from: x */
    public static Object m14063x(InterfaceC8410l interfaceC8410l, C8426e c8426e) {
        if (c8426e == AbstractC8491p.f36334c) {
            return ChronoUnit.ERAS;
        }
        return AbstractC8491p.m14363c(interfaceC8410l, c8426e);
    }

    /* renamed from: v */
    public static Object m14061v(InterfaceC8402d interfaceC8402d, C8426e c8426e) {
        if (c8426e == AbstractC8491p.f36332a || c8426e == AbstractC8491p.f36336e || c8426e == AbstractC8491p.f36335d) {
            return null;
        }
        if (c8426e == AbstractC8491p.f36338g) {
            return interfaceC8402d.mo14134b();
        }
        if (c8426e == AbstractC8491p.f36333b) {
            return interfaceC8402d.mo14132a();
        }
        if (c8426e == AbstractC8491p.f36334c) {
            return ChronoUnit.NANOS;
        }
        return c8426e.m14269i(interfaceC8402d);
    }

    /* renamed from: r */
    public static boolean m14057r(ChronoLocalDate chronoLocalDate, InterfaceC8490o interfaceC8490o) {
        if (interfaceC8490o instanceof EnumC8476a) {
            return ((EnumC8476a) interfaceC8490o).mo14348D();
        }
        return interfaceC8490o != null && interfaceC8490o.mo14354t(chronoLocalDate);
    }

    /* renamed from: o */
    public static long m14054o(Spliterator spliterator) {
        if ((spliterator.characteristics() & 64) == 0) {
            return -1L;
        }
        return spliterator.estimateSize();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        return r1;
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object m14047h(ConcurrentMap concurrentMap, Object obj, BiFunction biFunction) {
        loop0: while (true) {
            Object obj2 = concurrentMap.get(obj);
            while (true) {
                Object apply = biFunction.apply(obj, obj2);
                if (apply != null) {
                    if (obj2 != null) {
                        if (concurrentMap.replace(obj, obj2, apply)) {
                            break;
                        }
                    } else {
                        obj2 = concurrentMap.putIfAbsent(obj, apply);
                        if (obj2 == null) {
                            break loop0;
                        }
                    }
                } else if (obj2 == null || concurrentMap.remove(obj, obj2)) {
                    return null;
                }
            }
        }
    }

    /* renamed from: q */
    public static boolean m14056q(Spliterator spliterator, int i8) {
        return (spliterator.characteristics() & i8) == i8;
    }

    /* renamed from: A */
    public static Instant m14015A(InterfaceC8402d interfaceC8402d, ZoneOffset zoneOffset) {
        return Instant.m14085U(interfaceC8402d.mo14125C(zoneOffset), interfaceC8402d.mo14134b().f36074d);
    }

    /* renamed from: y */
    public static long m14064y(InterfaceC8402d interfaceC8402d, ZoneOffset zoneOffset) {
        Objects.m14410a(zoneOffset, "offset");
        return ((interfaceC8402d.mo14136c().toEpochDay() * 86400) + interfaceC8402d.mo14134b().toSecondOfDay()) - zoneOffset.f36090b;
    }

    /* renamed from: t */
    public static Object m14059t(ConcurrentMap concurrentMap, Object obj, Object obj2, BiFunction biFunction) {
        Objects.requireNonNull(biFunction);
        Objects.requireNonNull(obj2);
        while (true) {
            Object obj3 = concurrentMap.get(obj);
            while (obj3 == null) {
                obj3 = concurrentMap.putIfAbsent(obj, obj2);
                if (obj3 == null) {
                    return obj2;
                }
            }
            Object apply = biFunction.apply(obj3, obj2);
            if (apply != null) {
                if (concurrentMap.replace(obj, obj3, apply)) {
                    return apply;
                }
            } else if (concurrentMap.remove(obj, obj3)) {
                return null;
            }
        }
    }

    /* renamed from: w */
    public static Object m14062w(ChronoZonedDateTime chronoZonedDateTime, C8426e c8426e) {
        if (c8426e == AbstractC8491p.f36336e || c8426e == AbstractC8491p.f36332a) {
            return chronoZonedDateTime.mo14203u();
        }
        if (c8426e == AbstractC8491p.f36335d) {
            return chronoZonedDateTime.mo14200i();
        }
        if (c8426e == AbstractC8491p.f36338g) {
            return chronoZonedDateTime.mo14198b();
        }
        if (c8426e == AbstractC8491p.f36333b) {
            return chronoZonedDateTime.mo14197a();
        }
        if (c8426e == AbstractC8491p.f36334c) {
            return ChronoUnit.NANOS;
        }
        return c8426e.m14269i(chronoZonedDateTime);
    }

    /* renamed from: f */
    public static int m14045f(InterfaceC8402d interfaceC8402d, InterfaceC8402d interfaceC8402d2) {
        int compareTo = interfaceC8402d.mo14136c().compareTo(interfaceC8402d2.mo14136c());
        return (compareTo == 0 && (compareTo = interfaceC8402d.mo14134b().m14145S(interfaceC8402d2.mo14134b())) == 0) ? ((AbstractC8399a) interfaceC8402d.mo14132a()).mo14221n().compareTo(interfaceC8402d2.mo14132a().mo14221n()) : compareTo;
    }

    /* renamed from: u */
    public static Object m14060u(ChronoLocalDate chronoLocalDate, C8426e c8426e) {
        if (c8426e == AbstractC8491p.f36332a || c8426e == AbstractC8491p.f36336e || c8426e == AbstractC8491p.f36335d || c8426e == AbstractC8491p.f36338g) {
            return null;
        }
        if (c8426e == AbstractC8491p.f36333b) {
            return chronoLocalDate.mo14112a();
        }
        if (c8426e == AbstractC8491p.f36334c) {
            return ChronoUnit.DAYS;
        }
        return c8426e.m14269i(chronoLocalDate);
    }

    /* renamed from: a */
    public static Temporal m14040a(ChronoLocalDate chronoLocalDate, Temporal temporal) {
        return temporal.mo14089d(chronoLocalDate.toEpochDay(), EnumC8476a.EPOCH_DAY);
    }

    /* renamed from: z */
    public static long m14065z(ChronoZonedDateTime chronoZonedDateTime) {
        return ((chronoZonedDateTime.mo14199c().toEpochDay() * 86400) + chronoZonedDateTime.mo14198b().toSecondOfDay()) - chronoZonedDateTime.mo14200i().f36090b;
    }

    /* renamed from: g */
    public static int m14046g(ChronoZonedDateTime chronoZonedDateTime, ChronoZonedDateTime chronoZonedDateTime2) {
        int compare = Long.compare(chronoZonedDateTime.toEpochSecond(), chronoZonedDateTime2.toEpochSecond());
        return (compare == 0 && (compare = chronoZonedDateTime.mo14198b().f36074d - chronoZonedDateTime2.mo14198b().f36074d) == 0 && (compare = chronoZonedDateTime.mo14193G().mo14126F(chronoZonedDateTime2.mo14193G())) == 0 && (compare = chronoZonedDateTime.mo14203u().mo14181n().compareTo(chronoZonedDateTime2.mo14203u().mo14181n())) == 0) ? ((AbstractC8399a) chronoZonedDateTime.mo14197a()).mo14221n().compareTo(chronoZonedDateTime2.mo14197a().mo14221n()) : compare;
    }

    /* renamed from: C */
    public static boolean m14017C(InterfaceC8512G interfaceC8512G, Consumer consumer) {
        if (consumer instanceof IntConsumer) {
            return interfaceC8512G.tryAdvance((IntConsumer) consumer);
        }
        if (AbstractC8562d0.f36528a) {
            AbstractC8562d0.m14453a(interfaceC8512G.getClass(), "{0} calling Spliterator.OfInt.tryAdvance((IntConsumer) action::accept)");
            throw null;
        }
        Objects.requireNonNull(consumer);
        return interfaceC8512G.tryAdvance((IntConsumer) new C8584r(consumer, 0));
    }

    /* renamed from: k */
    public static void m14050k(InterfaceC8512G interfaceC8512G, Consumer consumer) {
        if (consumer instanceof IntConsumer) {
            interfaceC8512G.forEachRemaining((IntConsumer) consumer);
        } else {
            if (AbstractC8562d0.f36528a) {
                AbstractC8562d0.m14453a(interfaceC8512G.getClass(), "{0} calling Spliterator.OfInt.forEachRemaining((IntConsumer) action::accept)");
                throw null;
            }
            Objects.requireNonNull(consumer);
            interfaceC8512G.forEachRemaining((IntConsumer) new C8584r(consumer, 0));
        }
    }

    /* renamed from: e */
    public static int m14044e(ChronoLocalDate chronoLocalDate, ChronoLocalDate chronoLocalDate2) {
        int compare = Long.compare(chronoLocalDate.toEpochDay(), chronoLocalDate2.toEpochDay());
        if (compare != 0) {
            return compare;
        }
        return ((AbstractC8399a) chronoLocalDate.mo14112a()).mo14221n().compareTo(chronoLocalDate2.mo14112a().mo14221n());
    }

    /* renamed from: D */
    public static boolean m14018D(InterfaceC8515J interfaceC8515J, Consumer consumer) {
        if (consumer instanceof LongConsumer) {
            return interfaceC8515J.tryAdvance((LongConsumer) consumer);
        }
        if (AbstractC8562d0.f36528a) {
            AbstractC8562d0.m14453a(interfaceC8515J.getClass(), "{0} calling Spliterator.OfLong.tryAdvance((LongConsumer) action::accept)");
            throw null;
        }
        Objects.requireNonNull(consumer);
        return interfaceC8515J.tryAdvance((LongConsumer) new C8848v(consumer, 0));
    }

    /* renamed from: l */
    public static void m14051l(InterfaceC8515J interfaceC8515J, Consumer consumer) {
        if (consumer instanceof LongConsumer) {
            interfaceC8515J.forEachRemaining((LongConsumer) consumer);
        } else {
            if (AbstractC8562d0.f36528a) {
                AbstractC8562d0.m14453a(interfaceC8515J.getClass(), "{0} calling Spliterator.OfLong.forEachRemaining((LongConsumer) action::accept)");
                throw null;
            }
            Objects.requireNonNull(consumer);
            interfaceC8515J.forEachRemaining((LongConsumer) new C8848v(consumer, 0));
        }
    }

    /* renamed from: B */
    public static boolean m14016B(InterfaceC8509D interfaceC8509D, Consumer consumer) {
        if (consumer instanceof DoubleConsumer) {
            return interfaceC8509D.tryAdvance((DoubleConsumer) consumer);
        }
        if (AbstractC8562d0.f36528a) {
            AbstractC8562d0.m14453a(interfaceC8509D.getClass(), "{0} calling Spliterator.OfDouble.tryAdvance((DoubleConsumer) action::accept)");
            throw null;
        }
        Objects.requireNonNull(consumer);
        return interfaceC8509D.tryAdvance((DoubleConsumer) new C8580n(consumer, 0));
    }

    /* renamed from: j */
    public static void m14049j(InterfaceC8509D interfaceC8509D, Consumer consumer) {
        if (consumer instanceof DoubleConsumer) {
            interfaceC8509D.forEachRemaining((DoubleConsumer) consumer);
        } else {
            if (AbstractC8562d0.f36528a) {
                AbstractC8562d0.m14453a(interfaceC8509D.getClass(), "{0} calling Spliterator.OfDouble.forEachRemaining((DoubleConsumer) action::accept)");
                throw null;
            }
            Objects.requireNonNull(consumer);
            interfaceC8509D.forEachRemaining((DoubleConsumer) new C8580n(consumer, 0));
        }
    }

    public Spliterator trySplit() {
        return null;
    }

    public boolean tryAdvance(Object obj) {
        Objects.requireNonNull(obj);
        return false;
    }

    public void forEachRemaining(Object obj) {
        Objects.requireNonNull(obj);
    }

    public long estimateSize() {
        return 0L;
    }

    public int characteristics() {
        return 16448;
    }
}
