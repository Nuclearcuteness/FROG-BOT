package p270f2;

import android.os.Bundle;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import p021C3.RunnableC0450b;
import p129P.AbstractC3489c;
import p172U1.C4662M;
import p172U1.C4682d0;
import p172U1.InterfaceC4680c0;
import p199X1.AbstractC5622e;
import p199X1.InterfaceC5627j;
import p199X1.InterfaceC5634q;
import p279g2.C7451n0;
import p288h2.C7540a;
import p288h2.InterfaceC7542c;
import p339m6.C10162B;
import p339m6.EnumC10198w;
import p339m6.InterfaceFutureC10167G;
import p396t3.C11046V;
import p396t3.C11110s;
import p396t3.C11112s1;
import p396t3.C11114t0;
import p396t3.C11118u1;
import p396t3.C11122w;
import p396t3.InterfaceC11072f0;
import p396t3.InterfaceC11111s0;

/* renamed from: f2.T */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7107T implements InterfaceC5634q, InterfaceC11072f0, InterfaceC5627j {

    /* renamed from: m */
    public final /* synthetic */ int f28578m;

    /* renamed from: n */
    public final /* synthetic */ int f28579n;

    /* renamed from: o */
    public final /* synthetic */ Object f28580o;

    public /* synthetic */ C7107T(int i8, C11112s1 c11112s1, Bundle bundle) {
        this.f28578m = 4;
        this.f28579n = i8;
        this.f28580o = c11112s1;
    }

    @Override // p199X1.InterfaceC5627j
    public void accept(Object obj) {
        C11110s c11110s;
        C11110s c11110s2;
        C11114t0 c11114t0 = (C11114t0) this.f28580o;
        int i8 = this.f28579n;
        try {
            try {
                c11110s2 = (C11110s) ((InterfaceFutureC10167G) obj).get();
                AbstractC3489c.m6424D(c11110s2, "LibraryResult must not be null");
            } catch (InterruptedException e3) {
                e = e3;
                AbstractC5622e.m9365l("MediaSessionStub", "Library operation failed", e);
                String str = C11110s.f47285g;
                C11118u1 c11118u1 = new C11118u1("no error message provided", -1, Bundle.EMPTY);
                c11110s = new C11110s(c11118u1.f47323a, SystemClock.elapsedRealtime(), null, c11118u1, null, 4);
                c11110s2 = c11110s;
                InterfaceC11111s0 interfaceC11111s0 = c11114t0.f47312e;
                AbstractC3489c.m6427G(interfaceC11111s0);
                interfaceC11111s0.mo15108b(i8, c11110s2);
            } catch (CancellationException e8) {
                AbstractC5622e.m9365l("MediaSessionStub", "Library operation cancelled", e8);
                String str2 = C11110s.f47285g;
                C11118u1 c11118u12 = new C11118u1("no error message provided", 1, Bundle.EMPTY);
                c11110s = new C11110s(c11118u12.f47323a, SystemClock.elapsedRealtime(), null, c11118u12, null, 4);
                c11110s2 = c11110s;
                InterfaceC11111s0 interfaceC11111s02 = c11114t0.f47312e;
                AbstractC3489c.m6427G(interfaceC11111s02);
                interfaceC11111s02.mo15108b(i8, c11110s2);
            } catch (ExecutionException e9) {
                e = e9;
                AbstractC5622e.m9365l("MediaSessionStub", "Library operation failed", e);
                String str3 = C11110s.f47285g;
                C11118u1 c11118u13 = new C11118u1("no error message provided", -1, Bundle.EMPTY);
                c11110s = new C11110s(c11118u13.f47323a, SystemClock.elapsedRealtime(), null, c11118u13, null, 4);
                c11110s2 = c11110s;
                InterfaceC11111s0 interfaceC11111s022 = c11114t0.f47312e;
                AbstractC3489c.m6427G(interfaceC11111s022);
                interfaceC11111s022.mo15108b(i8, c11110s2);
            }
            InterfaceC11111s0 interfaceC11111s0222 = c11114t0.f47312e;
            AbstractC3489c.m6427G(interfaceC11111s0222);
            interfaceC11111s0222.mo15108b(i8, c11110s2);
        } catch (RemoteException e10) {
            AbstractC5622e.m9365l("MediaSessionStub", "Failed to send result to browser " + c11114t0, e10);
        }
    }

    @Override // p199X1.InterfaceC5634q
    /* renamed from: c */
    public void mo87c(Object obj) {
        switch (this.f28578m) {
            case 1:
                ((InterfaceC4680c0) obj).mo6226z(((C7451n0) this.f28580o).f30683a, this.f28579n);
                break;
            case 2:
                ((InterfaceC4680c0) obj).mo6222u(this.f28579n, (C4662M) this.f28580o);
                break;
            default:
                InterfaceC7542c interfaceC7542c = (InterfaceC7542c) obj;
                interfaceC7542c.getClass();
                interfaceC7542c.mo6055s((C4682d0) this.f28580o, this.f28579n);
                break;
        }
    }

    @Override // p396t3.InterfaceC11072f0
    /* renamed from: j */
    public void mo259j(C11046V c11046v) {
        if (c11046v.mo18156v()) {
            C11122w c11122w = c11046v.f46945a;
            c11122w.getClass();
            AbstractC3489c.m6426F(Looper.myLooper() == c11122w.f47355q.getLooper());
            C10162B mo16766M = c11122w.f47354p.mo16766M((C11112s1) this.f28580o);
            mo16766M.mo11832c(new RunnableC0450b(c11046v, mo16766M, this.f28579n, 5), EnumC10198w.f43564m);
        }
    }

    public /* synthetic */ C7107T(C7540a c7540a, int i8, C4682d0 c4682d0, C4682d0 c4682d02) {
        this.f28578m = 3;
        this.f28579n = i8;
        this.f28580o = c4682d0;
    }

    public /* synthetic */ C7107T(Object obj, int i8, int i9) {
        this.f28578m = i9;
        this.f28580o = obj;
        this.f28579n = i8;
    }
}
