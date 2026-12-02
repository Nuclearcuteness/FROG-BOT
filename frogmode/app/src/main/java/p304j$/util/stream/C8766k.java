package p304j$.util.stream;

import p304j$.util.Spliterator;
import p304j$.util.function.C8572h;

/* renamed from: j$.util.stream.k */
/* loaded from: classes2.dex */
public final class C8766k extends AbstractC8734d2 {

    /* renamed from: b */
    public final /* synthetic */ int f36867b = 2;

    /* renamed from: c */
    public boolean f36868c;

    /* renamed from: d */
    public Object f36869d;

    public /* synthetic */ C8766k(InterfaceC8754h2 interfaceC8754h2) {
        super(interfaceC8754h2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8766k(C8610E3 c8610e3, InterfaceC8754h2 interfaceC8754h2) {
        super(interfaceC8754h2);
        this.f36869d = c8610e3;
        this.f36868c = true;
    }

    @Override // p304j$.util.stream.AbstractC8734d2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        switch (this.f36867b) {
            case 0:
                this.f36868c = false;
                this.f36869d = null;
                this.f36831a.mo14467m(-1L);
                break;
            case 1:
                this.f36831a.mo14467m(-1L);
                break;
            default:
                this.f36831a.mo14467m(-1L);
                break;
        }
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void m14499q(Object obj) {
        switch (this.f36867b) {
            case 0:
                InterfaceC8754h2 interfaceC8754h2 = this.f36831a;
                if (obj == null) {
                    if (this.f36868c) {
                        return;
                    }
                    this.f36868c = true;
                    this.f36869d = null;
                    interfaceC8754h2.m14499q((InterfaceC8754h2) null);
                    return;
                }
                Object obj2 = this.f36869d;
                if (obj2 == null || !obj.equals(obj2)) {
                    this.f36869d = obj;
                    interfaceC8754h2.m14499q((InterfaceC8754h2) obj);
                    return;
                }
                return;
            case 1:
                Stream stream = (Stream) ((C8572h) ((C8796q) this.f36869d).f36910n).apply((C8572h) obj);
                if (stream != null) {
                    try {
                        boolean z8 = this.f36868c;
                        InterfaceC8754h2 interfaceC8754h22 = this.f36831a;
                        if (!z8) {
                            ((Stream) stream.sequential()).forEach(interfaceC8754h22);
                        } else {
                            Spliterator spliterator = ((Stream) stream.sequential()).spliterator();
                            while (!interfaceC8754h22.mo14468o() && spliterator.tryAdvance(interfaceC8754h22)) {
                            }
                        }
                    } catch (Throwable th) {
                        try {
                            stream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                if (stream != null) {
                    stream.close();
                    return;
                }
                return;
            default:
                if (this.f36868c) {
                    boolean test = ((C8610E3) this.f36869d).f36610m.test(obj);
                    this.f36868c = test;
                    if (test) {
                        this.f36831a.m14499q((InterfaceC8754h2) obj);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // p304j$.util.stream.AbstractC8734d2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: o */
    public boolean mo14468o() {
        switch (this.f36867b) {
            case 1:
                this.f36868c = true;
                return this.f36831a.mo14468o();
            case 2:
                return !this.f36868c || this.f36831a.mo14468o();
            default:
                return super.mo14468o();
        }
    }

    @Override // p304j$.util.stream.AbstractC8734d2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: l */
    public void mo14466l() {
        switch (this.f36867b) {
            case 0:
                this.f36868c = false;
                this.f36869d = null;
                this.f36831a.mo14466l();
                break;
            default:
                super.mo14466l();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8766k(C8796q c8796q, InterfaceC8754h2 interfaceC8754h2) {
        super(interfaceC8754h2);
        this.f36869d = c8796q;
    }
}
