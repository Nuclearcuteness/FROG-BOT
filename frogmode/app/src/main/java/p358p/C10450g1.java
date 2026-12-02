package p358p;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.net.Uri;
import android.os.Looper;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import p033D6.InterfaceC0639a;
import p101L5.C2967i;
import p134P5.C3540c;
import p172U1.AbstractC4668T;
import p172U1.C4656H;
import p172U1.C4662M;
import p199X1.C5612B;
import p225a2.C5885i;
import p244c1.AbstractC6453h;
import p288h2.C7541b;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;
import p335m2.C10127h;
import p381r5.C10796f;
import p395t2.C10994q;
import p397t5.C11136c;
import p397t5.InterfaceC11135b;
import p411v3.C11490a;
import p411v3.C11522q;
import p411v3.C11534z;
import p411v3.InterfaceC11492b;
import p411v3.InterfaceC11494c;
import p411v3.InterfaceC11496d;
import p429x5.C11893c;
import p429x5.C11897g;
import p438y5.InterfaceC12266c;
import p438y5.InterfaceC12267d;
import p447z5.InterfaceC12465c;

/* renamed from: p.g1 */
/* loaded from: classes3.dex */
public final class C10450g1 implements InterfaceC11492b, InterfaceC11135b {

    /* renamed from: m */
    public Object f44468m;

    /* renamed from: n */
    public Object f44469n;

    /* renamed from: o */
    public Object f44470o;

    /* renamed from: p */
    public Object f44471p;

    /* renamed from: q */
    public Object f44472q;

    /* renamed from: r */
    public Object f44473r;

    /* renamed from: s */
    public Object f44474s;

    public C10450g1(Uri uri, String str) {
        this.f44468m = str;
        this.f44469n = uri;
    }

    /* renamed from: a */
    public C10994q m16748a() {
        String str = (String) this.f44470o;
        List list = (ArrayList) this.f44471p;
        if (list == null) {
            C8316O c8316o = AbstractC8318Q.f35904n;
            list = C8354n0.f35980q;
        }
        return new C10994q((String) this.f44468m, (Uri) this.f44469n, str, list, (byte[]) this.f44472q, (String) this.f44473r, (byte[]) this.f44474s, null, null);
    }

    /* renamed from: b */
    public void m16749b(String str) {
        this.f44473r = str;
    }

    /* renamed from: c */
    public void m16750c(byte[] bArr) {
        this.f44474s = bArr;
    }

    /* renamed from: d */
    public void m16751d(byte[] bArr) {
        this.f44472q = bArr;
    }

    /* renamed from: e */
    public void m16752e(String str) {
        this.f44470o = AbstractC4668T.m7742q(str);
    }

    /* renamed from: f */
    public void m16753f(ArrayList arrayList) {
        this.f44471p = arrayList;
    }

    @Override // p033D6.InterfaceC0639a
    public Object get() {
        return new C11897g((Context) ((C11136c) this.f44468m).f47413m, (C10796f) ((InterfaceC0639a) this.f44469n).get(), (InterfaceC12267d) ((InterfaceC0639a) this.f44470o).get(), (C11893c) ((C10127h) this.f44471p).get(), (Executor) ((InterfaceC0639a) this.f44472q).get(), (InterfaceC12465c) ((InterfaceC0639a) this.f44473r).get(), new C2967i(3), new C2967i(2), (InterfaceC12266c) ((InterfaceC0639a) this.f44474s).get());
    }

    @Override // p411v3.InterfaceC11492b
    /* renamed from: u */
    public InterfaceC11496d mo322u(C11534z c11534z, Looper looper, InterfaceC11494c interfaceC11494c, C11490a c11490a) {
        C4662M c4662m = c11534z.f49111a;
        Context context = (Context) this.f44468m;
        String m11101u = AbstractC6453h.m11101u(context, c4662m);
        if (m11101u != null && AbstractC4668T.m7739n(m11101u)) {
            C4656H c4656h = c4662m.f18121b;
            c4656h.getClass();
            if (c4656h.f18077h != -9223372036854775807L) {
                if (((C7541b) this.f44473r) == null) {
                    this.f44473r = new C7541b(context, (C5885i) this.f44471p);
                }
                return ((C7541b) this.f44473r).mo322u(c11534z, looper, interfaceC11494c, c11490a);
            }
        }
        if (((C3540c) this.f44474s) == null) {
            LogSessionId logSessionId = (LogSessionId) this.f44472q;
            this.f44474s = new C3540c((Context) this.f44468m, (C11522q) this.f44469n, (C5612B) this.f44470o, (Object) null, (Object) null, logSessionId);
        }
        return ((C3540c) this.f44474s).mo322u(c11534z, looper, interfaceC11494c, c11490a);
    }
}
