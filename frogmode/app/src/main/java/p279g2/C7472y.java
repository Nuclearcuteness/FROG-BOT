package p279g2;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import p003A2.C0047P;
import p129P.AbstractC3489c;
import p172U1.BinderC4685f;
import p172U1.C4662M;
import p172U1.C4682d0;
import p172U1.InterfaceC4680c0;
import p199X1.AbstractC5622e;
import p199X1.InterfaceC5627j;
import p199X1.InterfaceC5634q;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;
import p339m6.EnumC10198w;
import p339m6.InterfaceFutureC10167G;
import p339m6.RunnableC10201z;
import p373q5.C10712i;
import p396t3.AbstractC11107r;
import p396t3.BinderC11075g0;
import p396t3.BinderC11082i1;
import p396t3.C11008B0;
import p396t3.C11028L0;
import p396t3.C11046V;
import p396t3.C11114t0;
import p396t3.C11124w1;
import p396t3.C11130y1;
import p396t3.InterfaceC11026K0;
import p396t3.InterfaceC11037Q;
import p396t3.InterfaceC11095n;
import p403u3.C11262H;
import p429x5.C11897g;
import p447z5.InterfaceC12464b;

/* renamed from: g2.y */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7472y implements InterfaceC5634q, InterfaceC11037Q, InterfaceC11026K0, InterfaceC5627j, InterfaceC12464b {

    /* renamed from: m */
    public final /* synthetic */ int f30777m;

    /* renamed from: n */
    public final /* synthetic */ int f30778n;

    /* renamed from: o */
    public final /* synthetic */ Object f30779o;

    /* renamed from: p */
    public final /* synthetic */ Object f30780p;

    public /* synthetic */ C7472y(int i8, C4682d0 c4682d0, C4682d0 c4682d02) {
        this.f30777m = 0;
        this.f30778n = i8;
        this.f30779o = c4682d0;
        this.f30780p = c4682d02;
    }

    @Override // p396t3.InterfaceC11026K0
    /* renamed from: a */
    public void mo88a(C11114t0 c11114t0) {
        C11028L0 c11028l0 = (C11028L0) this.f30779o;
        c11028l0.getClass();
        C11262H c11262h = (C11262H) this.f30780p;
        if (TextUtils.isEmpty(c11262h.f47889m)) {
            AbstractC5622e.m9364k("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        InterfaceFutureC10167G m18004m = c11028l0.f46873h.m18004m(c11114t0, AbstractC8318Q.m13924t(AbstractC11107r.m18349i(c11262h)));
        C0047P c0047p = new C0047P(c11028l0, c11114t0, this.f30778n);
        m18004m.mo11832c(new RunnableC10201z(m18004m, 0, c0047p), EnumC10198w.f43564m);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    @Override // p199X1.InterfaceC5627j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void accept(Object obj) {
        C11124w1 c11124w1;
        try {
            c11124w1 = (C11124w1) ((InterfaceFutureC10167G) obj).get();
            AbstractC3489c.m6424D(c11124w1, "SessionResult must not be null");
        } catch (InterruptedException e3) {
            e = e3;
            AbstractC5622e.m9365l("MediaSessionStub", "Session operation failed", e);
            c11124w1 = new C11124w1(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        } catch (CancellationException e8) {
            AbstractC5622e.m9365l("MediaSessionStub", "Session operation cancelled", e8);
            c11124w1 = new C11124w1(1);
        } catch (ExecutionException e9) {
            e = e9;
            AbstractC5622e.m9365l("MediaSessionStub", "Session operation failed", e);
            c11124w1 = new C11124w1(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        }
        BinderC11082i1.m18225T1((C11008B0) this.f30779o, (C11114t0) this.f30780p, this.f30778n, c11124w1);
    }

    @Override // p447z5.InterfaceC12464b
    /* renamed from: b */
    public Object mo89b() {
        ((C11897g) this.f30779o).f50291d.m19069a((C10712i) this.f30780p, this.f30778n + 1, false);
        return null;
    }

    @Override // p199X1.InterfaceC5634q
    /* renamed from: c */
    public void mo87c(Object obj) {
        InterfaceC4680c0 interfaceC4680c0 = (InterfaceC4680c0) obj;
        int i8 = this.f30778n;
        interfaceC4680c0.mo6221t(i8);
        interfaceC4680c0.mo6191C(i8, (C4682d0) this.f30779o, (C4682d0) this.f30780p);
    }

    @Override // p396t3.InterfaceC11037Q
    /* renamed from: g */
    public void mo320g(InterfaceC11095n interfaceC11095n, int i8) {
        int i9 = this.f30778n;
        Object obj = this.f30780p;
        Object obj2 = this.f30779o;
        switch (this.f30777m) {
            case 1:
                C11046V c11046v = (C11046V) obj2;
                C11130y1 c11130y1 = c11046v.f46957m;
                c11130y1.getClass();
                int mo17987f = c11130y1.f47383a.mo17987f();
                C4662M c4662m = (C4662M) obj;
                BinderC11075g0 binderC11075g0 = c11046v.f46947c;
                if (mo17987f < 2) {
                    interfaceC11095n.mo18228B1(binderC11075g0, i8, i9 + 1, c4662m.m7715c(true));
                    interfaceC11095n.mo18257b0(binderC11075g0, i8, i9);
                    break;
                } else {
                    interfaceC11095n.mo18260d0(binderC11075g0, i8, i9, c4662m.m7715c(true));
                    break;
                }
            default:
                C11046V c11046v2 = (C11046V) obj2;
                c11046v2.getClass();
                C8316O c8316o = AbstractC8318Q.f35904n;
                AbstractC8367u.m13979g(4, "initialCapacity");
                Object[] objArr = new Object[4];
                int i10 = 0;
                int i11 = 0;
                while (true) {
                    List list = (List) obj;
                    if (i10 >= list.size()) {
                        interfaceC11095n.mo18276v(c11046v2.f46947c, i8, i9, new BinderC4685f(AbstractC8318Q.m13920n(i11, objArr)));
                        break;
                    } else {
                        Bundle m7715c = ((C4662M) list.get(i10)).m7715c(true);
                        int i12 = i11 + 1;
                        int m13903g = AbstractC8312K.m13903g(objArr.length, i12);
                        if (m13903g > objArr.length) {
                            objArr = Arrays.copyOf(objArr, m13903g);
                        }
                        objArr[i11] = m7715c;
                        i10++;
                        i11 = i12;
                    }
                }
        }
    }

    public /* synthetic */ C7472y(Object obj, int i8, Object obj2, int i9) {
        this.f30777m = i9;
        this.f30779o = obj;
        this.f30778n = i8;
        this.f30780p = obj2;
    }

    public /* synthetic */ C7472y(Object obj, Object obj2, int i8, int i9) {
        this.f30777m = i9;
        this.f30779o = obj;
        this.f30780p = obj2;
        this.f30778n = i8;
    }
}
