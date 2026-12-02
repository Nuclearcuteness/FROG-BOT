package p109M4;

import android.content.Context;
import android.net.Uri;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p273f5.C7266i;
import p293h7.AbstractC7635F;
import p340m7.C10207e;

/* renamed from: M4.c */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3034c implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f10947m = 0;

    /* renamed from: n */
    public final /* synthetic */ C10207e f10948n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f10949o;

    /* renamed from: p */
    public final /* synthetic */ Context f10950p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5040a f10951q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f10952r;

    public /* synthetic */ C3034c(C10207e c10207e, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, Context context, InterfaceC5040a interfaceC5040a) {
        this.f10948n = c10207e;
        this.f10949o = interfaceC5122Z;
        this.f10952r = interfaceC5122Z2;
        this.f10950p = context;
        this.f10951q = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f10947m) {
            case 0:
                C3024U c3024u = (C3024U) obj;
                AbstractC5444k.m9028h(c3024u, "submission");
                InterfaceC5122Z interfaceC5122Z = this.f10949o;
                interfaceC5122Z.setValue(Boolean.TRUE);
                InterfaceC5122Z interfaceC5122Z2 = this.f10952r;
                interfaceC5122Z2.setValue(null);
                AbstractC7635F.m13243x(this.f10948n, null, null, new C3038e(this.f10950p, c3024u, this.f10951q, interfaceC5122Z2, interfaceC5122Z, null), 3);
                break;
            default:
                Uri uri = (Uri) obj;
                if (uri != null) {
                    Boolean bool = Boolean.TRUE;
                    InterfaceC5122Z interfaceC5122Z3 = this.f10949o;
                    interfaceC5122Z3.setValue(bool);
                    AbstractC7635F.m13243x(this.f10948n, null, null, new C7266i(this.f10950p, uri, this.f10951q, this.f10952r, interfaceC5122Z3, null), 3);
                }
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3034c(C10207e c10207e, InterfaceC5122Z interfaceC5122Z, Context context, InterfaceC5040a interfaceC5040a, InterfaceC5122Z interfaceC5122Z2) {
        this.f10948n = c10207e;
        this.f10949o = interfaceC5122Z;
        this.f10950p = context;
        this.f10951q = interfaceC5040a;
        this.f10952r = interfaceC5122Z2;
    }
}
