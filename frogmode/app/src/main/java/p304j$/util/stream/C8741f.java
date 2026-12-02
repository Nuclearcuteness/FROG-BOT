package p304j$.util.stream;

import java.util.Iterator;
import java.util.Spliterator;
import java.util.stream.BaseStream;
import p304j$.util.Spliterator;
import p304j$.util.stream.IntStream;
import p304j$.util.stream.Stream;

/* renamed from: j$.util.stream.f */
/* loaded from: classes2.dex */
public final /* synthetic */ class C8741f implements BaseStream {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC8746g f36838a;

    public /* synthetic */ C8741f(InterfaceC8746g interfaceC8746g) {
        this.f36838a = interfaceC8746g;
    }

    /* renamed from: j */
    public static /* synthetic */ BaseStream m14580j(InterfaceC8746g interfaceC8746g) {
        if (interfaceC8746g == null) {
            return null;
        }
        return interfaceC8746g instanceof C8736e ? ((C8736e) interfaceC8746g).f36833a : interfaceC8746g instanceof InterfaceC8591B ? C8586A.m14463j((InterfaceC8591B) interfaceC8746g) : interfaceC8746g instanceof IntStream ? IntStream.Wrapper.convert((IntStream) interfaceC8746g) : interfaceC8746g instanceof InterfaceC8762j0 ? C8757i0.m14604j((InterfaceC8762j0) interfaceC8746g) : interfaceC8746g instanceof Stream ? Stream.Wrapper.convert((Stream) interfaceC8746g) : new C8741f(interfaceC8746g);
    }

    @Override // java.util.stream.BaseStream, java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        this.f36838a.close();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        InterfaceC8746g interfaceC8746g = this.f36838a;
        if (obj instanceof C8741f) {
            obj = ((C8741f) obj).f36838a;
        }
        return interfaceC8746g.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f36838a.hashCode();
    }

    @Override // java.util.stream.BaseStream
    public final /* synthetic */ boolean isParallel() {
        return this.f36838a.isParallel();
    }

    @Override // java.util.stream.BaseStream
    public final /* synthetic */ Iterator iterator() {
        return this.f36838a.iterator();
    }

    @Override // java.util.stream.BaseStream
    public final /* synthetic */ BaseStream onClose(Runnable runnable) {
        return m14580j(this.f36838a.onClose(runnable));
    }

    @Override // java.util.stream.BaseStream
    public final /* synthetic */ BaseStream parallel() {
        return m14580j(this.f36838a.parallel());
    }

    @Override // java.util.stream.BaseStream
    public final /* synthetic */ BaseStream sequential() {
        return m14580j(this.f36838a.sequential());
    }

    @Override // java.util.stream.BaseStream
    public final /* synthetic */ Spliterator spliterator() {
        return Spliterator.Wrapper.convert(this.f36838a.spliterator());
    }

    @Override // java.util.stream.BaseStream
    public final /* synthetic */ BaseStream unordered() {
        return m14580j(this.f36838a.unordered());
    }
}
