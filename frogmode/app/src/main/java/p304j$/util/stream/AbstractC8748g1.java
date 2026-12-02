package p304j$.util.stream;

import java.util.ArrayDeque;
import java.util.Comparator;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.InterfaceC8509D;
import p304j$.util.InterfaceC8512G;
import p304j$.util.InterfaceC8515J;
import p304j$.util.InterfaceC8518M;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.g1 */
/* loaded from: classes2.dex */
public abstract class AbstractC8748g1 implements Spliterator {

    /* renamed from: a */
    public InterfaceC8602D0 f36842a;

    /* renamed from: b */
    public int f36843b;

    /* renamed from: c */
    public Spliterator f36844c;

    /* renamed from: d */
    public Spliterator f36845d;

    /* renamed from: e */
    public ArrayDeque f36846e;

    @Override // p304j$.util.Spliterator
    public final int characteristics() {
        return 64;
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return AbstractC8385a.m14054o(this);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i8) {
        return AbstractC8385a.m14056q(this, i8);
    }

    @Override // p304j$.util.Spliterator
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }

    public AbstractC8748g1(InterfaceC8602D0 interfaceC8602D0) {
        this.f36842a = interfaceC8602D0;
    }

    /* renamed from: b */
    public final ArrayDeque m14597b() {
        ArrayDeque arrayDeque = new ArrayDeque(8);
        int mo14493r = this.f36842a.mo14493r();
        while (true) {
            mo14493r--;
            if (mo14493r < this.f36843b) {
                return arrayDeque;
            }
            arrayDeque.addFirst(this.f36842a.mo14483b(mo14493r));
        }
    }

    /* renamed from: a */
    public static InterfaceC8602D0 m14596a(ArrayDeque arrayDeque) {
        while (true) {
            InterfaceC8602D0 interfaceC8602D0 = (InterfaceC8602D0) arrayDeque.pollFirst();
            if (interfaceC8602D0 == null) {
                return null;
            }
            if (interfaceC8602D0.mo14493r() != 0) {
                for (int mo14493r = interfaceC8602D0.mo14493r() - 1; mo14493r >= 0; mo14493r--) {
                    arrayDeque.addFirst(interfaceC8602D0.mo14483b(mo14493r));
                }
            } else if (interfaceC8602D0.count() > 0) {
                return interfaceC8602D0;
            }
        }
    }

    /* renamed from: c */
    public final boolean m14598c() {
        if (this.f36842a == null) {
            return false;
        }
        if (this.f36845d != null) {
            return true;
        }
        Spliterator spliterator = this.f36844c;
        if (spliterator == null) {
            ArrayDeque m14597b = m14597b();
            this.f36846e = m14597b;
            InterfaceC8602D0 m14596a = m14596a(m14597b);
            if (m14596a != null) {
                this.f36845d = m14596a.spliterator();
                return true;
            }
            this.f36842a = null;
            return false;
        }
        this.f36845d = spliterator;
        return true;
    }

    @Override // p304j$.util.Spliterator
    public final Spliterator trySplit() {
        InterfaceC8602D0 interfaceC8602D0 = this.f36842a;
        if (interfaceC8602D0 == null || this.f36845d != null) {
            return null;
        }
        Spliterator spliterator = this.f36844c;
        if (spliterator != null) {
            return spliterator.trySplit();
        }
        if (this.f36843b < interfaceC8602D0.mo14493r() - 1) {
            InterfaceC8602D0 interfaceC8602D02 = this.f36842a;
            int i8 = this.f36843b;
            this.f36843b = i8 + 1;
            return interfaceC8602D02.mo14483b(i8).spliterator();
        }
        InterfaceC8602D0 mo14483b = this.f36842a.mo14483b(this.f36843b);
        this.f36842a = mo14483b;
        if (mo14483b.mo14493r() == 0) {
            Spliterator spliterator2 = this.f36842a.spliterator();
            this.f36844c = spliterator2;
            return spliterator2.trySplit();
        }
        InterfaceC8602D0 interfaceC8602D03 = this.f36842a;
        this.f36843b = 1;
        return interfaceC8602D03.mo14483b(0).spliterator();
    }

    @Override // p304j$.util.Spliterator
    public final long estimateSize() {
        long j8 = 0;
        if (this.f36842a == null) {
            return 0L;
        }
        Spliterator spliterator = this.f36844c;
        if (spliterator != null) {
            return spliterator.estimateSize();
        }
        for (int i8 = this.f36843b; i8 < this.f36842a.mo14493r(); i8++) {
            j8 += this.f36842a.mo14483b(i8).count();
        }
        return j8;
    }

    @Override // p304j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC8518M trySplit() {
        return (InterfaceC8518M) trySplit();
    }

    @Override // p304j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC8512G trySplit() {
        return (InterfaceC8512G) trySplit();
    }

    @Override // p304j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC8515J trySplit() {
        return (InterfaceC8515J) trySplit();
    }

    @Override // p304j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC8509D trySplit() {
        return (InterfaceC8509D) trySplit();
    }
}
