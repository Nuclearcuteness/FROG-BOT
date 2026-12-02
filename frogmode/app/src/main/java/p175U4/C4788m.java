package p175U4;

import android.app.Activity;
import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p244c1.AbstractC6456k;

/* renamed from: U4.m */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4788m implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f18990m;

    /* renamed from: n */
    public final /* synthetic */ boolean f18991n;

    /* renamed from: o */
    public final /* synthetic */ boolean f18992o;

    /* renamed from: p */
    public final /* synthetic */ boolean f18993p;

    /* renamed from: q */
    public final /* synthetic */ Object f18994q;

    public /* synthetic */ C4788m(Object obj, boolean z8, boolean z9, boolean z10, int i8, int i9) {
        this.f18990m = i9;
        this.f18994q = obj;
        this.f18991n = z8;
        this.f18992o = z9;
        this.f18993p = z10;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f18990m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(1);
                boolean z8 = this.f18992o;
                boolean z9 = this.f18993p;
                AbstractC4775K.m7909f((String) this.f18994q, this.f18991n, z8, z9, (C5155q) obj, m8587h0);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(1);
                boolean z10 = this.f18992o;
                boolean z11 = this.f18993p;
                AbstractC6456k.m11124f((Activity) this.f18994q, this.f18991n, z10, z11, (C5155q) obj, m8587h02);
                break;
        }
        return C0900B.f3255a;
    }
}
