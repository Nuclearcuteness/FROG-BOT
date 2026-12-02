package p304j$.util.stream;

/* renamed from: j$.util.stream.F3 */
/* loaded from: classes2.dex */
public final class C8615F3 extends AbstractC8734d2 implements InterfaceC8679S3 {

    /* renamed from: b */
    public long f36621b;

    /* renamed from: c */
    public boolean f36622c;

    /* renamed from: d */
    public final /* synthetic */ boolean f36623d;

    /* renamed from: e */
    public final /* synthetic */ C8620G3 f36624e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8615F3(C8620G3 c8620g3, InterfaceC8754h2 interfaceC8754h2, boolean z8) {
        super(interfaceC8754h2);
        this.f36624e = c8620g3;
        this.f36623d = z8;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z8;
        boolean z9;
        if (!this.f36622c) {
            boolean test = this.f36624e.f36634m.test(obj);
            this.f36622c = !test;
            if (test) {
                z8 = false;
                z9 = this.f36623d;
                if (z9 && !z8) {
                    this.f36621b++;
                }
                if (!z9 || z8) {
                    this.f36831a.accept((InterfaceC8754h2) obj);
                }
                return;
            }
        }
        z8 = true;
        z9 = this.f36623d;
        if (z9) {
            this.f36621b++;
        }
        if (z9) {
        }
        this.f36831a.accept((InterfaceC8754h2) obj);
    }

    @Override // p304j$.util.stream.InterfaceC8679S3
    /* renamed from: g */
    public final long mo14495g() {
        return this.f36621b;
    }
}
