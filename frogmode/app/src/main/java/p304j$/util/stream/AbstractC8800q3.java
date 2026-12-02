package p304j$.util.stream;

import p304j$.util.InterfaceC8509D;
import p304j$.util.InterfaceC8512G;
import p304j$.util.InterfaceC8515J;
import p304j$.util.InterfaceC8518M;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.q3 */
/* loaded from: classes2.dex */
public abstract class AbstractC8800q3 {

    /* renamed from: a */
    public final long f36915a;

    /* renamed from: b */
    public final long f36916b;

    /* renamed from: c */
    public Spliterator f36917c;

    /* renamed from: d */
    public long f36918d;

    /* renamed from: e */
    public long f36919e;

    /* renamed from: a */
    public abstract Spliterator mo14610a(Spliterator spliterator, long j8, long j9, long j10, long j11);

    public AbstractC8800q3(Spliterator spliterator, long j8, long j9, long j10, long j11) {
        this.f36917c = spliterator;
        this.f36915a = j8;
        this.f36916b = j9;
        this.f36918d = j10;
        this.f36919e = j11;
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public final Spliterator m19807trySplit() {
        long j8 = this.f36919e;
        if (this.f36915a >= j8 || this.f36918d >= j8) {
            return null;
        }
        while (true) {
            Spliterator trySplit = this.f36917c.trySplit();
            if (trySplit == null) {
                return null;
            }
            long estimateSize = trySplit.estimateSize() + this.f36918d;
            long min = Math.min(estimateSize, this.f36916b);
            long j9 = this.f36915a;
            if (j9 >= min) {
                this.f36918d = min;
            } else {
                long j10 = this.f36916b;
                if (min >= j10) {
                    this.f36917c = trySplit;
                    this.f36919e = min;
                } else {
                    long j11 = this.f36918d;
                    if (j11 >= j9 && estimateSize <= j10) {
                        this.f36918d = min;
                        return trySplit;
                    }
                    this.f36918d = min;
                    return mo14610a(trySplit, j9, j10, j11, min);
                }
            }
        }
    }

    public final long estimateSize() {
        long j8 = this.f36919e;
        long j9 = this.f36915a;
        if (j9 < j8) {
            return j8 - Math.max(j9, this.f36918d);
        }
        return 0L;
    }

    public final int characteristics() {
        return this.f36917c.characteristics();
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ InterfaceC8518M m19806trySplit() {
        return (InterfaceC8518M) m19807trySplit();
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ InterfaceC8512G m19804trySplit() {
        return (InterfaceC8512G) m19807trySplit();
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ InterfaceC8515J m19805trySplit() {
        return (InterfaceC8515J) m19807trySplit();
    }

    public /* bridge */ /* synthetic */ InterfaceC8509D trySplit() {
        return (InterfaceC8509D) m19807trySplit();
    }
}
