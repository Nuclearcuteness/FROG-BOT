package p304j$.util.stream;

import java.util.concurrent.CountedCompleter;

/* renamed from: j$.util.stream.r1 */
/* loaded from: classes2.dex */
public class C8803r1 extends CountedCompleter {

    /* renamed from: a */
    public final InterfaceC8602D0 f36923a;

    /* renamed from: b */
    public final int f36924b;

    /* renamed from: c */
    public final /* synthetic */ int f36925c;

    /* renamed from: d */
    public final Object f36926d;

    public C8803r1(InterfaceC8602D0 interfaceC8602D0, Object obj, int i8) {
        this.f36925c = i8;
        this.f36923a = interfaceC8602D0;
        this.f36924b = 0;
        this.f36926d = obj;
    }

    public C8803r1(C8803r1 c8803r1, InterfaceC8602D0 interfaceC8602D0, int i8, byte b8) {
        super(c8803r1);
        this.f36923a = interfaceC8602D0;
        this.f36924b = i8;
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void compute() {
        C8803r1 c8803r1 = this;
        while (c8803r1.f36923a.mo14493r() != 0) {
            c8803r1.setPendingCount(c8803r1.f36923a.mo14493r() - 1);
            int i8 = 0;
            int i9 = 0;
            while (i8 < c8803r1.f36923a.mo14493r() - 1) {
                C8803r1 m14614a = c8803r1.m14614a(i8, c8803r1.f36924b + i9);
                i9 = (int) (m14614a.f36923a.count() + i9);
                m14614a.fork();
                i8++;
            }
            c8803r1 = c8803r1.m14614a(i8, c8803r1.f36924b + i9);
        }
        switch (c8803r1.f36925c) {
            case 0:
                ((InterfaceC8597C0) c8803r1.f36923a).mo14485d(c8803r1.f36926d, c8803r1.f36924b);
                break;
            default:
                c8803r1.f36923a.mo14491j((Object[]) c8803r1.f36926d, c8803r1.f36924b);
                break;
        }
        c8803r1.propagateCompletion();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C8803r1(C8803r1 c8803r1, InterfaceC8602D0 interfaceC8602D0, int i8) {
        this(c8803r1, interfaceC8602D0, i8, (byte) 0);
        this.f36925c = 1;
        this.f36926d = (Object[]) c8803r1.f36926d;
    }

    /* renamed from: a */
    public final C8803r1 m14614a(int i8, int i9) {
        switch (this.f36925c) {
            case 0:
                return new C8803r1(this, ((InterfaceC8597C0) this.f36923a).mo14483b(i8), i9);
            default:
                return new C8803r1(this, this.f36923a.mo14483b(i8), i9);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C8803r1(C8803r1 c8803r1, InterfaceC8597C0 interfaceC8597C0, int i8) {
        this(c8803r1, interfaceC8597C0, i8, (byte) 0);
        this.f36925c = 0;
        this.f36926d = c8803r1.f36926d;
    }
}
