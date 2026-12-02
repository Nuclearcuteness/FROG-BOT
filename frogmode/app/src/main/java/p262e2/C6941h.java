package p262e2;

/* renamed from: e2.h */
/* loaded from: classes3.dex */
public final class C6941h extends Thread {

    /* renamed from: m */
    public final /* synthetic */ AbstractC6942i f27793m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6941h(AbstractC6942i abstractC6942i) {
        super("ExoPlayer:SimpleDecoder");
        this.f27793m = abstractC6942i;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        do {
            try {
            } catch (InterruptedException e3) {
                throw new IllegalStateException(e3);
            }
        } while (this.f27793m.m12240k());
    }
}
