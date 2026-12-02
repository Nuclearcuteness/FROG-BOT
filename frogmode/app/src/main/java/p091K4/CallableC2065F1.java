package p091K4;

import android.graphics.BitmapFactory;
import android.net.Uri;
import java.util.concurrent.Callable;
import p005A4.C0163k;
import p041E6.C0913l;
import p174U3.AbstractC4759u;
import p176U5.AbstractC4802a;
import p181V1.AbstractC4881d;
import p186V6.InterfaceC5042c;
import p225a2.C5885i;
import p225a2.C5889m;
import p225a2.C5890n;

/* renamed from: K4.F1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class CallableC2065F1 implements Callable {

    /* renamed from: a */
    public final /* synthetic */ int f7505a;

    /* renamed from: b */
    public final /* synthetic */ Object f7506b;

    /* renamed from: c */
    public final /* synthetic */ Object f7507c;

    public /* synthetic */ CallableC2065F1(C5885i c5885i, Object obj, int i8) {
        this.f7505a = i8;
        this.f7507c = c5885i;
        this.f7506b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object m7903z;
        Object m7903z2;
        Object m7903z3;
        switch (this.f7505a) {
            case 0:
                try {
                    m7903z = ((C2377c) this.f7507c).mo350c(this.f7506b);
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                if (m7903z instanceof C0913l) {
                    return null;
                }
                return m7903z;
            case 1:
                try {
                    m7903z2 = ((InterfaceC5042c) this.f7507c).mo350c(this.f7506b);
                } catch (Throwable th2) {
                    m7903z2 = AbstractC4759u.m7903z(th2);
                }
                if (m7903z2 instanceof C0913l) {
                    return null;
                }
                return m7903z2;
            case 2:
                try {
                    m7903z3 = ((C0163k) this.f7507c).mo350c(this.f7506b);
                } catch (Throwable th3) {
                    m7903z3 = AbstractC4759u.m7903z(th3);
                }
                if (m7903z3 instanceof C0913l) {
                    return null;
                }
                return m7903z3;
            case 3:
                C5885i c5885i = (C5885i) this.f7507c;
                c5885i.getClass();
                byte[] bArr = (byte[]) this.f7506b;
                return AbstractC4802a.m7937h(bArr, bArr.length, c5885i.f23161o, c5885i.f23162p);
            default:
                Uri uri = (Uri) this.f7506b;
                C5885i c5885i2 = (C5885i) this.f7507c;
                C5890n mo254d = c5885i2.f23160n.mo254d();
                BitmapFactory.Options options = c5885i2.f23161o;
                int i8 = c5885i2.f23162p;
                try {
                    mo254d.mo346w(new C5889m(uri));
                    byte[] m8088V = AbstractC4881d.m8088V(mo254d);
                    return AbstractC4802a.m7937h(m8088V, m8088V.length, options, i8);
                } finally {
                    mo254d.close();
                }
        }
    }

    public /* synthetic */ CallableC2065F1(Object obj, InterfaceC5042c interfaceC5042c, Object obj2, int i8) {
        this.f7505a = i8;
        this.f7507c = interfaceC5042c;
        this.f7506b = obj2;
    }
}
