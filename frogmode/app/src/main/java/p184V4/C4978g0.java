package p184V4;

import p041E6.C0900B;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p342n0.C10257p;

/* renamed from: V4.g0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4978g0 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f20055m;

    /* renamed from: n */
    public final /* synthetic */ C10257p f20056n;

    public /* synthetic */ C4978g0(Object obj, C10257p c10257p, int i8) {
        this.f20055m = i8;
        this.f20056n = c10257p;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        Object m7903z;
        switch (this.f20055m) {
            case 0:
                try {
                    this.f20056n.m16366b();
                    m7903z = C0900B.f3255a;
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                break;
            case 1:
                try {
                    this.f20056n.m16366b();
                } catch (Throwable th2) {
                    AbstractC4759u.m7903z(th2);
                }
                break;
            case 2:
                this.f20056n.m16366b();
                break;
            case 3:
                this.f20056n.m16366b();
                break;
            case 4:
                this.f20056n.m16366b();
                break;
            default:
                try {
                    this.f20056n.m16366b();
                } catch (Throwable th3) {
                    AbstractC4759u.m7903z(th3);
                }
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C4978g0(C10257p c10257p, int i8) {
        this.f20055m = i8;
        this.f20056n = c10257p;
    }
}
