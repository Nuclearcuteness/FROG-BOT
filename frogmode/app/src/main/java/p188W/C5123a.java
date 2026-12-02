package p188W;

import android.os.Looper;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;

/* renamed from: W.a */
/* loaded from: classes.dex */
public final class C5123a extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: o */
    public static final C5123a f20655o = new C5123a(0, 0);

    /* renamed from: p */
    public static final C5123a f20656p = new C5123a(0, 1);

    /* renamed from: n */
    public final /* synthetic */ int f20657n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5123a(int i8, int i9) {
        super(i8);
        this.f20657n = i9;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f20657n) {
            case 0:
                return Looper.getMainLooper() != null ? C5079D.f20533m : C5074A0.f20515m;
            default:
                AbstractC5157r.m8547B("Unexpected call to default provider");
                throw null;
        }
    }
}
