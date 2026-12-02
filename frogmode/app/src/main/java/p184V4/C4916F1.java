package p184V4;

import com.anilili.data.model.Media;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p188W.C5130d0;

/* renamed from: V4.F1 */
/* loaded from: classes3.dex */
public final class C4916F1 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f19698m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5042c f19699n;

    /* renamed from: o */
    public final /* synthetic */ Media f19700o;

    /* renamed from: p */
    public final /* synthetic */ C5130d0 f19701p;

    public C4916F1(int i8, InterfaceC5042c interfaceC5042c, Media media, C5130d0 c5130d0) {
        this.f19698m = i8;
        this.f19699n = interfaceC5042c;
        this.f19700o = media;
        this.f19701p = c5130d0;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            float f8 = AbstractC4925I1.f19757a;
            this.f19701p.m8390g(this.f19698m);
            this.f19699n.mo350c(this.f19700o);
        }
        return C0900B.f3255a;
    }
}
