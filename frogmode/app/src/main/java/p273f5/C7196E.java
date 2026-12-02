package p273f5;

import java.util.List;
import p041E6.C0900B;
import p091K4.C2254S9;
import p109M4.C3057n0;
import p186V6.InterfaceC5040a;
import p188W.C5136g0;
import p195W6.AbstractC5444k;
import p247c4.C6491A;
import p322k7.C9528m0;
import p446z4.C12460x;

/* renamed from: f5.E */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7196E implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f28983m;

    /* renamed from: n */
    public final /* synthetic */ C5136g0 f28984n;

    /* renamed from: o */
    public final /* synthetic */ C5136g0 f28985o;

    /* renamed from: p */
    public final /* synthetic */ C5136g0 f28986p;

    public /* synthetic */ C7196E(C5136g0 c5136g0, C5136g0 c5136g02, C5136g0 c5136g03, int i8) {
        this.f28983m = i8;
        this.f28984n = c5136g0;
        this.f28985o = c5136g02;
        this.f28986p = c5136g03;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f28983m) {
            case 0:
                this.f28984n.setValue(null);
                this.f28985o.setValue("");
                this.f28986p.setValue(null);
                return C0900B.f3255a;
            case 1:
                List list = AbstractC7277l1.f29576a;
                if (!((Boolean) this.f28984n.getValue()).booleanValue()) {
                    this.f28985o.setValue(Boolean.FALSE);
                    this.f28986p.setValue(null);
                }
                return C0900B.f3255a;
            default:
                C5136g0 c5136g0 = this.f28984n;
                C5136g0 c5136g02 = this.f28985o;
                C5136g0 c5136g03 = this.f28986p;
                C2254S9 c2254s9 = C12460x.f52497e;
                if (c2254s9 == null) {
                    AbstractC5444k.m9032l("client");
                    throw null;
                }
                c2254s9.f8185d = null;
                C6491A c6491a = C12460x.f52496d;
                if (c6491a == null) {
                    AbstractC5444k.m9032l("credentialStore");
                    throw null;
                }
                c6491a.m11295g();
                C12460x.f52498f = null;
                C12460x.f52501i.m15772i(null);
                C9528m0 c9528m0 = C12460x.f52499g;
                Boolean bool = Boolean.FALSE;
                c9528m0.getClass();
                c9528m0.m15773k(null, bool);
                C3057n0.f11008a.m5415e("OpenSubtitles account disconnected");
                List list2 = AbstractC7277l1.f29576a;
                c5136g0.setValue("OpenSubtitles disconnected");
                c5136g02.setValue(null);
                c5136g03.setValue(bool);
                return C0900B.f3255a;
        }
    }
}
