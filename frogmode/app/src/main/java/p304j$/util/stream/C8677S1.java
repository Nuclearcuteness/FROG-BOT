package p304j$.util.stream;

/* renamed from: j$.util.stream.S1 */
/* loaded from: classes2.dex */
public final class C8677S1 extends AbstractC8682T1 {
    @Override // p304j$.util.stream.AbstractC8658O1, java.util.function.Supplier
    public final Object get() {
        return Long.valueOf(this.f36716b);
    }

    @Override // p304j$.util.stream.InterfaceC8653N1
    /* renamed from: h */
    public final void mo14465h(InterfaceC8653N1 interfaceC8653N1) {
        this.f36716b += ((AbstractC8682T1) interfaceC8653N1).f36716b;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f36716b++;
    }
}
