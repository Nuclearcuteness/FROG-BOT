package p304j$.util.stream;

import java.util.Iterator;
import java.util.stream.BaseStream;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;
import p304j$.util.C8519N;
import p304j$.util.Spliterator;
import p304j$.util.stream.IntStream;

/* renamed from: j$.util.stream.e */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8736e implements InterfaceC8746g, AutoCloseable {

    /* renamed from: a */
    public final /* synthetic */ BaseStream f36833a;

    public /* synthetic */ C8736e(BaseStream baseStream) {
        this.f36833a = baseStream;
    }

    /* renamed from: j */
    public static /* synthetic */ InterfaceC8746g m14579j(BaseStream baseStream) {
        if (baseStream == null) {
            return null;
        }
        return baseStream instanceof C8741f ? ((C8741f) baseStream).f36838a : baseStream instanceof DoubleStream ? C8841z.m14675j((DoubleStream) baseStream) : baseStream instanceof IntStream ? IntStream.VivifiedWrapper.convert((java.util.stream.IntStream) baseStream) : baseStream instanceof LongStream ? C8752h0.m14599j((LongStream) baseStream) : baseStream instanceof Stream ? C8678S2.m14534j((Stream) baseStream) : new C8736e(baseStream);
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        this.f36833a.close();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        BaseStream baseStream = this.f36833a;
        if (obj instanceof C8736e) {
            obj = ((C8736e) obj).f36833a;
        }
        return baseStream.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f36833a.hashCode();
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ boolean isParallel() {
        return this.f36833a.isParallel();
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ Iterator iterator() {
        return this.f36833a.iterator();
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ InterfaceC8746g onClose(Runnable runnable) {
        return m14579j(this.f36833a.onClose(runnable));
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ InterfaceC8746g parallel() {
        return m14579j(this.f36833a.parallel());
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ InterfaceC8746g sequential() {
        return m14579j(this.f36833a.sequential());
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ Spliterator spliterator() {
        return C8519N.m14409a(this.f36833a.spliterator());
    }

    @Override // p304j$.util.stream.InterfaceC8746g
    public final /* synthetic */ InterfaceC8746g unordered() {
        return m14579j(this.f36833a.unordered());
    }
}
