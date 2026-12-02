package p304j$.util.stream;

/* renamed from: j$.util.stream.F0 */
/* loaded from: classes2.dex */
public abstract class AbstractC8612F0 implements InterfaceC8602D0 {

    /* renamed from: a */
    public final InterfaceC8602D0 f36613a;

    /* renamed from: b */
    public final InterfaceC8602D0 f36614b;

    /* renamed from: c */
    public final long f36615c;

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: r */
    public final int mo14493r() {
        return 2;
    }

    public AbstractC8612F0(InterfaceC8602D0 interfaceC8602D0, InterfaceC8602D0 interfaceC8602D02) {
        this.f36613a = interfaceC8602D0;
        this.f36614b = interfaceC8602D02;
        this.f36615c = interfaceC8602D02.count() + interfaceC8602D0.count();
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: b */
    public final InterfaceC8602D0 mo14483b(int i8) {
        if (i8 == 0) {
            return this.f36613a;
        }
        if (i8 == 1) {
            return this.f36614b;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    public final long count() {
        return this.f36615c;
    }

    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: b */
    public /* bridge */ /* synthetic */ InterfaceC8597C0 mo14483b(int i8) {
        return (InterfaceC8597C0) mo14483b(i8);
    }
}
