package p396t3;

import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.List;
import p339m6.InterfaceC10195t;
import p339m6.InterfaceFutureC10167G;

/* renamed from: t3.p0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C11102p0 implements InterfaceC10195t {

    /* renamed from: m */
    public final /* synthetic */ int f47267m;

    /* renamed from: n */
    public final /* synthetic */ long f47268n;

    public /* synthetic */ C11102p0(int i8, long j8) {
        this.f47267m = i8;
        this.f47268n = j8;
    }

    @Override // p339m6.InterfaceC10195t, p438y5.InterfaceC12268e
    public final InterfaceFutureC10167G apply(Object obj) {
        return AbstractC6577C.m11693F(new C11117u0((List) obj, this.f47267m, this.f47268n));
    }
}
