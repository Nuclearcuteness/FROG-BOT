package p070I0;

import p041E6.C0900B;
import p073I3.C1760f;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;

/* renamed from: I0.B0 */
/* loaded from: classes.dex */
public final class C1528B0 extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ boolean f5369n;

    /* renamed from: o */
    public final /* synthetic */ C1760f f5370o;

    /* renamed from: p */
    public final /* synthetic */ String f5371p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1528B0(boolean z8, C1760f c1760f, String str) {
        super(0);
        this.f5369n = z8;
        this.f5370o = c1760f;
        this.f5371p = str;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        if (this.f5369n) {
            C1760f c1760f = this.f5370o;
            c1760f.getClass();
            String str = this.f5371p;
            AbstractC5444k.m9028h(str, "key");
            c1760f.f6282a.mo17207b(str);
        }
        return C0900B.f3255a;
    }
}
