package p304j$.util.concurrent;

import java.io.ObjectOutputStream;
import java.io.ObjectStreamField;
import java.security.AccessController;
import java.security.SecureRandom;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import p304j$.util.C8536c0;
import p304j$.util.stream.C8586A;
import p304j$.util.stream.C8700X;
import p304j$.util.stream.C8737e0;
import p304j$.util.stream.C8757i0;
import p304j$.util.stream.C8826w;
import p304j$.util.stream.EnumC8693V2;
import p304j$.util.stream.IntStream;

/* loaded from: classes2.dex */
public class ThreadLocalRandom extends Random {
    private static final long serialVersionUID = -5851777807851030925L;

    /* renamed from: a */
    public long f36471a;

    /* renamed from: b */
    public int f36472b;

    /* renamed from: c */
    public final boolean f36473c;
    private static final ObjectStreamField[] serialPersistentFields = {new ObjectStreamField("rnd", Long.TYPE), new ObjectStreamField("initialized", Boolean.TYPE)};

    /* renamed from: d */
    public static final ThreadLocal f36467d = new ThreadLocal();

    /* renamed from: e */
    public static final AtomicInteger f36468e = new AtomicInteger();

    /* renamed from: f */
    public static final C8557u f36469f = new C8557u();

    /* renamed from: g */
    public static final AtomicLong f36470g = new AtomicLong(m14431f(System.currentTimeMillis()) ^ m14431f(System.nanoTime()));

    public /* synthetic */ ThreadLocalRandom(int i8) {
        this();
    }

    /* renamed from: e */
    public static int m14430e(long j8) {
        long j9 = (j8 ^ (j8 >>> 33)) * (-49064778989728563L);
        return (int) (((j9 ^ (j9 >>> 33)) * (-4265267296055464877L)) >>> 32);
    }

    /* renamed from: f */
    public static long m14431f(long j8) {
        long j9 = (j8 ^ (j8 >>> 33)) * (-49064778989728563L);
        long j10 = (j9 ^ (j9 >>> 33)) * (-4265267296055464877L);
        return j10 ^ (j10 >>> 33);
    }

    private ThreadLocalRandom() {
        this.f36473c = true;
    }

    /* renamed from: d */
    public static final void m14429d() {
        int addAndGet = f36468e.addAndGet(-1640531527);
        if (addAndGet == 0) {
            addAndGet = 1;
        }
        long m14431f = m14431f(f36470g.getAndAdd(-4942790177534073029L));
        ThreadLocalRandom threadLocalRandom = (ThreadLocalRandom) f36469f.get();
        threadLocalRandom.f36471a = m14431f;
        threadLocalRandom.f36472b = addAndGet;
    }

    public static ThreadLocalRandom current() {
        ThreadLocalRandom threadLocalRandom = (ThreadLocalRandom) f36469f.get();
        if (threadLocalRandom.f36472b == 0) {
            m14429d();
        }
        return threadLocalRandom;
    }

    @Override // java.util.Random
    public final void setSeed(long j8) {
        if (this.f36473c) {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: g */
    public final long m14435g() {
        long j8 = this.f36471a - 7046029254386353131L;
        this.f36471a = j8;
        return j8;
    }

    @Override // java.util.Random
    public final int next(int i8) {
        return nextInt() >>> (32 - i8);
    }

    /* renamed from: c */
    public final long m14434c(long j8, long j9) {
        long m14431f = m14431f(m14435g());
        if (j8 >= j9) {
            return m14431f;
        }
        long j10 = j9 - j8;
        long j11 = j10 - 1;
        if ((j10 & j11) == 0) {
            return (m14431f & j11) + j8;
        }
        if (j10 > 0) {
            while (true) {
                long j12 = m14431f >>> 1;
                long j13 = j12 + j11;
                long j14 = j12 % j10;
                if (j13 - j14 >= 0) {
                    return j14 + j8;
                }
                m14431f = m14431f(m14435g());
            }
        } else {
            while (true) {
                if (m14431f >= j8 && m14431f < j9) {
                    return m14431f;
                }
                m14431f = m14431f(m14435g());
            }
        }
    }

    /* renamed from: b */
    public final int m14433b(int i8, int i9) {
        int m14430e = m14430e(m14435g());
        if (i8 >= i9) {
            return m14430e;
        }
        int i10 = i9 - i8;
        int i11 = i10 - 1;
        if ((i10 & i11) == 0) {
            return (m14430e & i11) + i8;
        }
        if (i10 > 0) {
            int i12 = m14430e >>> 1;
            while (true) {
                int i13 = i12 + i11;
                int i14 = i12 % i10;
                if (i13 - i14 >= 0) {
                    return i14 + i8;
                }
                i12 = m14430e(m14435g()) >>> 1;
            }
        } else {
            while (true) {
                if (m14430e >= i8 && m14430e < i9) {
                    return m14430e;
                }
                m14430e = m14430e(m14435g());
            }
        }
    }

    /* renamed from: a */
    public final double m14432a(double d8, double d9) {
        double nextLong = (nextLong() >>> 11) * 1.1102230246251565E-16d;
        if (d8 >= d9) {
            return nextLong;
        }
        double d10 = ((d9 - d8) * nextLong) + d8;
        return d10 >= d9 ? Double.longBitsToDouble(Double.doubleToLongBits(d9) - 1) : d10;
    }

    @Override // java.util.Random
    public final int nextInt() {
        return m14430e(m14435g());
    }

    @Override // java.util.Random
    public final int nextInt(int i8) {
        if (i8 <= 0) {
            throw new IllegalArgumentException("bound must be positive");
        }
        int m14430e = m14430e(m14435g());
        int i9 = i8 - 1;
        if ((i8 & i9) == 0) {
            return m14430e & i9;
        }
        while (true) {
            int i10 = m14430e >>> 1;
            int i11 = i10 + i9;
            int i12 = i10 % i8;
            if (i11 - i12 >= 0) {
                return i12;
            }
            m14430e = m14430e(m14435g());
        }
    }

    public int nextInt(int i8, int i9) {
        if (i8 >= i9) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        return m14433b(i8, i9);
    }

    @Override // java.util.Random
    public final long nextLong() {
        return m14431f(m14435g());
    }

    public final long nextLong(long j8) {
        if (j8 <= 0) {
            throw new IllegalArgumentException("bound must be positive");
        }
        long m14431f = m14431f(m14435g());
        long j9 = j8 - 1;
        if ((j8 & j9) == 0) {
            return m14431f & j9;
        }
        while (true) {
            long j10 = m14431f >>> 1;
            long j11 = j10 + j9;
            long j12 = j10 % j8;
            if (j11 - j12 >= 0) {
                return j12;
            }
            m14431f = m14431f(m14435g());
        }
    }

    public final long nextLong(long j8, long j9) {
        if (j8 >= j9) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        return m14434c(j8, j9);
    }

    @Override // java.util.Random
    public final double nextDouble() {
        return (m14431f(m14435g()) >>> 11) * 1.1102230246251565E-16d;
    }

    public final double nextDouble(double d8) {
        if (d8 <= 0.0d) {
            throw new IllegalArgumentException("bound must be positive");
        }
        double m14431f = (m14431f(m14435g()) >>> 11) * 1.1102230246251565E-16d * d8;
        return m14431f < d8 ? m14431f : Double.longBitsToDouble(Double.doubleToLongBits(d8) - 1);
    }

    public final double nextDouble(double d8, double d9) {
        if (d8 >= d9) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        return m14432a(d8, d9);
    }

    @Override // java.util.Random
    public final boolean nextBoolean() {
        return m14430e(m14435g()) < 0;
    }

    @Override // java.util.Random
    public final float nextFloat() {
        return (m14430e(m14435g()) >>> 8) * 5.9604645E-8f;
    }

    @Override // java.util.Random
    public final double nextGaussian() {
        ThreadLocal threadLocal = f36467d;
        Double d8 = (Double) threadLocal.get();
        if (d8 != null) {
            threadLocal.set(null);
            return d8.doubleValue();
        }
        while (true) {
            double nextDouble = (nextDouble() * 2.0d) - 1.0d;
            double nextDouble2 = (nextDouble() * 2.0d) - 1.0d;
            double d9 = (nextDouble2 * nextDouble2) + (nextDouble * nextDouble);
            if (d9 < 1.0d && d9 != 0.0d) {
                double sqrt = StrictMath.sqrt((StrictMath.log(d9) * (-2.0d)) / d9);
                threadLocal.set(Double.valueOf(nextDouble2 * sqrt));
                return nextDouble * sqrt;
            }
        }
    }

    @Override // java.util.Random
    public final IntStream ints(long j8) {
        if (j8 < 0) {
            throw new IllegalArgumentException("size must be non-negative");
        }
        C8559w c8559w = new C8559w(0L, j8, Integer.MAX_VALUE, 0);
        return IntStream.Wrapper.convert(new C8700X(c8559w, EnumC8693V2.m14543s(c8559w), false));
    }

    @Override // java.util.Random
    public final java.util.stream.IntStream ints() {
        C8559w c8559w = new C8559w(0L, Long.MAX_VALUE, Integer.MAX_VALUE, 0);
        return IntStream.Wrapper.convert(new C8700X(c8559w, EnumC8693V2.m14543s(c8559w), false));
    }

    @Override // java.util.Random
    public final java.util.stream.IntStream ints(long j8, int i8, int i9) {
        if (j8 < 0) {
            throw new IllegalArgumentException("size must be non-negative");
        }
        if (i8 >= i9) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        C8559w c8559w = new C8559w(0L, j8, i8, i9);
        return IntStream.Wrapper.convert(new C8700X(c8559w, EnumC8693V2.m14543s(c8559w), false));
    }

    @Override // java.util.Random
    public final java.util.stream.IntStream ints(int i8, int i9) {
        if (i8 >= i9) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        C8559w c8559w = new C8559w(0L, Long.MAX_VALUE, i8, i9);
        return IntStream.Wrapper.convert(new C8700X(c8559w, EnumC8693V2.m14543s(c8559w), false));
    }

    @Override // java.util.Random
    public final LongStream longs(long j8) {
        if (j8 < 0) {
            throw new IllegalArgumentException("size must be non-negative");
        }
        C8560x c8560x = new C8560x(0L, j8, Long.MAX_VALUE, 0L);
        return C8757i0.m14604j(new C8737e0(c8560x, EnumC8693V2.m14543s(c8560x), false));
    }

    @Override // java.util.Random
    public final LongStream longs() {
        C8560x c8560x = new C8560x(0L, Long.MAX_VALUE, Long.MAX_VALUE, 0L);
        return C8757i0.m14604j(new C8737e0(c8560x, EnumC8693V2.m14543s(c8560x), false));
    }

    @Override // java.util.Random
    public final LongStream longs(long j8, long j9, long j10) {
        if (j8 < 0) {
            throw new IllegalArgumentException("size must be non-negative");
        }
        if (j9 >= j10) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        C8560x c8560x = new C8560x(0L, j8, j9, j10);
        return C8757i0.m14604j(new C8737e0(c8560x, EnumC8693V2.m14543s(c8560x), false));
    }

    @Override // java.util.Random
    public final LongStream longs(long j8, long j9) {
        if (j8 >= j9) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        C8560x c8560x = new C8560x(0L, Long.MAX_VALUE, j8, j9);
        return C8757i0.m14604j(new C8737e0(c8560x, EnumC8693V2.m14543s(c8560x), false));
    }

    @Override // java.util.Random
    public final DoubleStream doubles(long j8) {
        if (j8 < 0) {
            throw new IllegalArgumentException("size must be non-negative");
        }
        C8558v c8558v = new C8558v(0L, j8, Double.MAX_VALUE, 0.0d);
        return C8586A.m14463j(new C8826w(c8558v, EnumC8693V2.m14543s(c8558v), false));
    }

    @Override // java.util.Random
    public final DoubleStream doubles() {
        C8558v c8558v = new C8558v(0L, Long.MAX_VALUE, Double.MAX_VALUE, 0.0d);
        return C8586A.m14463j(new C8826w(c8558v, EnumC8693V2.m14543s(c8558v), false));
    }

    @Override // java.util.Random
    public final DoubleStream doubles(long j8, double d8, double d9) {
        if (j8 < 0) {
            throw new IllegalArgumentException("size must be non-negative");
        }
        if (d8 >= d9) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        C8558v c8558v = new C8558v(0L, j8, d8, d9);
        return C8586A.m14463j(new C8826w(c8558v, EnumC8693V2.m14543s(c8558v), false));
    }

    @Override // java.util.Random
    public final DoubleStream doubles(double d8, double d9) {
        if (d8 >= d9) {
            throw new IllegalArgumentException("bound must be greater than origin");
        }
        C8558v c8558v = new C8558v(0L, Long.MAX_VALUE, d8, d9);
        return C8586A.m14463j(new C8826w(c8558v, EnumC8693V2.m14543s(c8558v), false));
    }

    static {
        if (((Boolean) AccessController.doPrivileged(new C8536c0(1))).booleanValue()) {
            byte[] seed = SecureRandom.getSeed(8);
            long j8 = seed[0] & 255;
            for (int i8 = 1; i8 < 8; i8++) {
                j8 = (j8 << 8) | (seed[i8] & 255);
            }
            f36470g.set(j8);
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        ObjectOutputStream.PutField putFields = objectOutputStream.putFields();
        putFields.put("rnd", this.f36471a);
        putFields.put("initialized", true);
        objectOutputStream.writeFields();
    }

    private Object readResolve() {
        return current();
    }
}
