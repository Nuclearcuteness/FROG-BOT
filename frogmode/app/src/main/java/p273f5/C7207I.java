package p273f5;

import android.content.Context;
import android.net.Uri;
import java.util.List;
import p041E6.C0900B;
import p109M4.C3024U;
import p186V6.InterfaceC5042c;
import p188W.C5136g0;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: f5.I */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7207I implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f29018m = 1;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC7631D f29019n;

    /* renamed from: o */
    public final /* synthetic */ C5136g0 f29020o;

    /* renamed from: p */
    public final /* synthetic */ C5136g0 f29021p;

    /* renamed from: q */
    public final /* synthetic */ C5136g0 f29022q;

    /* renamed from: r */
    public final /* synthetic */ Context f29023r;

    /* renamed from: s */
    public final /* synthetic */ C5136g0 f29024s;

    public /* synthetic */ C7207I(InterfaceC7631D interfaceC7631D, C5136g0 c5136g0, C5136g0 c5136g02, C5136g0 c5136g03, Context context, C5136g0 c5136g04) {
        this.f29019n = interfaceC7631D;
        this.f29020o = c5136g0;
        this.f29021p = c5136g02;
        this.f29022q = c5136g03;
        this.f29023r = context;
        this.f29024s = c5136g04;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC7631D interfaceC7631D = this.f29019n;
        switch (this.f29018m) {
            case 0:
                Uri uri = (Uri) obj;
                if (uri != null) {
                    AbstractC7635F.m13243x(interfaceC7631D, null, null, new C7265h1(this.f29023r, uri, this.f29020o, this.f29021p, this.f29022q, this.f29024s, null), 3);
                    break;
                }
                break;
            default:
                C3024U c3024u = (C3024U) obj;
                AbstractC5444k.m9028h(c3024u, "submission");
                List list = AbstractC7277l1.f29576a;
                Boolean bool = Boolean.TRUE;
                C5136g0 c5136g0 = this.f29020o;
                c5136g0.setValue(bool);
                C5136g0 c5136g02 = this.f29021p;
                c5136g02.setValue(null);
                C5136g0 c5136g03 = this.f29022q;
                c5136g03.setValue("Preparing the full diagnostic report…");
                AbstractC7635F.m13243x(interfaceC7631D, null, null, new C7236X(this.f29023r, c3024u, c5136g02, c5136g03, this.f29024s, c5136g0, null), 3);
                break;
        }
        return c0900b;
    }

    public /* synthetic */ C7207I(InterfaceC7631D interfaceC7631D, Context context, C5136g0 c5136g0, C5136g0 c5136g02, C5136g0 c5136g03, C5136g0 c5136g04) {
        this.f29019n = interfaceC7631D;
        this.f29023r = context;
        this.f29020o = c5136g0;
        this.f29021p = c5136g02;
        this.f29022q = c5136g03;
        this.f29024s = c5136g04;
    }
}
