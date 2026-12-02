package p304j$.util.stream;

import java.util.concurrent.atomic.AtomicLong;
import p304j$.util.InterfaceC8509D;
import p304j$.util.InterfaceC8512G;
import p304j$.util.InterfaceC8515J;
import p304j$.util.InterfaceC8518M;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.x3 */
/* loaded from: classes2.dex */
public abstract class AbstractC8835x3 {

    /* renamed from: a */
    public final Spliterator f36974a;

    /* renamed from: b */
    public final boolean f36975b;

    /* renamed from: c */
    public final int f36976c;

    /* renamed from: d */
    public final long f36977d;

    /* renamed from: e */
    public final AtomicLong f36978e;

    /* renamed from: c */
    public abstract Spliterator mo14616c(Spliterator spliterator);

    public AbstractC8835x3(Spliterator spliterator, long j8, long j9) {
        this.f36974a = spliterator;
        this.f36975b = j9 < 0;
        this.f36977d = j9 >= 0 ? j9 : 0L;
        this.f36976c = 128;
        this.f36978e = new AtomicLong(j9 >= 0 ? j8 + j9 : j8);
    }

    public AbstractC8835x3(Spliterator spliterator, AbstractC8835x3 abstractC8835x3) {
        this.f36974a = spliterator;
        this.f36975b = abstractC8835x3.f36975b;
        this.f36978e = abstractC8835x3.f36978e;
        this.f36977d = abstractC8835x3.f36977d;
        this.f36976c = abstractC8835x3.f36976c;
    }

    /* renamed from: b */
    public final long m14667b(long j8) {
        AtomicLong atomicLong;
        long j9;
        boolean z8;
        long min;
        do {
            atomicLong = this.f36978e;
            j9 = atomicLong.get();
            z8 = this.f36975b;
            if (j9 != 0) {
                min = Math.min(j9, j8);
                if (min <= 0) {
                    break;
                }
            } else {
                if (z8) {
                    return j8;
                }
                return 0L;
            }
        } while (!atomicLong.compareAndSet(j9, j9 - min));
        if (z8) {
            return Math.max(j8 - min, 0L);
        }
        long j10 = this.f36977d;
        return j9 > j10 ? Math.max(min - (j9 - j10), 0L) : min;
    }

    /* renamed from: d */
    public final EnumC8830w3 m14668d() {
        if (this.f36978e.get() > 0) {
            return EnumC8830w3.MAYBE_MORE;
        }
        return this.f36975b ? EnumC8830w3.UNLIMITED : EnumC8830w3.NO_MORE;
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public final Spliterator m19811trySplit() {
        Spliterator trySplit;
        if (this.f36978e.get() == 0 || (trySplit = this.f36974a.trySplit()) == null) {
            return null;
        }
        return mo14616c(trySplit);
    }

    public final long estimateSize() {
        return this.f36974a.estimateSize();
    }

    public final int characteristics() {
        return this.f36974a.characteristics() & (-16465);
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ InterfaceC8518M m19810trySplit() {
        return (InterfaceC8518M) m19811trySplit();
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ InterfaceC8512G m19808trySplit() {
        return (InterfaceC8512G) m19811trySplit();
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ InterfaceC8515J m19809trySplit() {
        return (InterfaceC8515J) m19811trySplit();
    }

    public /* bridge */ /* synthetic */ InterfaceC8509D trySplit() {
        return (InterfaceC8509D) m19811trySplit();
    }
}
