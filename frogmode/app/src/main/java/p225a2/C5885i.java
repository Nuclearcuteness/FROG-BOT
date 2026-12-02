package p225a2;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;
import p055G2.C1240y;
import p091K4.CallableC2065F1;
import p129P.AbstractC3489c;
import p172U1.C4665P;
import p199X1.InterfaceC5621d;
import p244c1.AbstractC6456k;
import p292h6.InterfaceC7622h;
import p339m6.C10169I;
import p339m6.InterfaceExecutorServiceC10168H;
import p339m6.InterfaceFutureC10167G;
import p403u3.C11272S;

/* renamed from: a2.i */
/* loaded from: classes3.dex */
public final class C5885i implements InterfaceC5621d {

    /* renamed from: q */
    public static final InterfaceC7622h f23158q = AbstractC6456k.m11134q(new C1240y(1));

    /* renamed from: m */
    public final InterfaceExecutorServiceC10168H f23159m;

    /* renamed from: n */
    public final C11272S f23160n;

    /* renamed from: o */
    public final BitmapFactory.Options f23161o;

    /* renamed from: p */
    public final int f23162p;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C5885i(Context context) {
        this(r0, new C11272S(context, 22), null, -1);
        InterfaceExecutorServiceC10168H interfaceExecutorServiceC10168H = (InterfaceExecutorServiceC10168H) f23158q.get();
        AbstractC3489c.m6427G(interfaceExecutorServiceC10168H);
    }

    /* renamed from: a */
    public final InterfaceFutureC10167G m9746a(Uri uri) {
        return ((C10169I) this.f23159m).m16271b(new CallableC2065F1(this, uri, 4));
    }

    @Override // p199X1.InterfaceC5621d
    /* renamed from: r */
    public final InterfaceFutureC10167G mo1248r(byte[] bArr) {
        return ((C10169I) this.f23159m).m16271b(new CallableC2065F1(this, bArr, 3));
    }

    @Override // p199X1.InterfaceC5621d
    /* renamed from: z */
    public final InterfaceFutureC10167G mo1253z(C4665P c4665p) {
        byte[] bArr = c4665p.f18219k;
        if (bArr != null) {
            return mo1248r(bArr);
        }
        Uri uri = c4665p.f18221m;
        if (uri != null) {
            return m9746a(uri);
        }
        return null;
    }

    public C5885i(InterfaceExecutorServiceC10168H interfaceExecutorServiceC10168H, C11272S c11272s, BitmapFactory.Options options, int i8) {
        this.f23159m = interfaceExecutorServiceC10168H;
        this.f23160n = c11272s;
        this.f23161o = options;
        this.f23162p = i8;
    }
}
