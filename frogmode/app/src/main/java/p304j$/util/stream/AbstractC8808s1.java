package p304j$.util.stream;

import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.Function;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.LongConsumer;
import java.util.function.Predicate;
import p304j$.util.InterfaceC8509D;
import p304j$.util.InterfaceC8512G;
import p304j$.util.InterfaceC8515J;
import p304j$.util.Objects;
import p304j$.util.Spliterator;
import p304j$.util.concurrent.C8555s;
import p304j$.util.function.C8572h;

/* renamed from: j$.util.stream.s1 */
/* loaded from: classes2.dex */
public abstract class AbstractC8808s1 implements InterfaceC8595B3 {

    /* renamed from: a */
    public static final C8691V0 f36935a = new C8691V0();

    /* renamed from: b */
    public static final C8681T0 f36936b = new C8681T0();

    /* renamed from: c */
    public static final C8686U0 f36937c = new C8686U0();

    /* renamed from: d */
    public static final C8676S0 f36938d = new C8676S0();

    /* renamed from: e */
    public static final int[] f36939e = new int[0];

    /* renamed from: f */
    public static final long[] f36940f = new long[0];

    /* renamed from: g */
    public static final double[] f36941g = new double[0];

    /* renamed from: Y */
    public abstract InterfaceC8653N1 mo14482Y();

    @Override // p304j$.util.stream.InterfaceC8595B3
    /* renamed from: d */
    public /* synthetic */ int mo14449d() {
        return 0;
    }

    /* renamed from: N */
    public static C8572h m14632N(Function function) {
        C8572h c8572h = new C8572h(4);
        c8572h.f36552b = function;
        return c8572h;
    }

    /* renamed from: x */
    public static long m14663x(long j8, long j9, long j10) {
        if (j8 >= 0) {
            return Math.max(-1L, Math.min(j8 - j9, j10));
        }
        return -1L;
    }

    /* renamed from: A */
    public static long m14619A(long j8, long j9) {
        long j10 = j9 >= 0 ? j8 + j9 : Long.MAX_VALUE;
        if (j10 >= 0) {
            return j10;
        }
        return Long.MAX_VALUE;
    }

    /* renamed from: y */
    public static Spliterator m14664y(EnumC8698W2 enumC8698W2, Spliterator spliterator, long j8, long j9) {
        long m14619A = m14619A(j8, j9);
        int i8 = AbstractC8799q2.f36914a[enumC8698W2.ordinal()];
        if (i8 == 1) {
            return new C8795p3(spliterator, j8, m14619A);
        }
        if (i8 == 2) {
            return new C8780m3((InterfaceC8512G) spliterator, j8, m14619A);
        }
        if (i8 == 3) {
            return new C8785n3((InterfaceC8515J) spliterator, j8, m14619A);
        }
        if (i8 != 4) {
            throw new IllegalStateException("Unknown shape " + enumC8698W2);
        }
        return new C8775l3((InterfaceC8509D) spliterator, j8, m14619A);
    }

    /* renamed from: W */
    public static C8555s m14641W(EnumC8797q0 enumC8797q0, Predicate predicate) {
        Objects.requireNonNull(predicate);
        Objects.requireNonNull(enumC8797q0);
        return new C8555s(EnumC8698W2.REFERENCE, enumC8797q0, new C8555s(5, enumC8797q0, predicate));
    }

    /* renamed from: H */
    public static AbstractC8696W0 m14626H(EnumC8698W2 enumC8698W2) {
        int i8 = AbstractC8607E0.f36603a[enumC8698W2.ordinal()];
        if (i8 == 1) {
            return f36935a;
        }
        if (i8 == 2) {
            return f36936b;
        }
        if (i8 == 3) {
            return f36937c;
        }
        if (i8 == 4) {
            return f36938d;
        }
        throw new IllegalStateException("Unknown shape " + enumC8698W2);
    }

    /* renamed from: S */
    public static C8555s m14637S(EnumC8797q0 enumC8797q0) {
        Objects.requireNonNull(null);
        Objects.requireNonNull(enumC8797q0);
        return new C8555s(EnumC8698W2.INT_VALUE, enumC8797q0, new C8767k0(enumC8797q0, 1));
    }

    /* renamed from: X */
    public static C8764j2 m14642X(AbstractC8712Z1 abstractC8712Z1, long j8, long j9) {
        if (j8 < 0) {
            throw new IllegalArgumentException("Skip must be non-negative: " + j8);
        }
        return new C8764j2(abstractC8712Z1, m14627I(j9), j8, j9);
    }

    /* renamed from: w */
    public static InterfaceC8602D0 m14662w(InterfaceC8602D0 interfaceC8602D0, long j8, long j9, IntFunction intFunction) {
        if (j8 == 0 && j9 == interfaceC8602D0.count()) {
            return interfaceC8602D0;
        }
        Spliterator spliterator = interfaceC8602D0.spliterator();
        long j10 = j9 - j8;
        InterfaceC8822v0 m14665z = m14665z(j10, intFunction);
        m14665z.mo14467m(j10);
        for (int i8 = 0; i8 < j8 && spliterator.tryAdvance(new C8675S(12)); i8++) {
        }
        if (j9 == interfaceC8602D0.count()) {
            spliterator.forEachRemaining(m14665z);
        } else {
            for (int i9 = 0; i9 < j10 && spliterator.tryAdvance(m14665z); i9++) {
            }
        }
        m14665z.mo14466l();
        return m14665z.mo14527a();
    }

    /* renamed from: F */
    public static AbstractC8612F0 m14624F(EnumC8698W2 enumC8698W2, InterfaceC8602D0 interfaceC8602D0, InterfaceC8602D0 interfaceC8602D02) {
        int i8 = AbstractC8607E0.f36603a[enumC8698W2.ordinal()];
        if (i8 == 1) {
            return new C8657O0(interfaceC8602D0, interfaceC8602D02);
        }
        if (i8 == 2) {
            return new C8642L0((InterfaceC8842z0) interfaceC8602D0, (InterfaceC8842z0) interfaceC8602D02);
        }
        if (i8 == 3) {
            return new C8647M0((InterfaceC8592B0) interfaceC8602D0, (InterfaceC8592B0) interfaceC8602D02);
        }
        if (i8 != 4) {
            throw new IllegalStateException("Unknown shape " + enumC8698W2);
        }
        return new C8637K0((InterfaceC8832x0) interfaceC8602D0, (InterfaceC8832x0) interfaceC8602D02);
    }

    /* renamed from: U */
    public static C8555s m14639U(EnumC8797q0 enumC8797q0) {
        Objects.requireNonNull(null);
        Objects.requireNonNull(enumC8797q0);
        return new C8555s(EnumC8698W2.LONG_VALUE, enumC8797q0, new C8767k0(enumC8797q0, 0));
    }

    /* renamed from: k */
    public static void m14650k() {
        throw new IllegalStateException("called wrong accept method");
    }

    /* renamed from: Q */
    public static C8555s m14635Q(EnumC8797q0 enumC8797q0) {
        Objects.requireNonNull(null);
        Objects.requireNonNull(enumC8797q0);
        return new C8555s(EnumC8698W2.DOUBLE_VALUE, enumC8797q0, new C8767k0(enumC8797q0, 2));
    }

    /* renamed from: l */
    public static void m14651l() {
        throw new IllegalStateException("called wrong accept method");
    }

    /* renamed from: z */
    public static InterfaceC8822v0 m14665z(long j8, IntFunction intFunction) {
        if (j8 >= 0 && j8 < 2147483639) {
            return new C8701X0(j8, intFunction);
        }
        return new C8793p1();
    }

    /* renamed from: a */
    public static void m14643a() {
        throw new IllegalStateException("called wrong accept method");
    }

    /* renamed from: g */
    public static void m14646g(InterfaceC8744f2 interfaceC8744f2, Integer num) {
        if (AbstractC8605D3.f36600a) {
            AbstractC8605D3.m14494a(interfaceC8744f2.getClass(), "{0} calling Sink.OfInt.accept(Integer)");
            throw null;
        }
        interfaceC8744f2.accept(num.intValue());
    }

    /* renamed from: i */
    public static void m14648i(InterfaceC8749g2 interfaceC8749g2, Long l8) {
        if (AbstractC8605D3.f36600a) {
            AbstractC8605D3.m14494a(interfaceC8749g2.getClass(), "{0} calling Sink.OfLong.accept(Long)");
            throw null;
        }
        interfaceC8749g2.accept(l8.longValue());
    }

    /* renamed from: O */
    public static InterfaceC8812t0 m14633O(long j8) {
        if (j8 < 0 || j8 >= 2147483639) {
            return new C8717a1();
        }
        return new C8711Z0(j8);
    }

    /* renamed from: e */
    public static void m14644e(InterfaceC8739e2 interfaceC8739e2, Double d8) {
        if (AbstractC8605D3.f36600a) {
            AbstractC8605D3.m14494a(interfaceC8739e2.getClass(), "{0} calling Sink.OfDouble.accept(Double)");
            throw null;
        }
        interfaceC8739e2.accept(d8.doubleValue());
    }

    /* renamed from: T */
    public static C8774l2 m14638T(AbstractC8710Z abstractC8710Z, long j8, long j9) {
        if (j8 < 0) {
            throw new IllegalArgumentException("Skip must be non-negative: " + j8);
        }
        return new C8774l2(abstractC8710Z, m14627I(j9), j8, j9);
    }

    /* renamed from: P */
    public static InterfaceC8817u0 m14634P(long j8) {
        if (j8 < 0 || j8 >= 2147483639) {
            return new C8763j1();
        }
        return new C8758i1(j8);
    }

    /* renamed from: m */
    public static Object[] m14652m(InterfaceC8597C0 interfaceC8597C0, IntFunction intFunction) {
        if (AbstractC8605D3.f36600a) {
            AbstractC8605D3.m14494a(interfaceC8597C0.getClass(), "{0} calling Node.OfPrimitive.asArray");
            throw null;
        }
        if (interfaceC8597C0.count() >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object[] objArr = (Object[]) intFunction.apply((int) interfaceC8597C0.count());
        interfaceC8597C0.mo14491j(objArr, 0);
        return objArr;
    }

    /* renamed from: G */
    public static InterfaceC8807s0 m14625G(long j8) {
        if (j8 < 0 || j8 >= 2147483639) {
            return new C8671R0();
        }
        return new C8667Q0(j8);
    }

    /* renamed from: B */
    public static InterfaceC8602D0 m14620B(AbstractC8715a abstractC8715a, Spliterator spliterator, boolean z8, IntFunction intFunction) {
        long m14567F = abstractC8715a.m14567F(spliterator);
        if (m14567F < 0 || !spliterator.hasCharacteristics(16384)) {
            C8631J c8631j = new C8631J();
            c8631j.f36658a = intFunction;
            InterfaceC8602D0 interfaceC8602D0 = (InterfaceC8602D0) new C8627I0(abstractC8715a, spliterator, c8631j, new C8675S(20), 3).invoke();
            return z8 ? m14628J(interfaceC8602D0, intFunction) : interfaceC8602D0;
        }
        if (m14567F >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object[] objArr = (Object[]) intFunction.apply((int) m14567F);
        new C8783n1(spliterator, abstractC8715a, objArr).invoke();
        return new C8617G0(objArr);
    }

    /* renamed from: r */
    public static void m14657r(InterfaceC8842z0 interfaceC8842z0, Consumer consumer) {
        if (consumer instanceof IntConsumer) {
            interfaceC8842z0.mo14487f((IntConsumer) consumer);
        } else {
            if (AbstractC8605D3.f36600a) {
                AbstractC8605D3.m14494a(interfaceC8842z0.getClass(), "{0} calling Node.OfInt.forEachRemaining(Consumer)");
                throw null;
            }
            ((InterfaceC8512G) interfaceC8842z0.spliterator()).forEachRemaining(consumer);
        }
    }

    /* renamed from: V */
    public static C8784n2 m14640V(AbstractC8747g0 abstractC8747g0, long j8, long j9) {
        if (j8 < 0) {
            throw new IllegalArgumentException("Skip must be non-negative: " + j8);
        }
        return new C8784n2(abstractC8747g0, m14627I(j9), j8, j9);
    }

    /* renamed from: o */
    public static void m14654o(InterfaceC8842z0 interfaceC8842z0, Integer[] numArr, int i8) {
        if (AbstractC8605D3.f36600a) {
            AbstractC8605D3.m14494a(interfaceC8842z0.getClass(), "{0} calling Node.OfInt.copyInto(Integer[], int)");
            throw null;
        }
        int[] iArr = (int[]) interfaceC8842z0.mo14486e();
        for (int i9 = 0; i9 < iArr.length; i9++) {
            numArr[i8 + i9] = Integer.valueOf(iArr[i9]);
        }
    }

    /* renamed from: u */
    public static InterfaceC8842z0 m14660u(InterfaceC8842z0 interfaceC8842z0, long j8, long j9) {
        if (j8 == 0 && j9 == interfaceC8842z0.count()) {
            return interfaceC8842z0;
        }
        long j10 = j9 - j8;
        InterfaceC8512G interfaceC8512G = (InterfaceC8512G) interfaceC8842z0.spliterator();
        InterfaceC8812t0 m14633O = m14633O(j10);
        m14633O.mo14467m(j10);
        for (int i8 = 0; i8 < j8 && interfaceC8512G.tryAdvance((IntConsumer) new C8837y0(0)); i8++) {
        }
        if (j9 == interfaceC8842z0.count()) {
            interfaceC8512G.forEachRemaining((IntConsumer) m14633O);
        } else {
            for (int i9 = 0; i9 < j10 && interfaceC8512G.tryAdvance((IntConsumer) m14633O); i9++) {
            }
        }
        m14633O.mo14466l();
        return m14633O.mo14527a();
    }

    /* renamed from: D */
    public static InterfaceC8842z0 m14622D(AbstractC8715a abstractC8715a, Spliterator spliterator, boolean z8) {
        long m14567F = abstractC8715a.m14567F(spliterator);
        if (m14567F < 0 || !spliterator.hasCharacteristics(16384)) {
            InterfaceC8842z0 interfaceC8842z0 = (InterfaceC8842z0) new C8627I0(abstractC8715a, spliterator, new C8675S(16), new C8675S(17), 1).invoke();
            return z8 ? m14630L(interfaceC8842z0) : interfaceC8842z0;
        }
        if (m14567F >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        int[] iArr = new int[(int) m14567F];
        new C8773l1(spliterator, abstractC8715a, iArr).invoke();
        return new C8706Y0(iArr);
    }

    /* renamed from: E */
    public static InterfaceC8592B0 m14623E(AbstractC8715a abstractC8715a, Spliterator spliterator, boolean z8) {
        long m14567F = abstractC8715a.m14567F(spliterator);
        if (m14567F < 0 || !spliterator.hasCharacteristics(16384)) {
            InterfaceC8592B0 interfaceC8592B0 = (InterfaceC8592B0) new C8627I0(abstractC8715a, spliterator, new C8675S(18), new C8675S(19), 2).invoke();
            return z8 ? m14631M(interfaceC8592B0) : interfaceC8592B0;
        }
        if (m14567F >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        long[] jArr = new long[(int) m14567F];
        new C8778m1(spliterator, abstractC8715a, jArr).invoke();
        return new C8753h1(jArr);
    }

    /* renamed from: s */
    public static void m14658s(InterfaceC8592B0 interfaceC8592B0, Consumer consumer) {
        if (consumer instanceof LongConsumer) {
            interfaceC8592B0.mo14487f((LongConsumer) consumer);
        } else {
            if (AbstractC8605D3.f36600a) {
                AbstractC8605D3.m14494a(interfaceC8592B0.getClass(), "{0} calling Node.OfLong.forEachRemaining(Consumer)");
                throw null;
            }
            ((InterfaceC8515J) interfaceC8592B0.spliterator()).forEachRemaining(consumer);
        }
    }

    /* renamed from: p */
    public static void m14655p(InterfaceC8592B0 interfaceC8592B0, Long[] lArr, int i8) {
        if (AbstractC8605D3.f36600a) {
            AbstractC8605D3.m14494a(interfaceC8592B0.getClass(), "{0} calling Node.OfInt.copyInto(Long[], int)");
            throw null;
        }
        long[] jArr = (long[]) interfaceC8592B0.mo14486e();
        for (int i9 = 0; i9 < jArr.length; i9++) {
            lArr[i8 + i9] = Long.valueOf(jArr[i9]);
        }
    }

    /* renamed from: v */
    public static InterfaceC8592B0 m14661v(InterfaceC8592B0 interfaceC8592B0, long j8, long j9) {
        if (j8 == 0 && j9 == interfaceC8592B0.count()) {
            return interfaceC8592B0;
        }
        long j10 = j9 - j8;
        InterfaceC8515J interfaceC8515J = (InterfaceC8515J) interfaceC8592B0.spliterator();
        InterfaceC8817u0 m14634P = m14634P(j10);
        m14634P.mo14467m(j10);
        for (int i8 = 0; i8 < j8 && interfaceC8515J.tryAdvance((LongConsumer) new C8587A0(0)); i8++) {
        }
        if (j9 == interfaceC8592B0.count()) {
            interfaceC8515J.forEachRemaining((LongConsumer) m14634P);
        } else {
            for (int i9 = 0; i9 < j10 && interfaceC8515J.tryAdvance((LongConsumer) m14634P); i9++) {
            }
        }
        m14634P.mo14466l();
        return m14634P.mo14527a();
    }

    /* renamed from: C */
    public static InterfaceC8832x0 m14621C(AbstractC8715a abstractC8715a, Spliterator spliterator, boolean z8) {
        long m14567F = abstractC8715a.m14567F(spliterator);
        if (m14567F < 0 || !spliterator.hasCharacteristics(16384)) {
            InterfaceC8832x0 interfaceC8832x0 = (InterfaceC8832x0) new C8627I0(abstractC8715a, spliterator, new C8675S(14), new C8675S(15), 0).invoke();
            return z8 ? m14629K(interfaceC8832x0) : interfaceC8832x0;
        }
        if (m14567F >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        double[] dArr = new double[(int) m14567F];
        new C8768k1(spliterator, abstractC8715a, dArr).invoke();
        return new C8662P0(dArr);
    }

    /* renamed from: R */
    public static C8794p2 m14636R(AbstractC8836y abstractC8836y, long j8, long j9) {
        if (j8 < 0) {
            throw new IllegalArgumentException("Skip must be non-negative: " + j8);
        }
        return new C8794p2(abstractC8836y, m14627I(j9), j8, j9);
    }

    /* renamed from: J */
    public static InterfaceC8602D0 m14628J(InterfaceC8602D0 interfaceC8602D0, IntFunction intFunction) {
        if (interfaceC8602D0.mo14493r() <= 0) {
            return interfaceC8602D0;
        }
        long count = interfaceC8602D0.count();
        if (count >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object[] objArr = (Object[]) intFunction.apply((int) count);
        new C8803r1(interfaceC8602D0, objArr, 1).invoke();
        return new C8617G0(objArr);
    }

    /* renamed from: q */
    public static void m14656q(InterfaceC8832x0 interfaceC8832x0, Consumer consumer) {
        if (consumer instanceof DoubleConsumer) {
            interfaceC8832x0.mo14487f((DoubleConsumer) consumer);
        } else {
            if (AbstractC8605D3.f36600a) {
                AbstractC8605D3.m14494a(interfaceC8832x0.getClass(), "{0} calling Node.OfLong.forEachRemaining(Consumer)");
                throw null;
            }
            ((InterfaceC8509D) interfaceC8832x0.spliterator()).forEachRemaining(consumer);
        }
    }

    /* renamed from: L */
    public static InterfaceC8842z0 m14630L(InterfaceC8842z0 interfaceC8842z0) {
        if (interfaceC8842z0.mo14493r() <= 0) {
            return interfaceC8842z0;
        }
        long count = interfaceC8842z0.count();
        if (count >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        int[] iArr = new int[(int) count];
        new C8798q1(interfaceC8842z0, iArr, 0).invoke();
        return new C8706Y0(iArr);
    }

    /* renamed from: n */
    public static void m14653n(InterfaceC8832x0 interfaceC8832x0, Double[] dArr, int i8) {
        if (AbstractC8605D3.f36600a) {
            AbstractC8605D3.m14494a(interfaceC8832x0.getClass(), "{0} calling Node.OfDouble.copyInto(Double[], int)");
            throw null;
        }
        double[] dArr2 = (double[]) interfaceC8832x0.mo14486e();
        for (int i9 = 0; i9 < dArr2.length; i9++) {
            dArr[i8 + i9] = Double.valueOf(dArr2[i9]);
        }
    }

    /* renamed from: t */
    public static InterfaceC8832x0 m14659t(InterfaceC8832x0 interfaceC8832x0, long j8, long j9) {
        if (j8 == 0 && j9 == interfaceC8832x0.count()) {
            return interfaceC8832x0;
        }
        long j10 = j9 - j8;
        InterfaceC8509D interfaceC8509D = (InterfaceC8509D) interfaceC8832x0.spliterator();
        InterfaceC8807s0 m14625G = m14625G(j10);
        m14625G.mo14467m(j10);
        for (int i8 = 0; i8 < j8 && interfaceC8509D.tryAdvance((DoubleConsumer) new C8827w0(0)); i8++) {
        }
        if (j9 == interfaceC8832x0.count()) {
            interfaceC8509D.forEachRemaining((DoubleConsumer) m14625G);
        } else {
            for (int i9 = 0; i9 < j10 && interfaceC8509D.tryAdvance((DoubleConsumer) m14625G); i9++) {
            }
        }
        m14625G.mo14466l();
        return m14625G.mo14527a();
    }

    /* renamed from: M */
    public static InterfaceC8592B0 m14631M(InterfaceC8592B0 interfaceC8592B0) {
        if (interfaceC8592B0.mo14493r() <= 0) {
            return interfaceC8592B0;
        }
        long count = interfaceC8592B0.count();
        if (count >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        long[] jArr = new long[(int) count];
        new C8798q1(interfaceC8592B0, jArr, 0).invoke();
        return new C8753h1(jArr);
    }

    /* renamed from: I */
    public static int m14627I(long j8) {
        return (j8 != -1 ? EnumC8693V2.f36753u : 0) | EnumC8693V2.f36752t;
    }

    /* renamed from: K */
    public static InterfaceC8832x0 m14629K(InterfaceC8832x0 interfaceC8832x0) {
        if (interfaceC8832x0.mo14493r() <= 0) {
            return interfaceC8832x0;
        }
        long count = interfaceC8832x0.count();
        if (count >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        double[] dArr = new double[(int) count];
        new C8798q1(interfaceC8832x0, dArr, 0).invoke();
        return new C8662P0(dArr);
    }

    @Override // p304j$.util.stream.InterfaceC8595B3
    /* renamed from: b */
    public Object mo14447b(AbstractC8715a abstractC8715a, Spliterator spliterator) {
        InterfaceC8653N1 mo14482Y = mo14482Y();
        abstractC8715a.m14570Q(spliterator, mo14482Y);
        return mo14482Y.get();
    }

    @Override // p304j$.util.stream.InterfaceC8595B3
    /* renamed from: c */
    public Object mo14448c(AbstractC8715a abstractC8715a, Spliterator spliterator) {
        return ((InterfaceC8653N1) new C8687U1(this, abstractC8715a, spliterator).invoke()).get();
    }
}
