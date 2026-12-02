package p167T4;

import p041E6.C0900B;
import p041E6.InterfaceC0906e;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p273f5.AbstractC7277l1;
import p295i0.InterfaceC7738q;
import p329l5.AbstractC9778V1;
import p342n0.C10257p;
import p408v0.C11428g;

/* renamed from: T4.P */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4541P implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f17574m = 2;

    /* renamed from: n */
    public final /* synthetic */ String f17575n;

    /* renamed from: o */
    public final /* synthetic */ boolean f17576o;

    /* renamed from: p */
    public final /* synthetic */ boolean f17577p;

    /* renamed from: q */
    public final /* synthetic */ int f17578q;

    /* renamed from: r */
    public final /* synthetic */ int f17579r;

    /* renamed from: s */
    public final /* synthetic */ Object f17580s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC0906e f17581t;

    /* renamed from: u */
    public final /* synthetic */ Object f17582u;

    public /* synthetic */ C4541P(String str, C11428g c11428g, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, boolean z8, boolean z9, int i8, int i9) {
        this.f17575n = str;
        this.f17580s = c11428g;
        this.f17581t = interfaceC5040a;
        this.f17582u = interfaceC7738q;
        this.f17576o = z8;
        this.f17577p = z9;
        this.f17578q = i8;
        this.f17579r = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f17574m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f17578q | 1);
                boolean z8 = this.f17577p;
                AbstractC4554b0.m7599e(this.f17575n, this.f17576o, (InterfaceC5042c) this.f17581t, (InterfaceC7738q) this.f17582u, (String) this.f17580s, z8, (C5155q) obj, m8587h0, this.f17579r);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(this.f17578q | 1);
                String str = this.f17575n;
                C11428g c11428g = (C11428g) this.f17580s;
                boolean z9 = this.f17577p;
                AbstractC7277l1.m12540C(str, c11428g, this.f17576o, (InterfaceC5040a) this.f17581t, (C10257p) this.f17582u, z9, (C5155q) obj, m8587h02, this.f17579r);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h03 = AbstractC5157r.m8587h0(this.f17578q | 1);
                boolean z10 = this.f17577p;
                AbstractC9778V1.m15952n(this.f17575n, (C11428g) this.f17580s, (InterfaceC5040a) this.f17581t, (InterfaceC7738q) this.f17582u, this.f17576o, z10, (C5155q) obj, m8587h03, this.f17579r);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C4541P(String str, C11428g c11428g, boolean z8, InterfaceC5040a interfaceC5040a, C10257p c10257p, boolean z9, int i8, int i9) {
        this.f17575n = str;
        this.f17580s = c11428g;
        this.f17576o = z8;
        this.f17581t = interfaceC5040a;
        this.f17582u = c10257p;
        this.f17577p = z9;
        this.f17578q = i8;
        this.f17579r = i9;
    }

    public /* synthetic */ C4541P(String str, boolean z8, InterfaceC5042c interfaceC5042c, InterfaceC7738q interfaceC7738q, String str2, boolean z9, int i8, int i9) {
        this.f17575n = str;
        this.f17576o = z8;
        this.f17581t = interfaceC5042c;
        this.f17582u = interfaceC7738q;
        this.f17580s = str2;
        this.f17577p = z9;
        this.f17578q = i8;
        this.f17579r = i9;
    }
}
